// default package

import android.graphics.Rect;
import android.os.Build;
import android.util.Log;
import android.view.View;
import android.view.WindowInsets;
import j$.util.Objects;
import java.lang.reflect.Field;
import java.lang.reflect.Method;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public abstract class dbg extends jbg {
    public static boolean i = false;
    public static Method j;
    public static Class k;
    public static Field l;
    public static Field m;
    public final WindowInsets c;
    public wr5[] d;
    public wr5 e;
    public mbg f;
    public wr5 g;
    public int h;

    public dbg(mbg mbgVar, WindowInsets windowInsets) {
        super(mbgVar);
        this.e = null;
        this.c = windowInsets;
    }

    public static boolean B(int i2, int i3) {
        return (i2 & 6) == (i3 & 6);
    }

    private wr5 u(int i2, boolean z) {
        wr5 wr5Var = wr5.e;
        for (int i3 = 1; i3 <= 512; i3 <<= 1) {
            if ((i2 & i3) != 0) {
                wr5Var = wr5.a(wr5Var, v(i3, z));
            }
        }
        return wr5Var;
    }

    private wr5 w() {
        mbg mbgVar = this.f;
        return mbgVar != null ? mbgVar.a.i() : wr5.e;
    }

    private wr5 x(View view) {
        if (Build.VERSION.SDK_INT >= 30) {
            o4g.c("getVisibleInsets() should not be called on API >= 30. Use WindowInsets.isVisible() instead.");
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
                    return wr5.b(rect.left, rect.top, rect.right, rect.bottom);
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

    public void A(wr5 wr5Var) {
        this.g = wr5Var;
    }

    @Override // jbg
    public void d(View view) {
        wr5 x = x(view);
        if (x == null) {
            x = wr5.e;
        }
        A(x);
    }

    @Override // jbg
    public boolean equals(Object obj) {
        if (!super.equals(obj)) {
            return false;
        }
        dbg dbgVar = (dbg) obj;
        return Objects.equals(this.g, dbgVar.g) && B(this.h, dbgVar.h);
    }

    @Override // jbg
    public wr5 f(int i2) {
        return u(i2, false);
    }

    @Override // jbg
    public wr5 g(int i2) {
        return u(i2, true);
    }

    @Override // jbg
    public final wr5 k() {
        wr5 wr5Var = this.e;
        if (wr5Var != null) {
            return wr5Var;
        }
        WindowInsets windowInsets = this.c;
        wr5 b = wr5.b(windowInsets.getSystemWindowInsetLeft(), windowInsets.getSystemWindowInsetTop(), windowInsets.getSystemWindowInsetRight(), windowInsets.getSystemWindowInsetBottom());
        this.e = b;
        return b;
    }

    @Override // jbg
    public mbg m(int i2, int i3, int i4, int i5) {
        mbg h = mbg.h(null, this.c);
        int i6 = Build.VERSION.SDK_INT;
        cbg bbgVar = i6 >= 34 ? new bbg(h) : i6 >= 30 ? new abg(h) : i6 >= 29 ? new zag(h) : new yag(h);
        bbgVar.h(mbg.e(k(), i2, i3, i4, i5));
        bbgVar.f(mbg.e(i(), i2, i3, i4, i5));
        return bbgVar.b();
    }

    @Override // jbg
    public boolean o() {
        return this.c.isRound();
    }

    @Override // jbg
    public boolean p(int i2) {
        for (int i3 = 1; i3 <= 512; i3 <<= 1) {
            if ((i2 & i3) != 0 && !y(i3)) {
                return false;
            }
        }
        return true;
    }

    @Override // jbg
    public void q(wr5[] wr5VarArr) {
        this.d = wr5VarArr;
    }

    @Override // jbg
    public void r(mbg mbgVar) {
        this.f = mbgVar;
    }

    @Override // jbg
    public void t(int i2) {
        this.h = i2;
    }

    public wr5 v(int i2, boolean z) {
        wr5 i3;
        int i4;
        int i5;
        int i6;
        int i7;
        wr5 wr5Var = wr5.e;
        int i8 = 0;
        if (i2 != 1) {
            if (i2 != 2) {
                if (i2 == 8) {
                    wr5[] wr5VarArr = this.d;
                    i3 = wr5VarArr != null ? wr5VarArr[tfi.a(8)] : null;
                    if (i3 != null) {
                        return i3;
                    }
                    wr5 k2 = k();
                    wr5 w = w();
                    int i9 = k2.d;
                    if (i9 > w.d) {
                        return wr5.b(0, 0, 0, i9);
                    }
                    wr5 wr5Var2 = this.g;
                    if (wr5Var2 != null && !wr5Var2.equals(wr5Var) && (i4 = this.g.d) > w.d) {
                        return wr5.b(0, 0, 0, i4);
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
                        mbg mbgVar = this.f;
                        tp3 e = mbgVar != null ? mbgVar.a.e() : e();
                        if (e != null) {
                            if (Build.VERSION.SDK_INT >= 28) {
                                int o = up.o(e.a);
                                i6 = up.q(e.a);
                                i7 = up.p(e.a);
                                i8 = up.n(e.a);
                                i5 = o;
                            } else {
                                i5 = 0;
                                i6 = 0;
                                i7 = 0;
                            }
                            return wr5.b(i5, i6, i7, i8);
                        }
                    }
                }
            } else {
                if (z) {
                    wr5 w2 = w();
                    wr5 i10 = i();
                    return wr5.b(Math.max(w2.a, i10.a), 0, Math.max(w2.c, i10.c), Math.max(w2.d, i10.d));
                }
                if ((this.h & 2) == 0) {
                    wr5 k3 = k();
                    mbg mbgVar2 = this.f;
                    i3 = mbgVar2 != null ? mbgVar2.a.i() : null;
                    int i11 = k3.d;
                    if (i3 != null) {
                        i11 = Math.min(i11, i3.d);
                    }
                    return wr5.b(k3.a, 0, k3.c, i11);
                }
            }
        } else {
            if (z) {
                return wr5.b(0, Math.max(w().b, k().b), 0, 0);
            }
            if ((this.h & 4) == 0) {
                return wr5.b(0, k().b, 0, 0);
            }
        }
        return wr5Var;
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
        return !v(i2, false).equals(wr5.e);
    }
}
