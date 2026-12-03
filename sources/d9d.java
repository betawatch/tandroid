// default package

import android.os.Build;
import android.view.View;
import android.view.WindowInsets;
import j$.util.Objects;
import java.util.WeakHashMap;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes.dex */
public final class d9d {
    public static final d9d b;
    public final a9d a;

    static {
        int i = Build.VERSION.SDK_INT;
        if (i >= 34) {
            b = z8d.s;
        } else if (i >= 30) {
            b = y8d.r;
        } else {
            b = a9d.b;
        }
    }

    public d9d(WindowInsets windowInsets) {
        int i = Build.VERSION.SDK_INT;
        if (i >= 34) {
            this.a = new z8d(this, windowInsets);
            return;
        }
        if (i >= 30) {
            this.a = new y8d(this, windowInsets);
            return;
        }
        if (i >= 29) {
            this.a = new x8d(this, windowInsets);
        } else if (i >= 28) {
            this.a = new w8d(this, windowInsets);
        } else {
            this.a = new v8d(this, windowInsets);
        }
    }

    public static gu5 e(gu5 gu5Var, int i, int i2, int i3, int i4) {
        int max = Math.max(0, gu5Var.a - i);
        int max2 = Math.max(0, gu5Var.b - i2);
        int max3 = Math.max(0, gu5Var.c - i3);
        int max4 = Math.max(0, gu5Var.d - i4);
        return (max == i && max2 == i2 && max3 == i3 && max4 == i4) ? gu5Var : gu5.b(max, max2, max3, max4);
    }

    public static d9d h(View view, WindowInsets windowInsets) {
        windowInsets.getClass();
        d9d d9dVar = new d9d(windowInsets);
        if (view != null && view.isAttachedToWindow()) {
            WeakHashMap weakHashMap = knc.a;
            d9d a = dnc.a(view);
            a9d a9dVar = d9dVar.a;
            a9dVar.r(a);
            a9dVar.d(view.getRootView());
            a9dVar.t(view.getWindowSystemUiVisibility());
        }
        return d9dVar;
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
        if (obj instanceof d9d) {
            return Objects.equals(this.a, ((d9d) obj).a);
        }
        return false;
    }

    public final d9d f(int i, int i2, int i3, int i4) {
        int i5 = Build.VERSION.SDK_INT;
        t8d s8dVar = i5 >= 34 ? new s8d(this) : i5 >= 30 ? new r8d(this) : i5 >= 29 ? new q8d(this) : new p8d(this);
        s8dVar.g(gu5.b(i, i2, i3, i4));
        return s8dVar.b();
    }

    public final WindowInsets g() {
        a9d a9dVar = this.a;
        if (a9dVar instanceof u8d) {
            return ((u8d) a9dVar).c;
        }
        return null;
    }

    public final int hashCode() {
        a9d a9dVar = this.a;
        if (a9dVar == null) {
            return 0;
        }
        return a9dVar.hashCode();
    }

    public d9d() {
        this.a = new a9d(this);
    }
}
