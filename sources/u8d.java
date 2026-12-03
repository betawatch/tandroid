// default package

import android.graphics.Rect;
import android.os.Build;
import android.util.Log;
import android.view.View;
import android.view.WindowInsets;
import j$.util.Objects;
import java.lang.reflect.Field;
import java.lang.reflect.Method;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public abstract class u8d extends a9d {
    public static boolean i = false;
    public static Method j;
    public static Class k;
    public static Field l;
    public static Field m;
    public final WindowInsets c;
    public eu5[] d;
    public eu5 e;
    public d9d f;
    public eu5 g;
    public int h;

    public u8d(d9d d9dVar, WindowInsets windowInsets) {
        super(d9dVar);
        this.e = null;
        this.c = windowInsets;
    }

    public static boolean B(int i2, int i3) {
        return (i2 & 6) == (i3 & 6);
    }

    private eu5 u(int i2, boolean z) {
        eu5 eu5Var = eu5.e;
        for (int i3 = 1; i3 <= 512; i3 <<= 1) {
            if ((i2 & i3) != 0) {
                eu5Var = eu5.a(eu5Var, v(i3, z));
            }
        }
        return eu5Var;
    }

    private eu5 w() {
        d9d d9dVar = this.f;
        return d9dVar != null ? d9dVar.a.i() : eu5.e;
    }

    private eu5 x(View view) {
        if (Build.VERSION.SDK_INT >= 30) {
            qkc.e("getVisibleInsets() should not be called on API >= 30. Use WindowInsets.isVisible() instead.");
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
                    return eu5.b(rect.left, rect.top, rect.right, rect.bottom);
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

    public void A(eu5 eu5Var) {
        this.g = eu5Var;
    }

    @Override // a9d
    public void d(View view) {
        eu5 x = x(view);
        if (x == null) {
            x = eu5.e;
        }
        A(x);
    }

    @Override // a9d
    public boolean equals(Object obj) {
        if (!super.equals(obj)) {
            return false;
        }
        u8d u8dVar = (u8d) obj;
        return Objects.equals(this.g, u8dVar.g) && B(this.h, u8dVar.h);
    }

    @Override // a9d
    public eu5 f(int i2) {
        return u(i2, false);
    }

    @Override // a9d
    public eu5 g(int i2) {
        return u(i2, true);
    }

    @Override // a9d
    public final eu5 k() {
        eu5 eu5Var = this.e;
        if (eu5Var != null) {
            return eu5Var;
        }
        WindowInsets windowInsets = this.c;
        eu5 b = eu5.b(windowInsets.getSystemWindowInsetLeft(), windowInsets.getSystemWindowInsetTop(), windowInsets.getSystemWindowInsetRight(), windowInsets.getSystemWindowInsetBottom());
        this.e = b;
        return b;
    }

    @Override // a9d
    public d9d m(int i2, int i3, int i4, int i5) {
        d9d h = d9d.h(null, this.c);
        int i6 = Build.VERSION.SDK_INT;
        t8d s8dVar = i6 >= 34 ? new s8d(h) : i6 >= 30 ? new r8d(h) : i6 >= 29 ? new q8d(h) : new p8d(h);
        s8dVar.g(d9d.e(k(), i2, i3, i4, i5));
        s8dVar.e(d9d.e(i(), i2, i3, i4, i5));
        return s8dVar.b();
    }

    @Override // a9d
    public boolean o() {
        return this.c.isRound();
    }

    @Override // a9d
    public boolean p(int i2) {
        for (int i3 = 1; i3 <= 512; i3 <<= 1) {
            if ((i2 & i3) != 0 && !y(i3)) {
                return false;
            }
        }
        return true;
    }

    @Override // a9d
    public void q(eu5[] eu5VarArr) {
        this.d = eu5VarArr;
    }

    @Override // a9d
    public void r(d9d d9dVar) {
        this.f = d9dVar;
    }

    @Override // a9d
    public void t(int i2) {
        this.h = i2;
    }

    public eu5 v(int i2, boolean z) {
        eu5 i3;
        int i4;
        int i5;
        int i6;
        int i7;
        eu5 eu5Var = eu5.e;
        int i8 = 0;
        if (i2 != 1) {
            if (i2 != 2) {
                if (i2 == 8) {
                    eu5[] eu5VarArr = this.d;
                    i3 = eu5VarArr != null ? eu5VarArr[w9f.a(8)] : null;
                    if (i3 != null) {
                        return i3;
                    }
                    eu5 k2 = k();
                    eu5 w = w();
                    int i9 = k2.d;
                    if (i9 > w.d) {
                        return eu5.b(0, 0, 0, i9);
                    }
                    eu5 eu5Var2 = this.g;
                    if (eu5Var2 != null && !eu5Var2.equals(eu5Var) && (i4 = this.g.d) > w.d) {
                        return eu5.b(0, 0, 0, i4);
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
                        d9d d9dVar = this.f;
                        dr3 e = d9dVar != null ? d9dVar.a.e() : e();
                        if (e != null) {
                            if (Build.VERSION.SDK_INT >= 28) {
                                int n = so.n(e.a);
                                i6 = so.p(e.a);
                                i7 = so.o(e.a);
                                i8 = so.m(e.a);
                                i5 = n;
                            } else {
                                i5 = 0;
                                i6 = 0;
                                i7 = 0;
                            }
                            return eu5.b(i5, i6, i7, i8);
                        }
                    }
                }
            } else {
                if (z) {
                    eu5 w2 = w();
                    eu5 i10 = i();
                    return eu5.b(Math.max(w2.a, i10.a), 0, Math.max(w2.c, i10.c), Math.max(w2.d, i10.d));
                }
                if ((this.h & 2) == 0) {
                    eu5 k3 = k();
                    d9d d9dVar2 = this.f;
                    i3 = d9dVar2 != null ? d9dVar2.a.i() : null;
                    int i11 = k3.d;
                    if (i3 != null) {
                        i11 = Math.min(i11, i3.d);
                    }
                    return eu5.b(k3.a, 0, k3.c, i11);
                }
            }
        } else {
            if (z) {
                return eu5.b(0, Math.max(w().b, k().b), 0, 0);
            }
            if ((this.h & 4) == 0) {
                return eu5.b(0, k().b, 0, 0);
            }
        }
        return eu5Var;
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
        return !v(i2, false).equals(eu5.e);
    }
}
