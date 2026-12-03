// default package

import android.os.Bundle;
import j$.util.Objects;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class oj5 extends b89 {
    public static final String d;
    public static final String e;
    public final boolean b;
    public final boolean c;

    static {
        String str = gic.a;
        d = "1";
        e = "2";
    }

    public oj5() {
        this.b = false;
        this.c = false;
    }

    @Override // b89
    public final boolean b() {
        return this.b;
    }

    @Override // b89
    public final Bundle c() {
        Bundle bundle = new Bundle();
        bundle.putInt(b89.a, 0);
        bundle.putBoolean(d, this.b);
        bundle.putBoolean(e, this.c);
        return bundle;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof oj5)) {
            return false;
        }
        oj5 oj5Var = (oj5) obj;
        return this.c == oj5Var.c && this.b == oj5Var.b;
    }

    public final int hashCode() {
        return Objects.hash(Boolean.valueOf(this.b), Boolean.valueOf(this.c));
    }

    public oj5(boolean z) {
        this.b = true;
        this.c = z;
    }
}
