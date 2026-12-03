// default package

import android.graphics.Rect;
import android.os.Build;
import android.util.Log;
import android.view.View;
import android.view.WindowInsets;
import j$.util.Objects;
import java.lang.reflect.Field;
import java.lang.reflect.Method;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes.dex */
public abstract class u8d extends a9d {
    public static boolean i = false;
    public static Method j;
    public static Class k;
    public static Field l;
    public static Field m;
    public final WindowInsets c;
    public gu5[] d;
    public gu5 e;
    public d9d f;
    public gu5 g;
    public int h;

    public u8d(d9d d9dVar, WindowInsets windowInsets) {
        super(d9dVar);
        this.e = null;
        this.c = windowInsets;
    }

    public static boolean B(int i2, int i3) {
        return (i2 & 6) == (i3 & 6);
    }

    private gu5 u(int i2, boolean z) {
        gu5 gu5Var = gu5.e;
        for (int i3 = 1; i3 <= 512; i3 <<= 1) {
            if ((i2 & i3) != 0) {
                gu5Var = gu5.a(gu5Var, v(i3, z));
            }
        }
        return gu5Var;
    }

    private gu5 w() {
        d9d d9dVar = this.f;
        return d9dVar != null ? d9dVar.a.i() : gu5.e;
    }

    private gu5 x(View view) {
        if (Build.VERSION.SDK_INT >= 30) {
            rkc.e("getVisibleInsets() should not be called on API >= 30. Use WindowInsets.isVisible() instead.");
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
                    return gu5.b(rect.left, rect.top, rect.right, rect.bottom);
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

    public void A(gu5 gu5Var) {
        this.g = gu5Var;
    }

    @Override // a9d
    public void d(View view) {
        gu5 x = x(view);
        if (x == null) {
            x = gu5.e;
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
    public gu5 f(int i2) {
        return u(i2, false);
    }

    @Override // a9d
    public gu5 g(int i2) {
        return u(i2, true);
    }

    @Override // a9d
    public final gu5 k() {
        gu5 gu5Var = this.e;
        if (gu5Var != null) {
            return gu5Var;
        }
        WindowInsets windowInsets = this.c;
        gu5 b = gu5.b(windowInsets.getSystemWindowInsetLeft(), windowInsets.getSystemWindowInsetTop(), windowInsets.getSystemWindowInsetRight(), windowInsets.getSystemWindowInsetBottom());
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
    public void q(gu5[] gu5VarArr) {
        this.d = gu5VarArr;
    }

    @Override // a9d
    public void r(d9d d9dVar) {
        this.f = d9dVar;
    }

    @Override // a9d
    public void t(int i2) {
        this.h = i2;
    }

    public gu5 v(int i2, boolean z) {
        gu5 i3;
        int i4;
        int i5;
        int i6;
        int i7;
        gu5 gu5Var = gu5.e;
        int i8 = 0;
        if (i2 != 1) {
            if (i2 != 2) {
                if (i2 == 8) {
                    gu5[] gu5VarArr = this.d;
                    i3 = gu5VarArr != null ? gu5VarArr[w9f.a(8)] : null;
                    if (i3 != null) {
                        return i3;
                    }
                    gu5 k2 = k();
                    gu5 w = w();
                    int i9 = k2.d;
                    if (i9 > w.d) {
                        return gu5.b(0, 0, 0, i9);
                    }
                    gu5 gu5Var2 = this.g;
                    if (gu5Var2 != null && !gu5Var2.equals(gu5Var) && (i4 = this.g.d) > w.d) {
                        return gu5.b(0, 0, 0, i4);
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
                        er3 e = d9dVar != null ? d9dVar.a.e() : e();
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
                            return gu5.b(i5, i6, i7, i8);
                        }
                    }
                }
            } else {
                if (z) {
                    gu5 w2 = w();
                    gu5 i10 = i();
                    return gu5.b(Math.max(w2.a, i10.a), 0, Math.max(w2.c, i10.c), Math.max(w2.d, i10.d));
                }
                if ((this.h & 2) == 0) {
                    gu5 k3 = k();
                    d9d d9dVar2 = this.f;
                    i3 = d9dVar2 != null ? d9dVar2.a.i() : null;
                    int i11 = k3.d;
                    if (i3 != null) {
                        i11 = Math.min(i11, i3.d);
                    }
                    return gu5.b(k3.a, 0, k3.c, i11);
                }
            }
        } else {
            if (z) {
                return gu5.b(0, Math.max(w().b, k().b), 0, 0);
            }
            if ((this.h & 4) == 0) {
                return gu5.b(0, k().b, 0, 0);
            }
        }
        return gu5Var;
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
        return !v(i2, false).equals(gu5.e);
    }
}
