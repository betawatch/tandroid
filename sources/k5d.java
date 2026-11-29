// default package

import android.graphics.Rect;
import android.os.Build;
import android.util.Log;
import android.view.View;
import android.view.WindowInsets;
import j$.util.Objects;
import java.lang.reflect.Field;
import java.lang.reflect.Method;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public abstract class k5d extends q5d {
    public static boolean i = false;
    public static Method j;
    public static Class k;
    public static Field l;
    public static Field m;
    public final WindowInsets c;
    public gs5[] d;
    public gs5 e;
    public t5d f;
    public gs5 g;
    public int h;

    public k5d(t5d t5dVar, WindowInsets windowInsets) {
        super(t5dVar);
        this.e = null;
        this.c = windowInsets;
    }

    public static boolean B(int i2, int i3) {
        return (i2 & 6) == (i3 & 6);
    }

    private gs5 u(int i2, boolean z) {
        gs5 gs5Var = gs5.e;
        for (int i3 = 1; i3 <= 512; i3 <<= 1) {
            if ((i2 & i3) != 0) {
                gs5Var = gs5.a(gs5Var, v(i3, z));
            }
        }
        return gs5Var;
    }

    private gs5 w() {
        t5d t5dVar = this.f;
        return t5dVar != null ? t5dVar.a.i() : gs5.e;
    }

    private gs5 x(View view) {
        if (Build.VERSION.SDK_INT >= 30) {
            xjc.f("getVisibleInsets() should not be called on API >= 30. Use WindowInsets.isVisible() instead.");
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
                    return gs5.b(rect.left, rect.top, rect.right, rect.bottom);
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

    public void A(gs5 gs5Var) {
        this.g = gs5Var;
    }

    @Override // q5d
    public void d(View view) {
        gs5 x = x(view);
        if (x == null) {
            x = gs5.e;
        }
        A(x);
    }

    @Override // q5d
    public boolean equals(Object obj) {
        if (!super.equals(obj)) {
            return false;
        }
        k5d k5dVar = (k5d) obj;
        return Objects.equals(this.g, k5dVar.g) && B(this.h, k5dVar.h);
    }

    @Override // q5d
    public gs5 f(int i2) {
        return u(i2, false);
    }

    @Override // q5d
    public gs5 g(int i2) {
        return u(i2, true);
    }

    @Override // q5d
    public final gs5 k() {
        gs5 gs5Var = this.e;
        if (gs5Var != null) {
            return gs5Var;
        }
        WindowInsets windowInsets = this.c;
        gs5 b = gs5.b(windowInsets.getSystemWindowInsetLeft(), windowInsets.getSystemWindowInsetTop(), windowInsets.getSystemWindowInsetRight(), windowInsets.getSystemWindowInsetBottom());
        this.e = b;
        return b;
    }

    @Override // q5d
    public t5d m(int i2, int i3, int i4, int i5) {
        t5d h = t5d.h(null, this.c);
        int i6 = Build.VERSION.SDK_INT;
        j5d i5dVar = i6 >= 34 ? new i5d(h) : i6 >= 30 ? new h5d(h) : i6 >= 29 ? new g5d(h) : new f5d(h);
        i5dVar.g(t5d.e(k(), i2, i3, i4, i5));
        i5dVar.e(t5d.e(i(), i2, i3, i4, i5));
        return i5dVar.b();
    }

    @Override // q5d
    public boolean o() {
        return this.c.isRound();
    }

    @Override // q5d
    public boolean p(int i2) {
        for (int i3 = 1; i3 <= 512; i3 <<= 1) {
            if ((i2 & i3) != 0 && !y(i3)) {
                return false;
            }
        }
        return true;
    }

    @Override // q5d
    public void q(gs5[] gs5VarArr) {
        this.d = gs5VarArr;
    }

    @Override // q5d
    public void r(t5d t5dVar) {
        this.f = t5dVar;
    }

    @Override // q5d
    public void t(int i2) {
        this.h = i2;
    }

    public gs5 v(int i2, boolean z) {
        gs5 i3;
        int i4;
        int i5;
        int i6;
        int i7;
        gs5 gs5Var = gs5.e;
        int i8 = 0;
        if (i2 != 1) {
            if (i2 != 2) {
                if (i2 == 8) {
                    gs5[] gs5VarArr = this.d;
                    i3 = gs5VarArr != null ? gs5VarArr[l6f.a(8)] : null;
                    if (i3 != null) {
                        return i3;
                    }
                    gs5 k2 = k();
                    gs5 w = w();
                    int i9 = k2.d;
                    if (i9 > w.d) {
                        return gs5.b(0, 0, 0, i9);
                    }
                    gs5 gs5Var2 = this.g;
                    if (gs5Var2 != null && !gs5Var2.equals(gs5Var) && (i4 = this.g.d) > w.d) {
                        return gs5.b(0, 0, 0, i4);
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
                        t5d t5dVar = this.f;
                        jq3 e = t5dVar != null ? t5dVar.a.e() : e();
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
                            return gs5.b(i5, i6, i7, i8);
                        }
                    }
                }
            } else {
                if (z) {
                    gs5 w2 = w();
                    gs5 i10 = i();
                    return gs5.b(Math.max(w2.a, i10.a), 0, Math.max(w2.c, i10.c), Math.max(w2.d, i10.d));
                }
                if ((this.h & 2) == 0) {
                    gs5 k3 = k();
                    t5d t5dVar2 = this.f;
                    i3 = t5dVar2 != null ? t5dVar2.a.i() : null;
                    int i11 = k3.d;
                    if (i3 != null) {
                        i11 = Math.min(i11, i3.d);
                    }
                    return gs5.b(k3.a, 0, k3.c, i11);
                }
            }
        } else {
            if (z) {
                return gs5.b(0, Math.max(w().b, k().b), 0, 0);
            }
            if ((this.h & 4) == 0) {
                return gs5.b(0, k().b, 0, 0);
            }
        }
        return gs5Var;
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
        return !v(i2, false).equals(gs5.e);
    }
}
