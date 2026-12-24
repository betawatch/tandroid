// default package

import android.graphics.Rect;
import android.os.Build;
import android.util.Log;
import android.view.View;
import android.view.WindowInsets;
import j$.util.Objects;
import java.lang.reflect.Field;
import java.lang.reflect.Method;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public abstract class sgd extends ygd {
    public static boolean i = false;
    public static Method j;
    public static Class k;
    public static Field l;
    public static Field m;
    public final WindowInsets c;
    public hx5[] d;
    public hx5 e;
    public bhd f;
    public hx5 g;
    public int h;

    public sgd(bhd bhdVar, WindowInsets windowInsets) {
        super(bhdVar);
        this.e = null;
        this.c = windowInsets;
    }

    public static boolean B(int i2, int i3) {
        return (i2 & 6) == (i3 & 6);
    }

    private hx5 u(int i2, boolean z) {
        hx5 hx5Var = hx5.e;
        for (int i3 = 1; i3 <= 512; i3 <<= 1) {
            if ((i2 & i3) != 0) {
                hx5Var = hx5.a(hx5Var, v(i3, z));
            }
        }
        return hx5Var;
    }

    private hx5 w() {
        bhd bhdVar = this.f;
        return bhdVar != null ? bhdVar.a.i() : hx5.e;
    }

    private hx5 x(View view) {
        if (Build.VERSION.SDK_INT >= 30) {
            xhc.g("getVisibleInsets() should not be called on API >= 30. Use WindowInsets.isVisible() instead.");
            return null;
        }
        if (!i) {
            z();
        }
        Method method = j;
        if (method != null && k != null && l != null) {
            try {
                Object invoke = method.invoke(view, null);
                if (invoke == null) {
                    Log.w("WindowInsetsCompat", "Failed to get visible insets. getViewRootImpl() returned null from the provided view. This means that the view is either not attached or the method has been overridden", new NullPointerException());
                    return null;
                }
                Rect rect = (Rect) l.get(m.get(invoke));
                if (rect != null) {
                    return hx5.b(rect.left, rect.top, rect.right, rect.bottom);
                }
            } catch (ReflectiveOperationException e) {
                Log.e("WindowInsetsCompat", "Failed to get visible insets. (Reflection error). " + e.getMessage(), e);
            }
        }
        return null;
    }

    private static void z() {
        try {
            j = View.class.getDeclaredMethod("getViewRootImpl", null);
            Class<?> cls = Class.forName("android.view.View$AttachInfo");
            k = cls;
            l = cls.getDeclaredField("mVisibleInsets");
            m = Class.forName("android.view.ViewRootImpl").getDeclaredField("mAttachInfo");
            l.setAccessible(true);
            m.setAccessible(true);
        } catch (ReflectiveOperationException e) {
            Log.e("WindowInsetsCompat", "Failed to get visible insets. (Reflection error). " + e.getMessage(), e);
        }
        i = true;
    }

    public void A(hx5 hx5Var) {
        this.g = hx5Var;
    }

    @Override // ygd
    public void d(View view) {
        hx5 x = x(view);
        if (x == null) {
            x = hx5.e;
        }
        A(x);
    }

    @Override // ygd
    public boolean equals(Object obj) {
        if (!super.equals(obj)) {
            return false;
        }
        sgd sgdVar = (sgd) obj;
        return Objects.equals(this.g, sgdVar.g) && B(this.h, sgdVar.h);
    }

    @Override // ygd
    public hx5 f(int i2) {
        return u(i2, false);
    }

    @Override // ygd
    public hx5 g(int i2) {
        return u(i2, true);
    }

    @Override // ygd
    public final hx5 k() {
        hx5 hx5Var = this.e;
        if (hx5Var != null) {
            return hx5Var;
        }
        WindowInsets windowInsets = this.c;
        hx5 b = hx5.b(windowInsets.getSystemWindowInsetLeft(), windowInsets.getSystemWindowInsetTop(), windowInsets.getSystemWindowInsetRight(), windowInsets.getSystemWindowInsetBottom());
        this.e = b;
        return b;
    }

    @Override // ygd
    public bhd m(int i2, int i3, int i4, int i5) {
        bhd h = bhd.h(null, this.c);
        int i6 = Build.VERSION.SDK_INT;
        rgd qgdVar = i6 >= 34 ? new qgd(h) : i6 >= 30 ? new pgd(h) : i6 >= 29 ? new ogd(h) : new ngd(h);
        qgdVar.h(bhd.e(k(), i2, i3, i4, i5));
        qgdVar.f(bhd.e(i(), i2, i3, i4, i5));
        return qgdVar.b();
    }

    @Override // ygd
    public boolean o() {
        return this.c.isRound();
    }

    @Override // ygd
    public boolean p(int i2) {
        for (int i3 = 1; i3 <= 512; i3 <<= 1) {
            if ((i2 & i3) != 0 && !y(i3)) {
                return false;
            }
        }
        return true;
    }

    @Override // ygd
    public void q(hx5[] hx5VarArr) {
        this.d = hx5VarArr;
    }

    @Override // ygd
    public void r(bhd bhdVar) {
        this.f = bhdVar;
    }

    @Override // ygd
    public void t(int i2) {
        this.h = i2;
    }

    public hx5 v(int i2, boolean z) {
        hx5 i3;
        int i4;
        int i5;
        int i6;
        int i7;
        hx5 hx5Var = hx5.e;
        int i8 = 0;
        if (i2 != 1) {
            if (i2 != 2) {
                if (i2 == 8) {
                    hx5[] hx5VarArr = this.d;
                    i3 = hx5VarArr != null ? hx5VarArr[uhf.a(8)] : null;
                    if (i3 != null) {
                        return i3;
                    }
                    hx5 k2 = k();
                    hx5 w = w();
                    int i9 = k2.d;
                    if (i9 > w.d) {
                        return hx5.b(0, 0, 0, i9);
                    }
                    hx5 hx5Var2 = this.g;
                    if (hx5Var2 != null && !hx5Var2.equals(hx5Var) && (i4 = this.g.d) > w.d) {
                        return hx5.b(0, 0, 0, i4);
                    }
                } else {
                    if (i2 == 16) {
                        return j();
                    }
                    if (i2 == 32) {
                        return h();
                    }
                    if (i2 == 64) {
                        return l();
                    }
                    if (i2 == 128) {
                        bhd bhdVar = this.f;
                        fs3 e = bhdVar != null ? bhdVar.a.e() : e();
                        if (e != null) {
                            if (Build.VERSION.SDK_INT >= 28) {
                                int n = gp.n(e.a);
                                i6 = gp.p(e.a);
                                i7 = gp.o(e.a);
                                i8 = gp.m(e.a);
                                i5 = n;
                            } else {
                                i5 = 0;
                                i6 = 0;
                                i7 = 0;
                            }
                            return hx5.b(i5, i6, i7, i8);
                        }
                    }
                }
            } else {
                if (z) {
                    hx5 w2 = w();
                    hx5 i10 = i();
                    return hx5.b(Math.max(w2.a, i10.a), 0, Math.max(w2.c, i10.c), Math.max(w2.d, i10.d));
                }
                if ((this.h & 2) == 0) {
                    hx5 k3 = k();
                    bhd bhdVar2 = this.f;
                    i3 = bhdVar2 != null ? bhdVar2.a.i() : null;
                    int i11 = k3.d;
                    if (i3 != null) {
                        i11 = Math.min(i11, i3.d);
                    }
                    return hx5.b(k3.a, 0, k3.c, i11);
                }
            }
        } else {
            if (z) {
                return hx5.b(0, Math.max(w().b, k().b), 0, 0);
            }
            if ((this.h & 4) == 0) {
                return hx5.b(0, k().b, 0, 0);
            }
        }
        return hx5Var;
    }

    public boolean y(int i2) {
        if (i2 != 1 && i2 != 2) {
            if (i2 == 4) {
                return false;
            }
            if (i2 != 8 && i2 != 128) {
                return true;
            }
        }
        return !v(i2, false).equals(hx5.e);
    }
}
