// default package

import android.os.Build;
import android.view.View;
import android.view.WindowInsets;
import j$.util.Objects;
import java.util.WeakHashMap;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class rdd {
    public static final rdd b;
    public final odd a;

    static {
        int i = Build.VERSION.SDK_INT;
        if (i >= 34) {
            b = ndd.s;
        } else if (i >= 30) {
            b = mdd.r;
        } else {
            b = odd.b;
        }
    }

    public rdd(WindowInsets windowInsets) {
        int i = Build.VERSION.SDK_INT;
        if (i >= 34) {
            this.a = new ndd(this, windowInsets);
            return;
        }
        if (i >= 30) {
            this.a = new mdd(this, windowInsets);
            return;
        }
        if (i >= 29) {
            this.a = new ldd(this, windowInsets);
        } else if (i >= 28) {
            this.a = new kdd(this, windowInsets);
        } else {
            this.a = new jdd(this, windowInsets);
        }
    }

    public static xw5 e(xw5 xw5Var, int i, int i2, int i3, int i4) {
        int max = Math.max(0, xw5Var.a - i);
        int max2 = Math.max(0, xw5Var.b - i2);
        int max3 = Math.max(0, xw5Var.c - i3);
        int max4 = Math.max(0, xw5Var.d - i4);
        return (max == i && max2 == i2 && max3 == i3 && max4 == i4) ? xw5Var : xw5.b(max, max2, max3, max4);
    }

    public static rdd h(View view, WindowInsets windowInsets) {
        windowInsets.getClass();
        rdd rddVar = new rdd(windowInsets);
        if (view != null && view.isAttachedToWindow()) {
            WeakHashMap weakHashMap = vrc.a;
            rdd a = orc.a(view);
            odd oddVar = rddVar.a;
            oddVar.r(a);
            oddVar.d(view.getRootView());
            oddVar.t(view.getWindowSystemUiVisibility());
        }
        return rddVar;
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
        if (obj instanceof rdd) {
            return Objects.equals(this.a, ((rdd) obj).a);
        }
        return false;
    }

    public final rdd f(int i, int i2, int i3, int i4) {
        int i5 = Build.VERSION.SDK_INT;
        hdd gddVar = i5 >= 34 ? new gdd(this) : i5 >= 30 ? new fdd(this) : i5 >= 29 ? new edd(this) : new ddd(this);
        gddVar.h(xw5.b(i, i2, i3, i4));
        return gddVar.b();
    }

    public final WindowInsets g() {
        odd oddVar = this.a;
        if (oddVar instanceof idd) {
            return ((idd) oddVar).c;
        }
        return null;
    }

    public final int hashCode() {
        odd oddVar = this.a;
        if (oddVar == null) {
            return 0;
        }
        return oddVar.hashCode();
    }

    public rdd() {
        this.a = new odd(this);
    }
}
