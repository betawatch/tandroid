// default package

import android.os.Build;
import android.view.View;
import android.view.WindowInsets;
import j$.util.Objects;
import java.util.WeakHashMap;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class mbg {
    public static final mbg b;
    public final jbg a;

    static {
        int i = Build.VERSION.SDK_INT;
        if (i >= 34) {
            b = ibg.s;
        } else if (i >= 30) {
            b = hbg.r;
        } else {
            b = jbg.b;
        }
    }

    public mbg(WindowInsets windowInsets) {
        int i = Build.VERSION.SDK_INT;
        if (i >= 34) {
            this.a = new ibg(this, windowInsets);
            return;
        }
        if (i >= 30) {
            this.a = new hbg(this, windowInsets);
            return;
        }
        if (i >= 29) {
            this.a = new gbg(this, windowInsets);
        } else if (i >= 28) {
            this.a = new fbg(this, windowInsets);
        } else {
            this.a = new ebg(this, windowInsets);
        }
    }

    public static wr5 e(wr5 wr5Var, int i, int i2, int i3, int i4) {
        int max = Math.max(0, wr5Var.a - i);
        int max2 = Math.max(0, wr5Var.b - i2);
        int max3 = Math.max(0, wr5Var.c - i3);
        int max4 = Math.max(0, wr5Var.d - i4);
        return (max == i && max2 == i2 && max3 == i3 && max4 == i4) ? wr5Var : wr5.b(max, max2, max3, max4);
    }

    public static mbg h(View view, WindowInsets windowInsets) {
        windowInsets.getClass();
        mbg mbgVar = new mbg(windowInsets);
        if (view != null && view.isAttachedToWindow()) {
            WeakHashMap weakHashMap = eqf.a;
            mbg a = xpf.a(view);
            jbg jbgVar = mbgVar.a;
            jbgVar.r(a);
            jbgVar.d(view.getRootView());
            jbgVar.t(view.getWindowSystemUiVisibility());
        }
        return mbgVar;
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
        if (obj instanceof mbg) {
            return Objects.equals(this.a, ((mbg) obj).a);
        }
        return false;
    }

    public final mbg f(int i, int i2, int i3, int i4) {
        int i5 = Build.VERSION.SDK_INT;
        cbg bbgVar = i5 >= 34 ? new bbg(this) : i5 >= 30 ? new abg(this) : i5 >= 29 ? new zag(this) : new yag(this);
        bbgVar.h(wr5.b(i, i2, i3, i4));
        return bbgVar.b();
    }

    public final WindowInsets g() {
        jbg jbgVar = this.a;
        if (jbgVar instanceof dbg) {
            return ((dbg) jbgVar).c;
        }
        return null;
    }

    public final int hashCode() {
        jbg jbgVar = this.a;
        if (jbgVar == null) {
            return 0;
        }
        return jbgVar.hashCode();
    }

    public mbg() {
        this.a = new jbg(this);
    }
}
