// default package

import java.util.Arrays;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class ddd {
    public final to a;
    public final ab4 b;

    public /* synthetic */ ddd(to toVar, ab4 ab4Var) {
        this.a = toVar;
        this.b = ab4Var;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof ddd)) {
            return false;
        }
        ddd dddVar = (ddd) obj;
        return p1f.a(this.a, dddVar.a) && p1f.a(this.b, dddVar.b);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b});
    }

    public final String toString() {
        sp4 sp4Var = new sp4(this);
        sp4Var.a(this.a, "key");
        sp4Var.a(this.b, "feature");
        return sp4Var.toString();
    }
}
