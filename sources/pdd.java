// default package

import android.os.Build;
import android.view.View;
import android.view.WindowInsets;
import j$.util.Objects;
import java.util.WeakHashMap;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class pdd {
    public static final pdd b;
    public final mdd a;

    static {
        int i = Build.VERSION.SDK_INT;
        if (i >= 34) {
            b = ldd.s;
        } else if (i >= 30) {
            b = kdd.r;
        } else {
            b = mdd.b;
        }
    }

    public pdd(WindowInsets windowInsets) {
        int i = Build.VERSION.SDK_INT;
        if (i >= 34) {
            this.a = new ldd(this, windowInsets);
            return;
        }
        if (i >= 30) {
            this.a = new kdd(this, windowInsets);
            return;
        }
        if (i >= 29) {
            this.a = new jdd(this, windowInsets);
        } else if (i >= 28) {
            this.a = new idd(this, windowInsets);
        } else {
            this.a = new hdd(this, windowInsets);
        }
    }

    public static vw5 e(vw5 vw5Var, int i, int i2, int i3, int i4) {
        int max = Math.max(0, vw5Var.a - i);
        int max2 = Math.max(0, vw5Var.b - i2);
        int max3 = Math.max(0, vw5Var.c - i3);
        int max4 = Math.max(0, vw5Var.d - i4);
        return (max == i && max2 == i2 && max3 == i3 && max4 == i4) ? vw5Var : vw5.b(max, max2, max3, max4);
    }

    public static pdd h(View view, WindowInsets windowInsets) {
        windowInsets.getClass();
        pdd pddVar = new pdd(windowInsets);
        if (view != null && view.isAttachedToWindow()) {
            WeakHashMap weakHashMap = trc.a;
            pdd a = mrc.a(view);
            mdd mddVar = pddVar.a;
            mddVar.r(a);
            mddVar.d(view.getRootView());
            mddVar.t(view.getWindowSystemUiVisibility());
        }
        return pddVar;
    }

    public final int a() {
        return this.a.k().d;
    }

    public final int b() {
        return this.a.k().a;
    }

    public final int c() {
        return this.a.k().c;
    }

    public final int d() {
        return this.a.k().b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof pdd) {
            return Objects.equals(this.a, ((pdd) obj).a);
        }
        return false;
    }

    public final pdd f(int i, int i2, int i3, int i4) {
        int i5 = Build.VERSION.SDK_INT;
        fdd eddVar = i5 >= 34 ? new edd(this) : i5 >= 30 ? new ddd(this) : i5 >= 29 ? new cdd(this) : new bdd(this);
        eddVar.h(vw5.b(i, i2, i3, i4));
        return eddVar.b();
    }

    public final WindowInsets g() {
        mdd mddVar = this.a;
        if (mddVar instanceof gdd) {
            return ((gdd) mddVar).c;
        }
        return null;
    }

    public final int hashCode() {
        mdd mddVar = this.a;
        if (mddVar == null) {
            return 0;
        }
        return mddVar.hashCode();
    }

    public pdd() {
        this.a = new mdd(this);
    }
}
