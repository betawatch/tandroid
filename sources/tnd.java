// default package

import android.graphics.Rect;
import android.os.Build;
import android.util.Log;
import android.view.View;
import android.view.WindowInsets;
import j$.util.Objects;
import java.lang.reflect.Field;
import java.lang.reflect.Method;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public abstract class tnd extends znd {
    public static boolean i = false;
    public static Method j;
    public static Class k;
    public static Field l;
    public static Field m;
    public final WindowInsets c;
    public u16[] d;
    public u16 e;
    public cod f;
    public u16 g;
    public int h;

    public tnd(cod codVar, WindowInsets windowInsets) {
        super(codVar);
        this.e = null;
        this.c = windowInsets;
    }

    public static boolean B(int i2, int i3) {
        return (i2 & 6) == (i3 & 6);
    }

    private u16 u(int i2, boolean z) {
        u16 u16Var = u16.e;
        for (int i3 = 1; i3 <= 512; i3 <<= 1) {
            if ((i2 & i3) != 0) {
                u16Var = u16.a(u16Var, v(i3, z));
            }
        }
        return u16Var;
    }

    private u16 w() {
        cod codVar = this.f;
        return codVar != null ? codVar.a.i() : u16.e;
    }

    private u16 x(View view) {
        if (Build.VERSION.SDK_INT >= 30) {
            nhc.i("getVisibleInsets() should not be called on API >= 30. Use WindowInsets.isVisible() instead.");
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
                    return u16.b(rect.left, rect.top, rect.right, rect.bottom);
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

    public void A(u16 u16Var) {
        this.g = u16Var;
    }

    @Override // znd
    public void d(View view) {
        u16 x = x(view);
        if (x == null) {
            x = u16.e;
        }
        A(x);
    }

    @Override // znd
    public boolean equals(Object obj) {
        if (!super.equals(obj)) {
            return false;
        }
        tnd tndVar = (tnd) obj;
        return Objects.equals(this.g, tndVar.g) && B(this.h, tndVar.h);
    }

    @Override // znd
    public u16 f(int i2) {
        return u(i2, false);
    }

    @Override // znd
    public u16 g(int i2) {
        return u(i2, true);
    }

    @Override // znd
    public final u16 k() {
        u16 u16Var = this.e;
        if (u16Var != null) {
            return u16Var;
        }
        WindowInsets windowInsets = this.c;
        u16 b = u16.b(windowInsets.getSystemWindowInsetLeft(), windowInsets.getSystemWindowInsetTop(), windowInsets.getSystemWindowInsetRight(), windowInsets.getSystemWindowInsetBottom());
        this.e = b;
        return b;
    }

    @Override // znd
    public cod m(int i2, int i3, int i4, int i5) {
        cod h = cod.h(null, this.c);
        int i6 = Build.VERSION.SDK_INT;
        snd rndVar = i6 >= 34 ? new rnd(h) : i6 >= 30 ? new qnd(h) : i6 >= 29 ? new pnd(h) : new ond(h);
        rndVar.h(cod.e(k(), i2, i3, i4, i5));
        rndVar.f(cod.e(i(), i2, i3, i4, i5));
        return rndVar.b();
    }

    @Override // znd
    public boolean o() {
        return this.c.isRound();
    }

    @Override // znd
    public boolean p(int i2) {
        for (int i3 = 1; i3 <= 512; i3 <<= 1) {
            if ((i2 & i3) != 0 && !y(i3)) {
                return false;
            }
        }
        return true;
    }

    @Override // znd
    public void q(u16[] u16VarArr) {
        this.d = u16VarArr;
    }

    @Override // znd
    public void r(cod codVar) {
        this.f = codVar;
    }

    @Override // znd
    public void t(int i2) {
        this.h = i2;
    }

    public u16 v(int i2, boolean z) {
        u16 i3;
        int i4;
        int i5;
        int i6;
        int i7;
        u16 u16Var = u16.e;
        int i8 = 0;
        if (i2 != 1) {
            if (i2 != 2) {
                if (i2 == 8) {
                    u16[] u16VarArr = this.d;
                    i3 = u16VarArr != null ? u16VarArr[npf.a(8)] : null;
                    if (i3 != null) {
                        return i3;
                    }
                    u16 k2 = k();
                    u16 w = w();
                    int i9 = k2.d;
                    if (i9 > w.d) {
                        return u16.b(0, 0, 0, i9);
                    }
                    u16 u16Var2 = this.g;
                    if (u16Var2 != null && !u16Var2.equals(u16Var) && (i4 = this.g.d) > w.d) {
                        return u16.b(0, 0, 0, i4);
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
                        cod codVar = this.f;
                        ru3 e = codVar != null ? codVar.a.e() : e();
                        if (e != null) {
                            if (Build.VERSION.SDK_INT >= 28) {
                                int n = hp.n(e.a);
                                i6 = hp.p(e.a);
                                i7 = hp.o(e.a);
                                i8 = hp.m(e.a);
                                i5 = n;
                            } else {
                                i5 = 0;
                                i6 = 0;
                                i7 = 0;
                            }
                            return u16.b(i5, i6, i7, i8);
                        }
                    }
                }
            } else {
                if (z) {
                    u16 w2 = w();
                    u16 i10 = i();
                    return u16.b(Math.max(w2.a, i10.a), 0, Math.max(w2.c, i10.c), Math.max(w2.d, i10.d));
                }
                if ((this.h & 2) == 0) {
                    u16 k3 = k();
                    cod codVar2 = this.f;
                    i3 = codVar2 != null ? codVar2.a.i() : null;
                    int i11 = k3.d;
                    if (i3 != null) {
                        i11 = Math.min(i11, i3.d);
                    }
                    return u16.b(k3.a, 0, k3.c, i11);
                }
            }
        } else {
            if (z) {
                return u16.b(0, Math.max(w().b, k().b), 0, 0);
            }
            if ((this.h & 4) == 0) {
                return u16.b(0, k().b, 0, 0);
            }
        }
        return u16Var;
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
        return !v(i2, false).equals(u16.e);
    }
}
