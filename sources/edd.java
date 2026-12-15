// default package

import android.graphics.Rect;
import android.os.Build;
import android.util.Log;
import android.view.View;
import android.view.WindowInsets;
import j$.util.Objects;
import java.lang.reflect.Field;
import java.lang.reflect.Method;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public abstract class edd extends kdd {
    public static boolean i = false;
    public static Method j;
    public static Class k;
    public static Field l;
    public static Field m;
    public final WindowInsets c;
    public uw5[] d;
    public uw5 e;
    public ndd f;
    public uw5 g;
    public int h;

    public edd(ndd nddVar, WindowInsets windowInsets) {
        super(nddVar);
        this.e = null;
        this.c = windowInsets;
    }

    public static boolean B(int i2, int i3) {
        return (i2 & 6) == (i3 & 6);
    }

    private uw5 u(int i2, boolean z) {
        uw5 uw5Var = uw5.e;
        for (int i3 = 1; i3 <= 512; i3 <<= 1) {
            if ((i2 & i3) != 0) {
                uw5Var = uw5.a(uw5Var, v(i3, z));
            }
        }
        return uw5Var;
    }

    private uw5 w() {
        ndd nddVar = this.f;
        return nddVar != null ? nddVar.a.i() : uw5.e;
    }

    private uw5 x(View view) {
        if (Build.VERSION.SDK_INT >= 30) {
            nfc.g("getVisibleInsets() should not be called on API >= 30. Use WindowInsets.isVisible() instead.");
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
                    return uw5.b(rect.left, rect.top, rect.right, rect.bottom);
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

    public void A(uw5 uw5Var) {
        this.g = uw5Var;
    }

    @Override // kdd
    public void d(View view) {
        uw5 x = x(view);
        if (x == null) {
            x = uw5.e;
        }
        A(x);
    }

    @Override // kdd
    public boolean equals(Object obj) {
        if (!super.equals(obj)) {
            return false;
        }
        edd eddVar = (edd) obj;
        return Objects.equals(this.g, eddVar.g) && B(this.h, eddVar.h);
    }

    @Override // kdd
    public uw5 f(int i2) {
        return u(i2, false);
    }

    @Override // kdd
    public uw5 g(int i2) {
        return u(i2, true);
    }

    @Override // kdd
    public final uw5 k() {
        uw5 uw5Var = this.e;
        if (uw5Var != null) {
            return uw5Var;
        }
        WindowInsets windowInsets = this.c;
        uw5 b = uw5.b(windowInsets.getSystemWindowInsetLeft(), windowInsets.getSystemWindowInsetTop(), windowInsets.getSystemWindowInsetRight(), windowInsets.getSystemWindowInsetBottom());
        this.e = b;
        return b;
    }

    @Override // kdd
    public ndd m(int i2, int i3, int i4, int i5) {
        ndd h = ndd.h(null, this.c);
        int i6 = Build.VERSION.SDK_INT;
        ddd cddVar = i6 >= 34 ? new cdd(h) : i6 >= 30 ? new bdd(h) : i6 >= 29 ? new add(h) : new zcd(h);
        cddVar.h(ndd.e(k(), i2, i3, i4, i5));
        cddVar.f(ndd.e(i(), i2, i3, i4, i5));
        return cddVar.b();
    }

    @Override // kdd
    public boolean o() {
        return this.c.isRound();
    }

    @Override // kdd
    public boolean p(int i2) {
        for (int i3 = 1; i3 <= 512; i3 <<= 1) {
            if ((i2 & i3) != 0 && !y(i3)) {
                return false;
            }
        }
        return true;
    }

    @Override // kdd
    public void q(uw5[] uw5VarArr) {
        this.d = uw5VarArr;
    }

    @Override // kdd
    public void r(ndd nddVar) {
        this.f = nddVar;
    }

    @Override // kdd
    public void t(int i2) {
        this.h = i2;
    }

    public uw5 v(int i2, boolean z) {
        uw5 i3;
        int i4;
        int i5;
        int i6;
        int i7;
        uw5 uw5Var = uw5.e;
        int i8 = 0;
        if (i2 != 1) {
            if (i2 != 2) {
                if (i2 == 8) {
                    uw5[] uw5VarArr = this.d;
                    i3 = uw5VarArr != null ? uw5VarArr[mef.a(8)] : null;
                    if (i3 != null) {
                        return i3;
                    }
                    uw5 k2 = k();
                    uw5 w = w();
                    int i9 = k2.d;
                    if (i9 > w.d) {
                        return uw5.b(0, 0, 0, i9);
                    }
                    uw5 uw5Var2 = this.g;
                    if (uw5Var2 != null && !uw5Var2.equals(uw5Var) && (i4 = this.g.d) > w.d) {
                        return uw5.b(0, 0, 0, i4);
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
                        ndd nddVar = this.f;
                        bs3 e = nddVar != null ? nddVar.a.e() : e();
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
                            return uw5.b(i5, i6, i7, i8);
                        }
                    }
                }
            } else {
                if (z) {
                    uw5 w2 = w();
                    uw5 i10 = i();
                    return uw5.b(Math.max(w2.a, i10.a), 0, Math.max(w2.c, i10.c), Math.max(w2.d, i10.d));
                }
                if ((this.h & 2) == 0) {
                    uw5 k3 = k();
                    ndd nddVar2 = this.f;
                    i3 = nddVar2 != null ? nddVar2.a.i() : null;
                    int i11 = k3.d;
                    if (i3 != null) {
                        i11 = Math.min(i11, i3.d);
                    }
                    return uw5.b(k3.a, 0, k3.c, i11);
                }
            }
        } else {
            if (z) {
                return uw5.b(0, Math.max(w().b, k().b), 0, 0);
            }
            if ((this.h & 4) == 0) {
                return uw5.b(0, k().b, 0, 0);
            }
        }
        return uw5Var;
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
        return !v(i2, false).equals(uw5.e);
    }
}
