// default package

import android.graphics.Rect;
import android.os.Build;
import android.util.Log;
import android.view.View;
import android.view.WindowInsets;
import j$.util.Objects;
import java.lang.reflect.Field;
import java.lang.reflect.Method;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public abstract class hbg extends nbg {
    public static boolean i = false;
    public static Method j;
    public static Class k;
    public static Field l;
    public static Field m;
    public final WindowInsets c;
    public ut5[] d;
    public ut5 e;
    public qbg f;
    public ut5 g;
    public int h;

    public hbg(qbg qbgVar, WindowInsets windowInsets) {
        super(qbgVar);
        this.e = null;
        this.c = windowInsets;
    }

    public static boolean B(int i2, int i3) {
        return (i2 & 6) == (i3 & 6);
    }

    private ut5 u(int i2, boolean z) {
        ut5 ut5Var = ut5.e;
        for (int i3 = 1; i3 <= 512; i3 <<= 1) {
            if ((i2 & i3) != 0) {
                ut5Var = ut5.a(ut5Var, v(i3, z));
            }
        }
        return ut5Var;
    }

    private ut5 w() {
        qbg qbgVar = this.f;
        return qbgVar != null ? qbgVar.a.i() : ut5.e;
    }

    private ut5 x(View view) {
        if (Build.VERSION.SDK_INT >= 30) {
            w7g.c("getVisibleInsets() should not be called on API >= 30. Use WindowInsets.isVisible() instead.");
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
                    return ut5.b(rect.left, rect.top, rect.right, rect.bottom);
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

    public void A(ut5 ut5Var) {
        this.g = ut5Var;
    }

    @Override // nbg
    public void d(View view) {
        ut5 x = x(view);
        if (x == null) {
            x = ut5.e;
        }
        A(x);
    }

    @Override // nbg
    public boolean equals(Object obj) {
        if (!super.equals(obj)) {
            return false;
        }
        hbg hbgVar = (hbg) obj;
        return Objects.equals(this.g, hbgVar.g) && B(this.h, hbgVar.h);
    }

    @Override // nbg
    public ut5 f(int i2) {
        return u(i2, false);
    }

    @Override // nbg
    public ut5 g(int i2) {
        return u(i2, true);
    }

    @Override // nbg
    public final ut5 k() {
        ut5 ut5Var = this.e;
        if (ut5Var != null) {
            return ut5Var;
        }
        WindowInsets windowInsets = this.c;
        ut5 b = ut5.b(windowInsets.getSystemWindowInsetLeft(), windowInsets.getSystemWindowInsetTop(), windowInsets.getSystemWindowInsetRight(), windowInsets.getSystemWindowInsetBottom());
        this.e = b;
        return b;
    }

    @Override // nbg
    public qbg m(int i2, int i3, int i4, int i5) {
        qbg h = qbg.h(null, this.c);
        int i6 = Build.VERSION.SDK_INT;
        gbg fbgVar = i6 >= 34 ? new fbg(h) : i6 >= 30 ? new ebg(h) : i6 >= 29 ? new dbg(h) : new cbg(h);
        fbgVar.h(qbg.e(k(), i2, i3, i4, i5));
        fbgVar.f(qbg.e(i(), i2, i3, i4, i5));
        return fbgVar.b();
    }

    @Override // nbg
    public boolean o() {
        return this.c.isRound();
    }

    @Override // nbg
    public boolean p(int i2) {
        for (int i3 = 1; i3 <= 512; i3 <<= 1) {
            if ((i2 & i3) != 0 && !y(i3)) {
                return false;
            }
        }
        return true;
    }

    @Override // nbg
    public void q(ut5[] ut5VarArr) {
        this.d = ut5VarArr;
    }

    @Override // nbg
    public void r(qbg qbgVar) {
        this.f = qbgVar;
    }

    @Override // nbg
    public void t(int i2) {
        this.h = i2;
    }

    public ut5 v(int i2, boolean z) {
        ut5 i3;
        int i4;
        int i5;
        int i6;
        int i7;
        ut5 ut5Var = ut5.e;
        int i8 = 0;
        if (i2 != 1) {
            if (i2 != 2) {
                if (i2 == 8) {
                    ut5[] ut5VarArr = this.d;
                    i3 = ut5VarArr != null ? ut5VarArr[afi.a(8)] : null;
                    if (i3 != null) {
                        return i3;
                    }
                    ut5 k2 = k();
                    ut5 w = w();
                    int i9 = k2.d;
                    if (i9 > w.d) {
                        return ut5.b(0, 0, 0, i9);
                    }
                    ut5 ut5Var2 = this.g;
                    if (ut5Var2 != null && !ut5Var2.equals(ut5Var) && (i4 = this.g.d) > w.d) {
                        return ut5.b(0, 0, 0, i4);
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
                        qbg qbgVar = this.f;
                        cr3 e = qbgVar != null ? qbgVar.a.e() : e();
                        if (e != null) {
                            if (Build.VERSION.SDK_INT >= 28) {
                                int o = up.o(e.a);
                                i6 = up.q(e.a);
                                i7 = up.p(e.a);
                                i8 = up.n(e.a);
                                i5 = o;
                            } else {
                                i5 = 0;
                                i6 = 0;
                                i7 = 0;
                            }
                            return ut5.b(i5, i6, i7, i8);
                        }
                    }
                }
            } else {
                if (z) {
                    ut5 w2 = w();
                    ut5 i10 = i();
                    return ut5.b(Math.max(w2.a, i10.a), 0, Math.max(w2.c, i10.c), Math.max(w2.d, i10.d));
                }
                if ((this.h & 2) == 0) {
                    ut5 k3 = k();
                    qbg qbgVar2 = this.f;
                    i3 = qbgVar2 != null ? qbgVar2.a.i() : null;
                    int i11 = k3.d;
                    if (i3 != null) {
                        i11 = Math.min(i11, i3.d);
                    }
                    return ut5.b(k3.a, 0, k3.c, i11);
                }
            }
        } else {
            if (z) {
                return ut5.b(0, Math.max(w().b, k().b), 0, 0);
            }
            if ((this.h & 4) == 0) {
                return ut5.b(0, k().b, 0, 0);
            }
        }
        return ut5Var;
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
        return !v(i2, false).equals(ut5.e);
    }
}
