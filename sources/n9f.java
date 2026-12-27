// default package

import android.graphics.Rect;
import android.os.Build;
import android.util.Log;
import android.view.View;
import android.view.WindowInsets;
import j$.util.Objects;
import java.lang.reflect.Field;
import java.lang.reflect.Method;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public abstract class n9f extends t9f {
    public static boolean i = false;
    public static Method j;
    public static Class k;
    public static Field l;
    public static Field m;
    public final WindowInsets c;
    public t26[] d;
    public t26 e;
    public w9f f;
    public t26 g;
    public int h;

    public n9f(w9f w9fVar, WindowInsets windowInsets) {
        super(w9fVar);
        this.e = null;
        this.c = windowInsets;
    }

    public static boolean B(int i2, int i3) {
        return (i2 & 6) == (i3 & 6);
    }

    private t26 u(int i2, boolean z) {
        t26 t26Var = t26.e;
        for (int i3 = 1; i3 <= 512; i3 <<= 1) {
            if ((i2 & i3) != 0) {
                t26Var = t26.a(t26Var, v(i3, z));
            }
        }
        return t26Var;
    }

    private t26 w() {
        w9f w9fVar = this.f;
        return w9fVar != null ? w9fVar.a.i() : t26.e;
    }

    private t26 x(View view) {
        if (Build.VERSION.SDK_INT >= 30) {
            y5f.c("getVisibleInsets() should not be called on API >= 30. Use WindowInsets.isVisible() instead.");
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
                    return t26.b(rect.left, rect.top, rect.right, rect.bottom);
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

    public void A(t26 t26Var) {
        this.g = t26Var;
    }

    @Override // t9f
    public void d(View view) {
        t26 x = x(view);
        if (x == null) {
            x = t26.e;
        }
        A(x);
    }

    @Override // t9f
    public boolean equals(Object obj) {
        if (!super.equals(obj)) {
            return false;
        }
        n9f n9fVar = (n9f) obj;
        return Objects.equals(this.g, n9fVar.g) && B(this.h, n9fVar.h);
    }

    @Override // t9f
    public t26 f(int i2) {
        return u(i2, false);
    }

    @Override // t9f
    public t26 g(int i2) {
        return u(i2, true);
    }

    @Override // t9f
    public final t26 k() {
        t26 t26Var = this.e;
        if (t26Var != null) {
            return t26Var;
        }
        WindowInsets windowInsets = this.c;
        t26 b = t26.b(windowInsets.getSystemWindowInsetLeft(), windowInsets.getSystemWindowInsetTop(), windowInsets.getSystemWindowInsetRight(), windowInsets.getSystemWindowInsetBottom());
        this.e = b;
        return b;
    }

    @Override // t9f
    public w9f m(int i2, int i3, int i4, int i5) {
        w9f h = w9f.h(null, this.c);
        int i6 = Build.VERSION.SDK_INT;
        m9f l9fVar = i6 >= 34 ? new l9f(h) : i6 >= 30 ? new k9f(h) : i6 >= 29 ? new j9f(h) : new i9f(h);
        l9fVar.h(w9f.e(k(), i2, i3, i4, i5));
        l9fVar.f(w9f.e(i(), i2, i3, i4, i5));
        return l9fVar.b();
    }

    @Override // t9f
    public boolean o() {
        return this.c.isRound();
    }

    @Override // t9f
    public boolean p(int i2) {
        for (int i3 = 1; i3 <= 512; i3 <<= 1) {
            if ((i2 & i3) != 0 && !y(i3)) {
                return false;
            }
        }
        return true;
    }

    @Override // t9f
    public void q(t26[] t26VarArr) {
        this.d = t26VarArr;
    }

    @Override // t9f
    public void r(w9f w9fVar) {
        this.f = w9fVar;
    }

    @Override // t9f
    public void t(int i2) {
        this.h = i2;
    }

    public t26 v(int i2, boolean z) {
        t26 i3;
        int i4;
        int i5;
        int i6;
        int i7;
        t26 t26Var = t26.e;
        int i8 = 0;
        if (i2 != 1) {
            if (i2 != 2) {
                if (i2 == 8) {
                    t26[] t26VarArr = this.d;
                    i3 = t26VarArr != null ? t26VarArr[lbh.a(8)] : null;
                    if (i3 != null) {
                        return i3;
                    }
                    t26 k2 = k();
                    t26 w = w();
                    int i9 = k2.d;
                    if (i9 > w.d) {
                        return t26.b(0, 0, 0, i9);
                    }
                    t26 t26Var2 = this.g;
                    if (t26Var2 != null && !t26Var2.equals(t26Var) && (i4 = this.g.d) > w.d) {
                        return t26.b(0, 0, 0, i4);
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
                        w9f w9fVar = this.f;
                        sv3 e = w9fVar != null ? w9fVar.a.e() : e();
                        if (e != null) {
                            if (Build.VERSION.SDK_INT >= 28) {
                                int n = fq.n(e.a);
                                i6 = fq.p(e.a);
                                i7 = fq.o(e.a);
                                i8 = fq.m(e.a);
                                i5 = n;
                            } else {
                                i5 = 0;
                                i6 = 0;
                                i7 = 0;
                            }
                            return t26.b(i5, i6, i7, i8);
                        }
                    }
                }
            } else {
                if (z) {
                    t26 w2 = w();
                    t26 i10 = i();
                    return t26.b(Math.max(w2.a, i10.a), 0, Math.max(w2.c, i10.c), Math.max(w2.d, i10.d));
                }
                if ((this.h & 2) == 0) {
                    t26 k3 = k();
                    w9f w9fVar2 = this.f;
                    i3 = w9fVar2 != null ? w9fVar2.a.i() : null;
                    int i11 = k3.d;
                    if (i3 != null) {
                        i11 = Math.min(i11, i3.d);
                    }
                    return t26.b(k3.a, 0, k3.c, i11);
                }
            }
        } else {
            if (z) {
                return t26.b(0, Math.max(w().b, k().b), 0, 0);
            }
            if ((this.h & 4) == 0) {
                return t26.b(0, k().b, 0, 0);
            }
        }
        return t26Var;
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
        return !v(i2, false).equals(t26.e);
    }
}
