// default package

import android.os.Build;
import android.view.View;
import android.view.WindowInsets;
import j$.util.Objects;
import java.util.WeakHashMap;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class edd {
    public static final edd b;
    public final bdd a;

    static {
        int i = Build.VERSION.SDK_INT;
        if (i >= 34) {
            b = add.s;
        } else if (i >= 30) {
            b = zcd.r;
        } else {
            b = bdd.b;
        }
    }

    public edd(WindowInsets windowInsets) {
        int i = Build.VERSION.SDK_INT;
        if (i >= 34) {
            this.a = new add(this, windowInsets);
            return;
        }
        if (i >= 30) {
            this.a = new zcd(this, windowInsets);
            return;
        }
        if (i >= 29) {
            this.a = new ycd(this, windowInsets);
        } else if (i >= 28) {
            this.a = new xcd(this, windowInsets);
        } else {
            this.a = new wcd(this, windowInsets);
        }
    }

    public static sw5 e(sw5 sw5Var, int i, int i2, int i3, int i4) {
        int max = Math.max(0, sw5Var.a - i);
        int max2 = Math.max(0, sw5Var.b - i2);
        int max3 = Math.max(0, sw5Var.c - i3);
        int max4 = Math.max(0, sw5Var.d - i4);
        return (max == i && max2 == i2 && max3 == i3 && max4 == i4) ? sw5Var : sw5.b(max, max2, max3, max4);
    }

    public static edd h(View view, WindowInsets windowInsets) {
        windowInsets.getClass();
        edd eddVar = new edd(windowInsets);
        if (view != null && view.isAttachedToWindow()) {
            WeakHashMap weakHashMap = jrc.a;
            edd a = crc.a(view);
            bdd bddVar = eddVar.a;
            bddVar.r(a);
            bddVar.d(view.getRootView());
            bddVar.t(view.getWindowSystemUiVisibility());
        }
        return eddVar;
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
        if (obj instanceof edd) {
            return Objects.equals(this.a, ((edd) obj).a);
        }
        return false;
    }

    public final edd f(int i, int i2, int i3, int i4) {
        int i5 = Build.VERSION.SDK_INT;
        ucd tcdVar = i5 >= 34 ? new tcd(this) : i5 >= 30 ? new scd(this) : i5 >= 29 ? new rcd(this) : new qcd(this);
        tcdVar.h(sw5.b(i, i2, i3, i4));
        return tcdVar.b();
    }

    public final WindowInsets g() {
        bdd bddVar = this.a;
        if (bddVar instanceof vcd) {
            return ((vcd) bddVar).c;
        }
        return null;
    }

    public final int hashCode() {
        bdd bddVar = this.a;
        if (bddVar == null) {
            return 0;
        }
        return bddVar.hashCode();
    }

    public edd() {
        this.a = new bdd(this);
    }
}
