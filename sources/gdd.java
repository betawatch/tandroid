// default package

import android.graphics.Rect;
import android.os.Build;
import android.util.Log;
import android.view.View;
import android.view.WindowInsets;
import j$.util.Objects;
import java.lang.reflect.Field;
import java.lang.reflect.Method;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public abstract class gdd extends mdd {
    public static boolean i = false;
    public static Method j;
    public static Class k;
    public static Field l;
    public static Field m;
    public final WindowInsets c;
    public vw5[] d;
    public vw5 e;
    public pdd f;
    public vw5 g;
    public int h;

    public gdd(pdd pddVar, WindowInsets windowInsets) {
        super(pddVar);
        this.e = null;
        this.c = windowInsets;
    }

    public static boolean B(int i2, int i3) {
        return (i2 & 6) == (i3 & 6);
    }

    private vw5 u(int i2, boolean z) {
        vw5 vw5Var = vw5.e;
        for (int i3 = 1; i3 <= 512; i3 <<= 1) {
            if ((i2 & i3) != 0) {
                vw5Var = vw5.a(vw5Var, v(i3, z));
            }
        }
        return vw5Var;
    }

    private vw5 w() {
        pdd pddVar = this.f;
        return pddVar != null ? pddVar.a.i() : vw5.e;
    }

    private vw5 x(View view) {
        if (Build.VERSION.SDK_INT >= 30) {
            pfc.g("getVisibleInsets() should not be called on API >= 30. Use WindowInsets.isVisible() instead.");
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
                    return vw5.b(rect.left, rect.top, rect.right, rect.bottom);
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

    public void A(vw5 vw5Var) {
        this.g = vw5Var;
    }

    @Override // mdd
    public void d(View view) {
        vw5 x = x(view);
        if (x == null) {
            x = vw5.e;
        }
        A(x);
    }

    @Override // mdd
    public boolean equals(Object obj) {
        if (!super.equals(obj)) {
            return false;
        }
        gdd gddVar = (gdd) obj;
        return Objects.equals(this.g, gddVar.g) && B(this.h, gddVar.h);
    }

    @Override // mdd
    public vw5 f(int i2) {
        return u(i2, false);
    }

    @Override // mdd
    public vw5 g(int i2) {
        return u(i2, true);
    }

    @Override // mdd
    public final vw5 k() {
        vw5 vw5Var = this.e;
        if (vw5Var != null) {
            return vw5Var;
        }
        WindowInsets windowInsets = this.c;
        vw5 b = vw5.b(windowInsets.getSystemWindowInsetLeft(), windowInsets.getSystemWindowInsetTop(), windowInsets.getSystemWindowInsetRight(), windowInsets.getSystemWindowInsetBottom());
        this.e = b;
        return b;
    }

    @Override // mdd
    public pdd m(int i2, int i3, int i4, int i5) {
        pdd h = pdd.h(null, this.c);
        int i6 = Build.VERSION.SDK_INT;
        fdd eddVar = i6 >= 34 ? new edd(h) : i6 >= 30 ? new ddd(h) : i6 >= 29 ? new cdd(h) : new bdd(h);
        eddVar.h(pdd.e(k(), i2, i3, i4, i5));
        eddVar.f(pdd.e(i(), i2, i3, i4, i5));
        return eddVar.b();
    }

    @Override // mdd
    public boolean o() {
        return this.c.isRound();
    }

    @Override // mdd
    public boolean p(int i2) {
        for (int i3 = 1; i3 <= 512; i3 <<= 1) {
            if ((i2 & i3) != 0 && !y(i3)) {
                return false;
            }
        }
        return true;
    }

    @Override // mdd
    public void q(vw5[] vw5VarArr) {
        this.d = vw5VarArr;
    }

    @Override // mdd
    public void r(pdd pddVar) {
        this.f = pddVar;
    }

    @Override // mdd
    public void t(int i2) {
        this.h = i2;
    }

    public vw5 v(int i2, boolean z) {
        vw5 i3;
        int i4;
        int i5;
        int i6;
        int i7;
        vw5 vw5Var = vw5.e;
        int i8 = 0;
        if (i2 != 1) {
            if (i2 != 2) {
                if (i2 == 8) {
                    vw5[] vw5VarArr = this.d;
                    i3 = vw5VarArr != null ? vw5VarArr[oef.a(8)] : null;
                    if (i3 != null) {
                        return i3;
                    }
                    vw5 k2 = k();
                    vw5 w = w();
                    int i9 = k2.d;
                    if (i9 > w.d) {
                        return vw5.b(0, 0, 0, i9);
                    }
                    vw5 vw5Var2 = this.g;
                    if (vw5Var2 != null && !vw5Var2.equals(vw5Var) && (i4 = this.g.d) > w.d) {
                        return vw5.b(0, 0, 0, i4);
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
                        pdd pddVar = this.f;
                        cs3 e = pddVar != null ? pddVar.a.e() : e();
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
                            return vw5.b(i5, i6, i7, i8);
                        }
                    }
                }
            } else {
                if (z) {
                    vw5 w2 = w();
                    vw5 i10 = i();
                    return vw5.b(Math.max(w2.a, i10.a), 0, Math.max(w2.c, i10.c), Math.max(w2.d, i10.d));
                }
                if ((this.h & 2) == 0) {
                    vw5 k3 = k();
                    pdd pddVar2 = this.f;
                    i3 = pddVar2 != null ? pddVar2.a.i() : null;
                    int i11 = k3.d;
                    if (i3 != null) {
                        i11 = Math.min(i11, i3.d);
                    }
                    return vw5.b(k3.a, 0, k3.c, i11);
                }
            }
        } else {
            if (z) {
                return vw5.b(0, Math.max(w().b, k().b), 0, 0);
            }
            if ((this.h & 4) == 0) {
                return vw5.b(0, k().b, 0, 0);
            }
        }
        return vw5Var;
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
        return !v(i2, false).equals(vw5.e);
    }
}
