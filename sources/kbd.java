// default package

import android.os.Build;
import android.view.View;
import android.view.WindowInsets;
import j$.util.Objects;
import java.util.WeakHashMap;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class kbd {
    public static final kbd b;
    public final hbd a;

    static {
        int i = Build.VERSION.SDK_INT;
        if (i >= 34) {
            b = gbd.s;
        } else if (i >= 30) {
            b = fbd.r;
        } else {
            b = hbd.b;
        }
    }

    public kbd(WindowInsets windowInsets) {
        int i = Build.VERSION.SDK_INT;
        if (i >= 34) {
            this.a = new gbd(this, windowInsets);
            return;
        }
        if (i >= 30) {
            this.a = new fbd(this, windowInsets);
            return;
        }
        if (i >= 29) {
            this.a = new ebd(this, windowInsets);
        } else if (i >= 28) {
            this.a = new dbd(this, windowInsets);
        } else {
            this.a = new cbd(this, windowInsets);
        }
    }

    public static xv5 e(xv5 xv5Var, int i, int i2, int i3, int i4) {
        int max = Math.max(0, xv5Var.a - i);
        int max2 = Math.max(0, xv5Var.b - i2);
        int max3 = Math.max(0, xv5Var.c - i3);
        int max4 = Math.max(0, xv5Var.d - i4);
        return (max == i && max2 == i2 && max3 == i3 && max4 == i4) ? xv5Var : xv5.b(max, max2, max3, max4);
    }

    public static kbd h(View view, WindowInsets windowInsets) {
        windowInsets.getClass();
        kbd kbdVar = new kbd(windowInsets);
        if (view != null && view.isAttachedToWindow()) {
            WeakHashMap weakHashMap = qpc.a;
            kbd a = jpc.a(view);
            hbd hbdVar = kbdVar.a;
            hbdVar.r(a);
            hbdVar.d(view.getRootView());
            hbdVar.t(view.getWindowSystemUiVisibility());
        }
        return kbdVar;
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
        if (obj instanceof kbd) {
            return Objects.equals(this.a, ((kbd) obj).a);
        }
        return false;
    }

    public final kbd f(int i, int i2, int i3, int i4) {
        int i5 = Build.VERSION.SDK_INT;
        abd zadVar = i5 >= 34 ? new zad(this) : i5 >= 30 ? new yad(this) : i5 >= 29 ? new xad(this) : new wad(this);
        zadVar.h(xv5.b(i, i2, i3, i4));
        return zadVar.b();
    }

    public final WindowInsets g() {
        hbd hbdVar = this.a;
        if (hbdVar instanceof bbd) {
            return ((bbd) hbdVar).c;
        }
        return null;
    }

    public final int hashCode() {
        hbd hbdVar = this.a;
        if (hbdVar == null) {
            return 0;
        }
        return hbdVar.hashCode();
    }

    public kbd() {
        this.a = new hbd(this);
    }
}
