// default package

import android.graphics.Rect;
import android.os.Build;
import android.util.Log;
import android.view.View;
import android.view.WindowInsets;
import j$.util.Objects;
import java.lang.reflect.Field;
import java.lang.reflect.Method;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public abstract class bbd extends hbd {
    public static boolean i = false;
    public static Method j;
    public static Class k;
    public static Field l;
    public static Field m;
    public final WindowInsets c;
    public xv5[] d;
    public xv5 e;
    public kbd f;
    public xv5 g;
    public int h;

    public bbd(kbd kbdVar, WindowInsets windowInsets) {
        super(kbdVar);
        this.e = null;
        this.c = windowInsets;
    }

    public static boolean B(int i2, int i3) {
        return (i2 & 6) == (i3 & 6);
    }

    private xv5 u(int i2, boolean z) {
        xv5 xv5Var = xv5.e;
        for (int i3 = 1; i3 <= 512; i3 <<= 1) {
            if ((i2 & i3) != 0) {
                xv5Var = xv5.a(xv5Var, v(i3, z));
            }
        }
        return xv5Var;
    }

    private xv5 w() {
        kbd kbdVar = this.f;
        return kbdVar != null ? kbdVar.a.i() : xv5.e;
    }

    private xv5 x(View view) {
        if (Build.VERSION.SDK_INT >= 30) {
            odc.f("getVisibleInsets() should not be called on API >= 30. Use WindowInsets.isVisible() instead.");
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
                    return xv5.b(rect.left, rect.top, rect.right, rect.bottom);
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

    public void A(xv5 xv5Var) {
        this.g = xv5Var;
    }

    @Override // hbd
    public void d(View view) {
        xv5 x = x(view);
        if (x == null) {
            x = xv5.e;
        }
        A(x);
    }

    @Override // hbd
    public boolean equals(Object obj) {
        if (!super.equals(obj)) {
            return false;
        }
        bbd bbdVar = (bbd) obj;
        return Objects.equals(this.g, bbdVar.g) && B(this.h, bbdVar.h);
    }

    @Override // hbd
    public xv5 f(int i2) {
        return u(i2, false);
    }

    @Override // hbd
    public xv5 g(int i2) {
        return u(i2, true);
    }

    @Override // hbd
    public final xv5 k() {
        xv5 xv5Var = this.e;
        if (xv5Var != null) {
            return xv5Var;
        }
        WindowInsets windowInsets = this.c;
        xv5 b = xv5.b(windowInsets.getSystemWindowInsetLeft(), windowInsets.getSystemWindowInsetTop(), windowInsets.getSystemWindowInsetRight(), windowInsets.getSystemWindowInsetBottom());
        this.e = b;
        return b;
    }

    @Override // hbd
    public kbd m(int i2, int i3, int i4, int i5) {
        kbd h = kbd.h(null, this.c);
        int i6 = Build.VERSION.SDK_INT;
        abd zadVar = i6 >= 34 ? new zad(h) : i6 >= 30 ? new yad(h) : i6 >= 29 ? new xad(h) : new wad(h);
        zadVar.h(kbd.e(k(), i2, i3, i4, i5));
        zadVar.f(kbd.e(i(), i2, i3, i4, i5));
        return zadVar.b();
    }

    @Override // hbd
    public boolean o() {
        return this.c.isRound();
    }

    @Override // hbd
    public boolean p(int i2) {
        for (int i3 = 1; i3 <= 512; i3 <<= 1) {
            if ((i2 & i3) != 0 && !y(i3)) {
                return false;
            }
        }
        return true;
    }

    @Override // hbd
    public void q(xv5[] xv5VarArr) {
        this.d = xv5VarArr;
    }

    @Override // hbd
    public void r(kbd kbdVar) {
        this.f = kbdVar;
    }

    @Override // hbd
    public void t(int i2) {
        this.h = i2;
    }

    public xv5 v(int i2, boolean z) {
        xv5 i3;
        int i4;
        int i5;
        int i6;
        int i7;
        xv5 xv5Var = xv5.e;
        int i8 = 0;
        if (i2 != 1) {
            if (i2 != 2) {
                if (i2 == 8) {
                    xv5[] xv5VarArr = this.d;
                    i3 = xv5VarArr != null ? xv5VarArr[icf.a(8)] : null;
                    if (i3 != null) {
                        return i3;
                    }
                    xv5 k2 = k();
                    xv5 w = w();
                    int i9 = k2.d;
                    if (i9 > w.d) {
                        return xv5.b(0, 0, 0, i9);
                    }
                    xv5 xv5Var2 = this.g;
                    if (xv5Var2 != null && !xv5Var2.equals(xv5Var) && (i4 = this.g.d) > w.d) {
                        return xv5.b(0, 0, 0, i4);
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
                        kbd kbdVar = this.f;
                        lr3 e = kbdVar != null ? kbdVar.a.e() : e();
                        if (e != null) {
                            if (Build.VERSION.SDK_INT >= 28) {
                                int n = fp.n(e.a);
                                i6 = fp.p(e.a);
                                i7 = fp.o(e.a);
                                i8 = fp.m(e.a);
                                i5 = n;
                            } else {
                                i5 = 0;
                                i6 = 0;
                                i7 = 0;
                            }
                            return xv5.b(i5, i6, i7, i8);
                        }
                    }
                }
            } else {
                if (z) {
                    xv5 w2 = w();
                    xv5 i10 = i();
                    return xv5.b(Math.max(w2.a, i10.a), 0, Math.max(w2.c, i10.c), Math.max(w2.d, i10.d));
                }
                if ((this.h & 2) == 0) {
                    xv5 k3 = k();
                    kbd kbdVar2 = this.f;
                    i3 = kbdVar2 != null ? kbdVar2.a.i() : null;
                    int i11 = k3.d;
                    if (i3 != null) {
                        i11 = Math.min(i11, i3.d);
                    }
                    return xv5.b(k3.a, 0, k3.c, i11);
                }
            }
        } else {
            if (z) {
                return xv5.b(0, Math.max(w().b, k().b), 0, 0);
            }
            if ((this.h & 4) == 0) {
                return xv5.b(0, k().b, 0, 0);
            }
        }
        return xv5Var;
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
        return !v(i2, false).equals(xv5.e);
    }
}
