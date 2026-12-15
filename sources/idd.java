// default package

import android.graphics.Rect;
import android.os.Build;
import android.util.Log;
import android.view.View;
import android.view.WindowInsets;
import j$.util.Objects;
import java.lang.reflect.Field;
import java.lang.reflect.Method;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public abstract class idd extends odd {
    public static boolean i = false;
    public static Method j;
    public static Class k;
    public static Field l;
    public static Field m;
    public final WindowInsets c;
    public xw5[] d;
    public xw5 e;
    public rdd f;
    public xw5 g;
    public int h;

    public idd(rdd rddVar, WindowInsets windowInsets) {
        super(rddVar);
        this.e = null;
        this.c = windowInsets;
    }

    public static boolean B(int i2, int i3) {
        return (i2 & 6) == (i3 & 6);
    }

    private xw5 u(int i2, boolean z) {
        xw5 xw5Var = xw5.e;
        for (int i3 = 1; i3 <= 512; i3 <<= 1) {
            if ((i2 & i3) != 0) {
                xw5Var = xw5.a(xw5Var, v(i3, z));
            }
        }
        return xw5Var;
    }

    private xw5 w() {
        rdd rddVar = this.f;
        return rddVar != null ? rddVar.a.i() : xw5.e;
    }

    private xw5 x(View view) {
        if (Build.VERSION.SDK_INT >= 30) {
            rfc.g("getVisibleInsets() should not be called on API >= 30. Use WindowInsets.isVisible() instead.");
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
                    return xw5.b(rect.left, rect.top, rect.right, rect.bottom);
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

    public void A(xw5 xw5Var) {
        this.g = xw5Var;
    }

    @Override // odd
    public void d(View view) {
        xw5 x = x(view);
        if (x == null) {
            x = xw5.e;
        }
        A(x);
    }

    @Override // odd
    public boolean equals(Object obj) {
        if (!super.equals(obj)) {
            return false;
        }
        idd iddVar = (idd) obj;
        return Objects.equals(this.g, iddVar.g) && B(this.h, iddVar.h);
    }

    @Override // odd
    public xw5 f(int i2) {
        return u(i2, false);
    }

    @Override // odd
    public xw5 g(int i2) {
        return u(i2, true);
    }

    @Override // odd
    public final xw5 k() {
        xw5 xw5Var = this.e;
        if (xw5Var != null) {
            return xw5Var;
        }
        WindowInsets windowInsets = this.c;
        xw5 b = xw5.b(windowInsets.getSystemWindowInsetLeft(), windowInsets.getSystemWindowInsetTop(), windowInsets.getSystemWindowInsetRight(), windowInsets.getSystemWindowInsetBottom());
        this.e = b;
        return b;
    }

    @Override // odd
    public rdd m(int i2, int i3, int i4, int i5) {
        rdd h = rdd.h(null, this.c);
        int i6 = Build.VERSION.SDK_INT;
        hdd gddVar = i6 >= 34 ? new gdd(h) : i6 >= 30 ? new fdd(h) : i6 >= 29 ? new edd(h) : new ddd(h);
        gddVar.h(rdd.e(k(), i2, i3, i4, i5));
        gddVar.f(rdd.e(i(), i2, i3, i4, i5));
        return gddVar.b();
    }

    @Override // odd
    public boolean o() {
        return this.c.isRound();
    }

    @Override // odd
    public boolean p(int i2) {
        for (int i3 = 1; i3 <= 512; i3 <<= 1) {
            if ((i2 & i3) != 0 && !y(i3)) {
                return false;
            }
        }
        return true;
    }

    @Override // odd
    public void q(xw5[] xw5VarArr) {
        this.d = xw5VarArr;
    }

    @Override // odd
    public void r(rdd rddVar) {
        this.f = rddVar;
    }

    @Override // odd
    public void t(int i2) {
        this.h = i2;
    }

    public xw5 v(int i2, boolean z) {
        xw5 i3;
        int i4;
        int i5;
        int i6;
        int i7;
        xw5 xw5Var = xw5.e;
        int i8 = 0;
        if (i2 != 1) {
            if (i2 != 2) {
                if (i2 == 8) {
                    xw5[] xw5VarArr = this.d;
                    i3 = xw5VarArr != null ? xw5VarArr[qef.a(8)] : null;
                    if (i3 != null) {
                        return i3;
                    }
                    xw5 k2 = k();
                    xw5 w = w();
                    int i9 = k2.d;
                    if (i9 > w.d) {
                        return xw5.b(0, 0, 0, i9);
                    }
                    xw5 xw5Var2 = this.g;
                    if (xw5Var2 != null && !xw5Var2.equals(xw5Var) && (i4 = this.g.d) > w.d) {
                        return xw5.b(0, 0, 0, i4);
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
                        rdd rddVar = this.f;
                        cs3 e = rddVar != null ? rddVar.a.e() : e();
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
                            return xw5.b(i5, i6, i7, i8);
                        }
                    }
                }
            } else {
                if (z) {
                    xw5 w2 = w();
                    xw5 i10 = i();
                    return xw5.b(Math.max(w2.a, i10.a), 0, Math.max(w2.c, i10.c), Math.max(w2.d, i10.d));
                }
                if ((this.h & 2) == 0) {
                    xw5 k3 = k();
                    rdd rddVar2 = this.f;
                    i3 = rddVar2 != null ? rddVar2.a.i() : null;
                    int i11 = k3.d;
                    if (i3 != null) {
                        i11 = Math.min(i11, i3.d);
                    }
                    return xw5.b(k3.a, 0, k3.c, i11);
                }
            }
        } else {
            if (z) {
                return xw5.b(0, Math.max(w().b, k().b), 0, 0);
            }
            if ((this.h & 4) == 0) {
                return xw5.b(0, k().b, 0, 0);
            }
        }
        return xw5Var;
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
        return !v(i2, false).equals(xw5.e);
    }
}
