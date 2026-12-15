// default package

import android.os.Build;
import android.view.View;
import android.view.WindowInsets;
import j$.util.Objects;
import java.util.WeakHashMap;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class ndd {
    public static final ndd b;
    public final kdd a;

    static {
        int i = Build.VERSION.SDK_INT;
        if (i >= 34) {
            b = jdd.s;
        } else if (i >= 30) {
            b = idd.r;
        } else {
            b = kdd.b;
        }
    }

    public ndd(WindowInsets windowInsets) {
        int i = Build.VERSION.SDK_INT;
        if (i >= 34) {
            this.a = new jdd(this, windowInsets);
            return;
        }
        if (i >= 30) {
            this.a = new idd(this, windowInsets);
            return;
        }
        if (i >= 29) {
            this.a = new hdd(this, windowInsets);
        } else if (i >= 28) {
            this.a = new gdd(this, windowInsets);
        } else {
            this.a = new fdd(this, windowInsets);
        }
    }

    public static uw5 e(uw5 uw5Var, int i, int i2, int i3, int i4) {
        int max = Math.max(0, uw5Var.a - i);
        int max2 = Math.max(0, uw5Var.b - i2);
        int max3 = Math.max(0, uw5Var.c - i3);
        int max4 = Math.max(0, uw5Var.d - i4);
        return (max == i && max2 == i2 && max3 == i3 && max4 == i4) ? uw5Var : uw5.b(max, max2, max3, max4);
    }

    public static ndd h(View view, WindowInsets windowInsets) {
        windowInsets.getClass();
        ndd nddVar = new ndd(windowInsets);
        if (view != null && view.isAttachedToWindow()) {
            WeakHashMap weakHashMap = rrc.a;
            ndd a = krc.a(view);
            kdd kddVar = nddVar.a;
            kddVar.r(a);
            kddVar.d(view.getRootView());
            kddVar.t(view.getWindowSystemUiVisibility());
        }
        return nddVar;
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
        if (obj instanceof ndd) {
            return Objects.equals(this.a, ((ndd) obj).a);
        }
        return false;
    }

    public final ndd f(int i, int i2, int i3, int i4) {
        int i5 = Build.VERSION.SDK_INT;
        ddd cddVar = i5 >= 34 ? new cdd(this) : i5 >= 30 ? new bdd(this) : i5 >= 29 ? new add(this) : new zcd(this);
        cddVar.h(uw5.b(i, i2, i3, i4));
        return cddVar.b();
    }

    public final WindowInsets g() {
        kdd kddVar = this.a;
        if (kddVar instanceof edd) {
            return ((edd) kddVar).c;
        }
        return null;
    }

    public final int hashCode() {
        kdd kddVar = this.a;
        if (kddVar == null) {
            return 0;
        }
        return kddVar.hashCode();
    }

    public ndd() {
        this.a = new kdd(this);
    }
}
