// default package

import android.graphics.Rect;
import android.os.Build;
import android.util.Log;
import android.view.View;
import android.view.WindowInsets;
import j$.util.Objects;
import java.lang.reflect.Field;
import java.lang.reflect.Method;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public abstract class iqd extends oqd {
    public static boolean i = false;
    public static Method j;
    public static Class k;
    public static Field l;
    public static Field m;
    public final WindowInsets c;
    public b36[] d;
    public b36 e;
    public rqd f;
    public b36 g;
    public int h;

    public iqd(rqd rqdVar, WindowInsets windowInsets) {
        super(rqdVar);
        this.e = null;
        this.c = windowInsets;
    }

    public static boolean B(int i2, int i3) {
        return (i2 & 6) == (i3 & 6);
    }

    private b36 u(int i2, boolean z) {
        b36 b36Var = b36.e;
        for (int i3 = 1; i3 <= 512; i3 <<= 1) {
            if ((i2 & i3) != 0) {
                b36Var = b36.a(b36Var, v(i3, z));
            }
        }
        return b36Var;
    }

    private b36 w() {
        rqd rqdVar = this.f;
        return rqdVar != null ? rqdVar.a.i() : b36.e;
    }

    private b36 x(View view) {
        if (Build.VERSION.SDK_INT >= 30) {
            yid.d("getVisibleInsets() should not be called on API >= 30. Use WindowInsets.isVisible() instead.");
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
                    return b36.b(rect.left, rect.top, rect.right, rect.bottom);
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

    public void A(b36 b36Var) {
        this.g = b36Var;
    }

    @Override // oqd
    public void d(View view) {
        b36 x = x(view);
        if (x == null) {
            x = b36.e;
        }
        A(x);
    }

    @Override // oqd
    public boolean equals(Object obj) {
        if (!super.equals(obj)) {
            return false;
        }
        iqd iqdVar = (iqd) obj;
        return Objects.equals(this.g, iqdVar.g) && B(this.h, iqdVar.h);
    }

    @Override // oqd
    public b36 f(int i2) {
        return u(i2, false);
    }

    @Override // oqd
    public b36 g(int i2) {
        return u(i2, true);
    }

    @Override // oqd
    public final b36 k() {
        b36 b36Var = this.e;
        if (b36Var != null) {
            return b36Var;
        }
        WindowInsets windowInsets = this.c;
        b36 b = b36.b(windowInsets.getSystemWindowInsetLeft(), windowInsets.getSystemWindowInsetTop(), windowInsets.getSystemWindowInsetRight(), windowInsets.getSystemWindowInsetBottom());
        this.e = b;
        return b;
    }

    @Override // oqd
    public rqd m(int i2, int i3, int i4, int i5) {
        rqd h = rqd.h(null, this.c);
        int i6 = Build.VERSION.SDK_INT;
        hqd gqdVar = i6 >= 34 ? new gqd(h) : i6 >= 30 ? new fqd(h) : i6 >= 29 ? new eqd(h) : new dqd(h);
        gqdVar.h(rqd.e(k(), i2, i3, i4, i5));
        gqdVar.f(rqd.e(i(), i2, i3, i4, i5));
        return gqdVar.b();
    }

    @Override // oqd
    public boolean o() {
        return this.c.isRound();
    }

    @Override // oqd
    public boolean p(int i2) {
        for (int i3 = 1; i3 <= 512; i3 <<= 1) {
            if ((i2 & i3) != 0 && !y(i3)) {
                return false;
            }
        }
        return true;
    }

    @Override // oqd
    public void q(b36[] b36VarArr) {
        this.d = b36VarArr;
    }

    @Override // oqd
    public void r(rqd rqdVar) {
        this.f = rqdVar;
    }

    @Override // oqd
    public void t(int i2) {
        this.h = i2;
    }

    public b36 v(int i2, boolean z) {
        b36 i3;
        int i4;
        int i5;
        int i6;
        int i7;
        b36 b36Var = b36.e;
        int i8 = 0;
        if (i2 != 1) {
            if (i2 != 2) {
                if (i2 == 8) {
                    b36[] b36VarArr = this.d;
                    i3 = b36VarArr != null ? b36VarArr[asf.a(8)] : null;
                    if (i3 != null) {
                        return i3;
                    }
                    b36 k2 = k();
                    b36 w = w();
                    int i9 = k2.d;
                    if (i9 > w.d) {
                        return b36.b(0, 0, 0, i9);
                    }
                    b36 b36Var2 = this.g;
                    if (b36Var2 != null && !b36Var2.equals(b36Var) && (i4 = this.g.d) > w.d) {
                        return b36.b(0, 0, 0, i4);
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
                        rqd rqdVar = this.f;
                        yv3 e = rqdVar != null ? rqdVar.a.e() : e();
                        if (e != null) {
                            if (Build.VERSION.SDK_INT >= 28) {
                                int n = hq.n(e.a);
                                i6 = hq.p(e.a);
                                i7 = hq.o(e.a);
                                i8 = hq.m(e.a);
                                i5 = n;
                            } else {
                                i5 = 0;
                                i6 = 0;
                                i7 = 0;
                            }
                            return b36.b(i5, i6, i7, i8);
                        }
                    }
                }
            } else {
                if (z) {
                    b36 w2 = w();
                    b36 i10 = i();
                    return b36.b(Math.max(w2.a, i10.a), 0, Math.max(w2.c, i10.c), Math.max(w2.d, i10.d));
                }
                if ((this.h & 2) == 0) {
                    b36 k3 = k();
                    rqd rqdVar2 = this.f;
                    i3 = rqdVar2 != null ? rqdVar2.a.i() : null;
                    int i11 = k3.d;
                    if (i3 != null) {
                        i11 = Math.min(i11, i3.d);
                    }
                    return b36.b(k3.a, 0, k3.c, i11);
                }
            }
        } else {
            if (z) {
                return b36.b(0, Math.max(w().b, k().b), 0, 0);
            }
            if ((this.h & 4) == 0) {
                return b36.b(0, k().b, 0, 0);
            }
        }
        return b36Var;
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
        return !v(i2, false).equals(b36.e);
    }
}
