// default package

import android.os.Build;
import android.view.View;
import android.view.WindowInsets;
import j$.util.Objects;
import java.util.WeakHashMap;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class h8f {
    public static final h8f b;
    public final e8f a;

    static {
        int i = Build.VERSION.SDK_INT;
        if (i >= 34) {
            b = d8f.s;
        } else if (i >= 30) {
            b = c8f.r;
        } else {
            b = e8f.b;
        }
    }

    public h8f(WindowInsets windowInsets) {
        int i = Build.VERSION.SDK_INT;
        if (i >= 34) {
            this.a = new d8f(this, windowInsets);
            return;
        }
        if (i >= 30) {
            this.a = new c8f(this, windowInsets);
            return;
        }
        if (i >= 29) {
            this.a = new b8f(this, windowInsets);
        } else if (i >= 28) {
            this.a = new a8f(this, windowInsets);
        } else {
            this.a = new z7f(this, windowInsets);
        }
    }

    public static r26 e(r26 r26Var, int i, int i2, int i3, int i4) {
        int max = Math.max(0, r26Var.a - i);
        int max2 = Math.max(0, r26Var.b - i2);
        int max3 = Math.max(0, r26Var.c - i3);
        int max4 = Math.max(0, r26Var.d - i4);
        return (max == i && max2 == i2 && max3 == i3 && max4 == i4) ? r26Var : r26.b(max, max2, max3, max4);
    }

    public static h8f h(View view, WindowInsets windowInsets) {
        windowInsets.getClass();
        h8f h8fVar = new h8f(windowInsets);
        if (view != null && view.isAttachedToWindow()) {
            WeakHashMap weakHashMap = dme.a;
            h8f a = wle.a(view);
            e8f e8fVar = h8fVar.a;
            e8fVar.r(a);
            e8fVar.d(view.getRootView());
            e8fVar.t(view.getWindowSystemUiVisibility());
        }
        return h8fVar;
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
        if (obj instanceof h8f) {
            return Objects.equals(this.a, ((h8f) obj).a);
        }
        return false;
    }

    public final h8f f(int i, int i2, int i3, int i4) {
        int i5 = Build.VERSION.SDK_INT;
        x7f w7fVar = i5 >= 34 ? new w7f(this) : i5 >= 30 ? new v7f(this) : i5 >= 29 ? new u7f(this) : new t7f(this);
        w7fVar.h(r26.b(i, i2, i3, i4));
        return w7fVar.b();
    }

    public final WindowInsets g() {
        e8f e8fVar = this.a;
        if (e8fVar instanceof y7f) {
            return ((y7f) e8fVar).c;
        }
        return null;
    }

    public final int hashCode() {
        e8f e8fVar = this.a;
        if (e8fVar == null) {
            return 0;
        }
        return e8fVar.hashCode();
    }

    public h8f() {
        this.a = new e8f(this);
    }
}
