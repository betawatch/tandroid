// default package

import android.os.Build;
import android.view.View;
import android.view.WindowInsets;
import j$.util.Objects;
import java.util.WeakHashMap;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class sbd {
    public static final sbd b;
    public final pbd a;

    static {
        int i = Build.VERSION.SDK_INT;
        if (i >= 34) {
            b = obd.s;
        } else if (i >= 30) {
            b = nbd.r;
        } else {
            b = pbd.b;
        }
    }

    public sbd(WindowInsets windowInsets) {
        int i = Build.VERSION.SDK_INT;
        if (i >= 34) {
            this.a = new obd(this, windowInsets);
            return;
        }
        if (i >= 30) {
            this.a = new nbd(this, windowInsets);
            return;
        }
        if (i >= 29) {
            this.a = new mbd(this, windowInsets);
        } else if (i >= 28) {
            this.a = new lbd(this, windowInsets);
        } else {
            this.a = new kbd(this, windowInsets);
        }
    }

    public static yv5 e(yv5 yv5Var, int i, int i2, int i3, int i4) {
        int max = Math.max(0, yv5Var.a - i);
        int max2 = Math.max(0, yv5Var.b - i2);
        int max3 = Math.max(0, yv5Var.c - i3);
        int max4 = Math.max(0, yv5Var.d - i4);
        return (max == i && max2 == i2 && max3 == i3 && max4 == i4) ? yv5Var : yv5.b(max, max2, max3, max4);
    }

    public static sbd h(View view, WindowInsets windowInsets) {
        windowInsets.getClass();
        sbd sbdVar = new sbd(windowInsets);
        if (view != null && view.isAttachedToWindow()) {
            WeakHashMap weakHashMap = aqc.a;
            sbd a = tpc.a(view);
            pbd pbdVar = sbdVar.a;
            pbdVar.r(a);
            pbdVar.d(view.getRootView());
            pbdVar.t(view.getWindowSystemUiVisibility());
        }
        return sbdVar;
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
        if (obj instanceof sbd) {
            return Objects.equals(this.a, ((sbd) obj).a);
        }
        return false;
    }

    public final sbd f(int i, int i2, int i3, int i4) {
        int i5 = Build.VERSION.SDK_INT;
        ibd hbdVar = i5 >= 34 ? new hbd(this) : i5 >= 30 ? new gbd(this) : i5 >= 29 ? new fbd(this) : new ebd(this);
        hbdVar.g(yv5.b(i, i2, i3, i4));
        return hbdVar.b();
    }

    public final WindowInsets g() {
        pbd pbdVar = this.a;
        if (pbdVar instanceof jbd) {
            return ((jbd) pbdVar).c;
        }
        return null;
    }

    public final int hashCode() {
        pbd pbdVar = this.a;
        if (pbdVar == null) {
            return 0;
        }
        return pbdVar.hashCode();
    }

    public sbd() {
        this.a = new pbd(this);
    }
}
