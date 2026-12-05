// default package

import android.os.Build;
import android.view.View;
import android.view.WindowInsets;
import j$.util.Objects;
import java.util.WeakHashMap;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class tad {
    public static final tad b;
    public final qad a;

    static {
        int i = Build.VERSION.SDK_INT;
        if (i >= 34) {
            b = pad.s;
        } else if (i >= 30) {
            b = oad.r;
        } else {
            b = qad.b;
        }
    }

    public tad(WindowInsets windowInsets) {
        int i = Build.VERSION.SDK_INT;
        if (i >= 34) {
            this.a = new pad(this, windowInsets);
            return;
        }
        if (i >= 30) {
            this.a = new oad(this, windowInsets);
            return;
        }
        if (i >= 29) {
            this.a = new nad(this, windowInsets);
        } else if (i >= 28) {
            this.a = new mad(this, windowInsets);
        } else {
            this.a = new lad(this, windowInsets);
        }
    }

    public static nu5 e(nu5 nu5Var, int i, int i2, int i3, int i4) {
        int max = Math.max(0, nu5Var.a - i);
        int max2 = Math.max(0, nu5Var.b - i2);
        int max3 = Math.max(0, nu5Var.c - i3);
        int max4 = Math.max(0, nu5Var.d - i4);
        return (max == i && max2 == i2 && max3 == i3 && max4 == i4) ? nu5Var : nu5.b(max, max2, max3, max4);
    }

    public static tad h(View view, WindowInsets windowInsets) {
        windowInsets.getClass();
        tad tadVar = new tad(windowInsets);
        if (view != null && view.isAttachedToWindow()) {
            WeakHashMap weakHashMap = zoc.a;
            tad a = soc.a(view);
            qad qadVar = tadVar.a;
            qadVar.r(a);
            qadVar.d(view.getRootView());
            qadVar.t(view.getWindowSystemUiVisibility());
        }
        return tadVar;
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
        if (obj instanceof tad) {
            return Objects.equals(this.a, ((tad) obj).a);
        }
        return false;
    }

    public final tad f(int i, int i2, int i3, int i4) {
        int i5 = Build.VERSION.SDK_INT;
        jad iadVar = i5 >= 34 ? new iad(this) : i5 >= 30 ? new had(this) : i5 >= 29 ? new gad(this) : new fad(this);
        iadVar.g(nu5.b(i, i2, i3, i4));
        return iadVar.b();
    }

    public final WindowInsets g() {
        qad qadVar = this.a;
        if (qadVar instanceof kad) {
            return ((kad) qadVar).c;
        }
        return null;
    }

    public final int hashCode() {
        qad qadVar = this.a;
        if (qadVar == null) {
            return 0;
        }
        return qadVar.hashCode();
    }

    public tad() {
        this.a = new qad(this);
    }
}
