// default package

import android.graphics.Rect;
import android.os.Build;
import android.util.Log;
import android.view.View;
import android.view.WindowInsets;
import j$.util.Objects;
import java.lang.reflect.Field;
import java.lang.reflect.Method;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public abstract class r6d extends x6d {
    public static boolean i = false;
    public static Method j;
    public static Class k;
    public static Field l;
    public static Field m;
    public final WindowInsets c;
    public os5[] d;
    public os5 e;
    public a7d f;
    public os5 g;
    public int h;

    public r6d(a7d a7dVar, WindowInsets windowInsets) {
        super(a7dVar);
        this.e = null;
        this.c = windowInsets;
    }

    public static boolean B(int i2, int i3) {
        return (i2 & 6) == (i3 & 6);
    }

    private os5 u(int i2, boolean z) {
        os5 os5Var = os5.e;
        for (int i3 = 1; i3 <= 512; i3 <<= 1) {
            if ((i2 & i3) != 0) {
                os5Var = os5.a(os5Var, v(i3, z));
            }
        }
        return os5Var;
    }

    private os5 w() {
        a7d a7dVar = this.f;
        return a7dVar != null ? a7dVar.a.i() : os5.e;
    }

    private os5 x(View view) {
        if (Build.VERSION.SDK_INT >= 30) {
            fhc.f("getVisibleInsets() should not be called on API >= 30. Use WindowInsets.isVisible() instead.");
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
                    return os5.b(rect.left, rect.top, rect.right, rect.bottom);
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

    public void A(os5 os5Var) {
        this.g = os5Var;
    }

    @Override // x6d
    public void d(View view) {
        os5 x = x(view);
        if (x == null) {
            x = os5.e;
        }
        A(x);
    }

    @Override // x6d
    public boolean equals(Object obj) {
        if (!super.equals(obj)) {
            return false;
        }
        r6d r6dVar = (r6d) obj;
        return Objects.equals(this.g, r6dVar.g) && B(this.h, r6dVar.h);
    }

    @Override // x6d
    public os5 f(int i2) {
        return u(i2, false);
    }

    @Override // x6d
    public os5 g(int i2) {
        return u(i2, true);
    }

    @Override // x6d
    public final os5 k() {
        os5 os5Var = this.e;
        if (os5Var != null) {
            return os5Var;
        }
        WindowInsets windowInsets = this.c;
        os5 b = os5.b(windowInsets.getSystemWindowInsetLeft(), windowInsets.getSystemWindowInsetTop(), windowInsets.getSystemWindowInsetRight(), windowInsets.getSystemWindowInsetBottom());
        this.e = b;
        return b;
    }

    @Override // x6d
    public a7d m(int i2, int i3, int i4, int i5) {
        a7d h = a7d.h(null, this.c);
        int i6 = Build.VERSION.SDK_INT;
        q6d p6dVar = i6 >= 34 ? new p6d(h) : i6 >= 30 ? new o6d(h) : i6 >= 29 ? new n6d(h) : new m6d(h);
        p6dVar.g(a7d.e(k(), i2, i3, i4, i5));
        p6dVar.e(a7d.e(i(), i2, i3, i4, i5));
        return p6dVar.b();
    }

    @Override // x6d
    public boolean o() {
        return this.c.isRound();
    }

    @Override // x6d
    public boolean p(int i2) {
        for (int i3 = 1; i3 <= 512; i3 <<= 1) {
            if ((i2 & i3) != 0 && !y(i3)) {
                return false;
            }
        }
        return true;
    }

    @Override // x6d
    public void q(os5[] os5VarArr) {
        this.d = os5VarArr;
    }

    @Override // x6d
    public void r(a7d a7dVar) {
        this.f = a7dVar;
    }

    @Override // x6d
    public void t(int i2) {
        this.h = i2;
    }

    public os5 v(int i2, boolean z) {
        os5 i3;
        int i4;
        int i5;
        int i6;
        int i7;
        os5 os5Var = os5.e;
        int i8 = 0;
        if (i2 != 1) {
            if (i2 != 2) {
                if (i2 == 8) {
                    os5[] os5VarArr = this.d;
                    i3 = os5VarArr != null ? os5VarArr[t7f.a(8)] : null;
                    if (i3 != null) {
                        return i3;
                    }
                    os5 k2 = k();
                    os5 w = w();
                    int i9 = k2.d;
                    if (i9 > w.d) {
                        return os5.b(0, 0, 0, i9);
                    }
                    os5 os5Var2 = this.g;
                    if (os5Var2 != null && !os5Var2.equals(os5Var) && (i4 = this.g.d) > w.d) {
                        return os5.b(0, 0, 0, i4);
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
                        a7d a7dVar = this.f;
                        pp3 e = a7dVar != null ? a7dVar.a.e() : e();
                        if (e != null) {
                            if (Build.VERSION.SDK_INT >= 28) {
                                int n = go.n(e.a);
                                i6 = go.p(e.a);
                                i7 = go.o(e.a);
                                i8 = go.m(e.a);
                                i5 = n;
                            } else {
                                i5 = 0;
                                i6 = 0;
                                i7 = 0;
                            }
                            return os5.b(i5, i6, i7, i8);
                        }
                    }
                }
            } else {
                if (z) {
                    os5 w2 = w();
                    os5 i10 = i();
                    return os5.b(Math.max(w2.a, i10.a), 0, Math.max(w2.c, i10.c), Math.max(w2.d, i10.d));
                }
                if ((this.h & 2) == 0) {
                    os5 k3 = k();
                    a7d a7dVar2 = this.f;
                    i3 = a7dVar2 != null ? a7dVar2.a.i() : null;
                    int i11 = k3.d;
                    if (i3 != null) {
                        i11 = Math.min(i11, i3.d);
                    }
                    return os5.b(k3.a, 0, k3.c, i11);
                }
            }
        } else {
            if (z) {
                return os5.b(0, Math.max(w().b, k().b), 0, 0);
            }
            if ((this.h & 4) == 0) {
                return os5.b(0, k().b, 0, 0);
            }
        }
        return os5Var;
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
        return !v(i2, false).equals(os5.e);
    }
}
