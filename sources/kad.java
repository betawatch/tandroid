// default package

import android.graphics.Rect;
import android.os.Build;
import android.util.Log;
import android.view.View;
import android.view.WindowInsets;
import j$.util.Objects;
import java.lang.reflect.Field;
import java.lang.reflect.Method;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public abstract class kad extends qad {
    public static boolean i = false;
    public static Method j;
    public static Class k;
    public static Field l;
    public static Field m;
    public final WindowInsets c;
    public nu5[] d;
    public nu5 e;
    public tad f;
    public nu5 g;
    public int h;

    public kad(tad tadVar, WindowInsets windowInsets) {
        super(tadVar);
        this.e = null;
        this.c = windowInsets;
    }

    public static boolean B(int i2, int i3) {
        return (i2 & 6) == (i3 & 6);
    }

    private nu5 u(int i2, boolean z) {
        nu5 nu5Var = nu5.e;
        for (int i3 = 1; i3 <= 512; i3 <<= 1) {
            if ((i2 & i3) != 0) {
                nu5Var = nu5.a(nu5Var, v(i3, z));
            }
        }
        return nu5Var;
    }

    private nu5 w() {
        tad tadVar = this.f;
        return tadVar != null ? tadVar.a.i() : nu5.e;
    }

    private nu5 x(View view) {
        if (Build.VERSION.SDK_INT >= 30) {
            ucc.f("getVisibleInsets() should not be called on API >= 30. Use WindowInsets.isVisible() instead.");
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
                    return nu5.b(rect.left, rect.top, rect.right, rect.bottom);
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

    public void A(nu5 nu5Var) {
        this.g = nu5Var;
    }

    @Override // qad
    public void d(View view) {
        nu5 x = x(view);
        if (x == null) {
            x = nu5.e;
        }
        A(x);
    }

    @Override // qad
    public boolean equals(Object obj) {
        if (!super.equals(obj)) {
            return false;
        }
        kad kadVar = (kad) obj;
        return Objects.equals(this.g, kadVar.g) && B(this.h, kadVar.h);
    }

    @Override // qad
    public nu5 f(int i2) {
        return u(i2, false);
    }

    @Override // qad
    public nu5 g(int i2) {
        return u(i2, true);
    }

    @Override // qad
    public final nu5 k() {
        nu5 nu5Var = this.e;
        if (nu5Var != null) {
            return nu5Var;
        }
        WindowInsets windowInsets = this.c;
        nu5 b = nu5.b(windowInsets.getSystemWindowInsetLeft(), windowInsets.getSystemWindowInsetTop(), windowInsets.getSystemWindowInsetRight(), windowInsets.getSystemWindowInsetBottom());
        this.e = b;
        return b;
    }

    @Override // qad
    public tad m(int i2, int i3, int i4, int i5) {
        tad h = tad.h(null, this.c);
        int i6 = Build.VERSION.SDK_INT;
        jad iadVar = i6 >= 34 ? new iad(h) : i6 >= 30 ? new had(h) : i6 >= 29 ? new gad(h) : new fad(h);
        iadVar.g(tad.e(k(), i2, i3, i4, i5));
        iadVar.e(tad.e(i(), i2, i3, i4, i5));
        return iadVar.b();
    }

    @Override // qad
    public boolean o() {
        return this.c.isRound();
    }

    @Override // qad
    public boolean p(int i2) {
        for (int i3 = 1; i3 <= 512; i3 <<= 1) {
            if ((i2 & i3) != 0 && !y(i3)) {
                return false;
            }
        }
        return true;
    }

    @Override // qad
    public void q(nu5[] nu5VarArr) {
        this.d = nu5VarArr;
    }

    @Override // qad
    public void r(tad tadVar) {
        this.f = tadVar;
    }

    @Override // qad
    public void t(int i2) {
        this.h = i2;
    }

    public nu5 v(int i2, boolean z) {
        nu5 i3;
        int i4;
        int i5;
        int i6;
        int i7;
        nu5 nu5Var = nu5.e;
        int i8 = 0;
        if (i2 != 1) {
            if (i2 != 2) {
                if (i2 == 8) {
                    nu5[] nu5VarArr = this.d;
                    i3 = nu5VarArr != null ? nu5VarArr[obf.a(8)] : null;
                    if (i3 != null) {
                        return i3;
                    }
                    nu5 k2 = k();
                    nu5 w = w();
                    int i9 = k2.d;
                    if (i9 > w.d) {
                        return nu5.b(0, 0, 0, i9);
                    }
                    nu5 nu5Var2 = this.g;
                    if (nu5Var2 != null && !nu5Var2.equals(nu5Var) && (i4 = this.g.d) > w.d) {
                        return nu5.b(0, 0, 0, i4);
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
                        tad tadVar = this.f;
                        er3 e = tadVar != null ? tadVar.a.e() : e();
                        if (e != null) {
                            if (Build.VERSION.SDK_INT >= 28) {
                                int n = to.n(e.a);
                                i6 = to.p(e.a);
                                i7 = to.o(e.a);
                                i8 = to.m(e.a);
                                i5 = n;
                            } else {
                                i5 = 0;
                                i6 = 0;
                                i7 = 0;
                            }
                            return nu5.b(i5, i6, i7, i8);
                        }
                    }
                }
            } else {
                if (z) {
                    nu5 w2 = w();
                    nu5 i10 = i();
                    return nu5.b(Math.max(w2.a, i10.a), 0, Math.max(w2.c, i10.c), Math.max(w2.d, i10.d));
                }
                if ((this.h & 2) == 0) {
                    nu5 k3 = k();
                    tad tadVar2 = this.f;
                    i3 = tadVar2 != null ? tadVar2.a.i() : null;
                    int i11 = k3.d;
                    if (i3 != null) {
                        i11 = Math.min(i11, i3.d);
                    }
                    return nu5.b(k3.a, 0, k3.c, i11);
                }
            }
        } else {
            if (z) {
                return nu5.b(0, Math.max(w().b, k().b), 0, 0);
            }
            if ((this.h & 4) == 0) {
                return nu5.b(0, k().b, 0, 0);
            }
        }
        return nu5Var;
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
        return !v(i2, false).equals(nu5.e);
    }
}
