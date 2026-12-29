// default package

import android.os.Build;
import android.view.View;
import android.view.WindowInsets;
import j$.util.Objects;
import java.util.WeakHashMap;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class b4g {
    public static final b4g b;
    public final y3g a;

    static {
        int i = Build.VERSION.SDK_INT;
        if (i >= 34) {
            b = x3g.s;
        } else if (i >= 30) {
            b = w3g.r;
        } else {
            b = y3g.b;
        }
    }

    public b4g(WindowInsets windowInsets) {
        int i = Build.VERSION.SDK_INT;
        if (i >= 34) {
            this.a = new x3g(this, windowInsets);
            return;
        }
        if (i >= 30) {
            this.a = new w3g(this, windowInsets);
            return;
        }
        if (i >= 29) {
            this.a = new v3g(this, windowInsets);
        } else if (i >= 28) {
            this.a = new u3g(this, windowInsets);
        } else {
            this.a = new t3g(this, windowInsets);
        }
    }

    public static ex5 e(ex5 ex5Var, int i, int i2, int i3, int i4) {
        int max = Math.max(0, ex5Var.a - i);
        int max2 = Math.max(0, ex5Var.b - i2);
        int max3 = Math.max(0, ex5Var.c - i3);
        int max4 = Math.max(0, ex5Var.d - i4);
        return (max == i && max2 == i2 && max3 == i3 && max4 == i4) ? ex5Var : ex5.b(max, max2, max3, max4);
    }

    public static b4g h(View view, WindowInsets windowInsets) {
        windowInsets.getClass();
        b4g b4gVar = new b4g(windowInsets);
        if (view != null && view.isAttachedToWindow()) {
            WeakHashMap weakHashMap = cif.a;
            b4g a = vhf.a(view);
            y3g y3gVar = b4gVar.a;
            y3gVar.r(a);
            y3gVar.d(view.getRootView());
            y3gVar.t(view.getWindowSystemUiVisibility());
        }
        return b4gVar;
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
        if (obj instanceof b4g) {
            return Objects.equals(this.a, ((b4g) obj).a);
        }
        return false;
    }

    public final b4g f(int i, int i2, int i3, int i4) {
        int i5 = Build.VERSION.SDK_INT;
        r3g q3gVar = i5 >= 34 ? new q3g(this) : i5 >= 30 ? new p3g(this) : i5 >= 29 ? new o3g(this) : new n3g(this);
        q3gVar.h(ex5.b(i, i2, i3, i4));
        return q3gVar.b();
    }

    public final WindowInsets g() {
        y3g y3gVar = this.a;
        if (y3gVar instanceof s3g) {
            return ((s3g) y3gVar).c;
        }
        return null;
    }

    public final int hashCode() {
        y3g y3gVar = this.a;
        if (y3gVar == null) {
            return 0;
        }
        return y3gVar.hashCode();
    }

    public b4g() {
        this.a = new y3g(this);
    }
}
