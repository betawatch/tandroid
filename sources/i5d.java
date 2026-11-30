// default package

import android.os.Build;
import android.view.View;
import android.view.WindowInsets;
import j$.util.Objects;
import java.util.WeakHashMap;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class i5d {
    public static final i5d b;
    public final f5d a;

    static {
        int i = Build.VERSION.SDK_INT;
        if (i >= 34) {
            b = e5d.s;
        } else if (i >= 30) {
            b = d5d.r;
        } else {
            b = f5d.b;
        }
    }

    public i5d(WindowInsets windowInsets) {
        int i = Build.VERSION.SDK_INT;
        if (i >= 34) {
            this.a = new e5d(this, windowInsets);
            return;
        }
        if (i >= 30) {
            this.a = new d5d(this, windowInsets);
            return;
        }
        if (i >= 29) {
            this.a = new c5d(this, windowInsets);
        } else if (i >= 28) {
            this.a = new b5d(this, windowInsets);
        } else {
            this.a = new a5d(this, windowInsets);
        }
    }

    public static lr5 e(lr5 lr5Var, int i, int i2, int i3, int i4) {
        int max = Math.max(0, lr5Var.a - i);
        int max2 = Math.max(0, lr5Var.b - i2);
        int max3 = Math.max(0, lr5Var.c - i3);
        int max4 = Math.max(0, lr5Var.d - i4);
        return (max == i && max2 == i2 && max3 == i3 && max4 == i4) ? lr5Var : lr5.b(max, max2, max3, max4);
    }

    public static i5d h(View view, WindowInsets windowInsets) {
        windowInsets.getClass();
        i5d i5dVar = new i5d(windowInsets);
        if (view != null && view.isAttachedToWindow()) {
            WeakHashMap weakHashMap = zjc.a;
            i5d a = sjc.a(view);
            f5d f5dVar = i5dVar.a;
            f5dVar.r(a);
            f5dVar.d(view.getRootView());
            f5dVar.t(view.getWindowSystemUiVisibility());
        }
        return i5dVar;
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
        if (obj instanceof i5d) {
            return Objects.equals(this.a, ((i5d) obj).a);
        }
        return false;
    }

    public final i5d f(int i, int i2, int i3, int i4) {
        int i5 = Build.VERSION.SDK_INT;
        y4d x4dVar = i5 >= 34 ? new x4d(this) : i5 >= 30 ? new w4d(this) : i5 >= 29 ? new v4d(this) : new u4d(this);
        x4dVar.g(lr5.b(i, i2, i3, i4));
        return x4dVar.b();
    }

    public final WindowInsets g() {
        f5d f5dVar = this.a;
        if (f5dVar instanceof z4d) {
            return ((z4d) f5dVar).c;
        }
        return null;
    }

    public final int hashCode() {
        f5d f5dVar = this.a;
        if (f5dVar == null) {
            return 0;
        }
        return f5dVar.hashCode();
    }

    public i5d() {
        this.a = new f5d(this);
    }
}
