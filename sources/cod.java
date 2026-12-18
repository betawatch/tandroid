// default package

import android.os.Build;
import android.view.View;
import android.view.WindowInsets;
import j$.util.Objects;
import java.util.WeakHashMap;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class cod {
    public static final cod b;
    public final znd a;

    static {
        int i = Build.VERSION.SDK_INT;
        if (i >= 34) {
            b = ynd.s;
        } else if (i >= 30) {
            b = xnd.r;
        } else {
            b = znd.b;
        }
    }

    public cod(WindowInsets windowInsets) {
        int i = Build.VERSION.SDK_INT;
        if (i >= 34) {
            this.a = new ynd(this, windowInsets);
            return;
        }
        if (i >= 30) {
            this.a = new xnd(this, windowInsets);
            return;
        }
        if (i >= 29) {
            this.a = new wnd(this, windowInsets);
        } else if (i >= 28) {
            this.a = new vnd(this, windowInsets);
        } else {
            this.a = new und(this, windowInsets);
        }
    }

    public static u16 e(u16 u16Var, int i, int i2, int i3, int i4) {
        int max = Math.max(0, u16Var.a - i);
        int max2 = Math.max(0, u16Var.b - i2);
        int max3 = Math.max(0, u16Var.c - i3);
        int max4 = Math.max(0, u16Var.d - i4);
        return (max == i && max2 == i2 && max3 == i3 && max4 == i4) ? u16Var : u16.b(max, max2, max3, max4);
    }

    public static cod h(View view, WindowInsets windowInsets) {
        windowInsets.getClass();
        cod codVar = new cod(windowInsets);
        if (view != null && view.isAttachedToWindow()) {
            WeakHashMap weakHashMap = c2d.a;
            cod a = v1d.a(view);
            znd zndVar = codVar.a;
            zndVar.r(a);
            zndVar.d(view.getRootView());
            zndVar.t(view.getWindowSystemUiVisibility());
        }
        return codVar;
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
        if (obj instanceof cod) {
            return Objects.equals(this.a, ((cod) obj).a);
        }
        return false;
    }

    public final cod f(int i, int i2, int i3, int i4) {
        int i5 = Build.VERSION.SDK_INT;
        snd rndVar = i5 >= 34 ? new rnd(this) : i5 >= 30 ? new qnd(this) : i5 >= 29 ? new pnd(this) : new ond(this);
        rndVar.h(u16.b(i, i2, i3, i4));
        return rndVar.b();
    }

    public final WindowInsets g() {
        znd zndVar = this.a;
        if (zndVar instanceof tnd) {
            return ((tnd) zndVar).c;
        }
        return null;
    }

    public final int hashCode() {
        znd zndVar = this.a;
        if (zndVar == null) {
            return 0;
        }
        return zndVar.hashCode();
    }

    public cod() {
        this.a = new znd(this);
    }
}
