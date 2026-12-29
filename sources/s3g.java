// default package

import android.graphics.Rect;
import android.os.Build;
import android.util.Log;
import android.view.View;
import android.view.WindowInsets;
import j$.util.Objects;
import java.lang.reflect.Field;
import java.lang.reflect.Method;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public abstract class s3g extends y3g {
    public static boolean i = false;
    public static Method j;
    public static Class k;
    public static Field l;
    public static Field m;
    public final WindowInsets c;
    public ex5[] d;
    public ex5 e;
    public b4g f;
    public ex5 g;
    public int h;

    public s3g(b4g b4gVar, WindowInsets windowInsets) {
        super(b4gVar);
        this.e = null;
        this.c = windowInsets;
    }

    public static boolean B(int i2, int i3) {
        return (i2 & 6) == (i3 & 6);
    }

    private ex5 u(int i2, boolean z) {
        ex5 ex5Var = ex5.e;
        for (int i3 = 1; i3 <= 512; i3 <<= 1) {
            if ((i2 & i3) != 0) {
                ex5Var = ex5.a(ex5Var, v(i3, z));
            }
        }
        return ex5Var;
    }

    private ex5 w() {
        b4g b4gVar = this.f;
        return b4gVar != null ? b4gVar.a.i() : ex5.e;
    }

    private ex5 x(View view) {
        if (Build.VERSION.SDK_INT >= 30) {
            xwf.c("getVisibleInsets() should not be called on API >= 30. Use WindowInsets.isVisible() instead.");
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
                    return ex5.b(rect.left, rect.top, rect.right, rect.bottom);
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

    public void A(ex5 ex5Var) {
        this.g = ex5Var;
    }

    @Override // y3g
    public void d(View view) {
        ex5 x = x(view);
        if (x == null) {
            x = ex5.e;
        }
        A(x);
    }

    @Override // y3g
    public boolean equals(Object obj) {
        if (!super.equals(obj)) {
            return false;
        }
        s3g s3gVar = (s3g) obj;
        return Objects.equals(this.g, s3gVar.g) && B(this.h, s3gVar.h);
    }

    @Override // y3g
    public ex5 f(int i2) {
        return u(i2, false);
    }

    @Override // y3g
    public ex5 g(int i2) {
        return u(i2, true);
    }

    @Override // y3g
    public final ex5 k() {
        ex5 ex5Var = this.e;
        if (ex5Var != null) {
            return ex5Var;
        }
        WindowInsets windowInsets = this.c;
        ex5 b = ex5.b(windowInsets.getSystemWindowInsetLeft(), windowInsets.getSystemWindowInsetTop(), windowInsets.getSystemWindowInsetRight(), windowInsets.getSystemWindowInsetBottom());
        this.e = b;
        return b;
    }

    @Override // y3g
    public b4g m(int i2, int i3, int i4, int i5) {
        b4g h = b4g.h(null, this.c);
        int i6 = Build.VERSION.SDK_INT;
        r3g q3gVar = i6 >= 34 ? new q3g(h) : i6 >= 30 ? new p3g(h) : i6 >= 29 ? new o3g(h) : new n3g(h);
        q3gVar.h(b4g.e(k(), i2, i3, i4, i5));
        q3gVar.f(b4g.e(i(), i2, i3, i4, i5));
        return q3gVar.b();
    }

    @Override // y3g
    public boolean o() {
        return this.c.isRound();
    }

    @Override // y3g
    public boolean p(int i2) {
        for (int i3 = 1; i3 <= 512; i3 <<= 1) {
            if ((i2 & i3) != 0 && !y(i3)) {
                return false;
            }
        }
        return true;
    }

    @Override // y3g
    public void q(ex5[] ex5VarArr) {
        this.d = ex5VarArr;
    }

    @Override // y3g
    public void r(b4g b4gVar) {
        this.f = b4gVar;
    }

    @Override // y3g
    public void t(int i2) {
        this.h = i2;
    }

    public ex5 v(int i2, boolean z) {
        ex5 i3;
        int i4;
        int i5;
        int i6;
        int i7;
        ex5 ex5Var = ex5.e;
        int i8 = 0;
        if (i2 != 1) {
            if (i2 != 2) {
                if (i2 == 8) {
                    ex5[] ex5VarArr = this.d;
                    i3 = ex5VarArr != null ? ex5VarArr[i6i.a(8)] : null;
                    if (i3 != null) {
                        return i3;
                    }
                    ex5 k2 = k();
                    ex5 w = w();
                    int i9 = k2.d;
                    if (i9 > w.d) {
                        return ex5.b(0, 0, 0, i9);
                    }
                    ex5 ex5Var2 = this.g;
                    if (ex5Var2 != null && !ex5Var2.equals(ex5Var) && (i4 = this.g.d) > w.d) {
                        return ex5.b(0, 0, 0, i4);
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
                        b4g b4gVar = this.f;
                        ss3 e = b4gVar != null ? b4gVar.a.e() : e();
                        if (e != null) {
                            if (Build.VERSION.SDK_INT >= 28) {
                                int n = sp.n(e.a);
                                i6 = sp.p(e.a);
                                i7 = sp.o(e.a);
                                i8 = sp.m(e.a);
                                i5 = n;
                            } else {
                                i5 = 0;
                                i6 = 0;
                                i7 = 0;
                            }
                            return ex5.b(i5, i6, i7, i8);
                        }
                    }
                }
            } else {
                if (z) {
                    ex5 w2 = w();
                    ex5 i10 = i();
                    return ex5.b(Math.max(w2.a, i10.a), 0, Math.max(w2.c, i10.c), Math.max(w2.d, i10.d));
                }
                if ((this.h & 2) == 0) {
                    ex5 k3 = k();
                    b4g b4gVar2 = this.f;
                    i3 = b4gVar2 != null ? b4gVar2.a.i() : null;
                    int i11 = k3.d;
                    if (i3 != null) {
                        i11 = Math.min(i11, i3.d);
                    }
                    return ex5.b(k3.a, 0, k3.c, i11);
                }
            }
        } else {
            if (z) {
                return ex5.b(0, Math.max(w().b, k().b), 0, 0);
            }
            if ((this.h & 4) == 0) {
                return ex5.b(0, k().b, 0, 0);
            }
        }
        return ex5Var;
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
        return !v(i2, false).equals(ex5.e);
    }
}
