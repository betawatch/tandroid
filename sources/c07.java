// default package

import java.util.List;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class c07 {
    public final pr5 a;
    public final int b;
    public final long c;

    public c07(List list, int i, long j) {
        this.a = pr5.q(list);
        this.b = i;
        this.c = j;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c07)) {
            return false;
        }
        c07 c07Var = (c07) obj;
        return this.a.equals(c07Var.a) && this.b == c07Var.b && this.c == c07Var.c;
    }

    public final int hashCode() {
        return sye.b(this.c) + (((this.a.hashCode() * 31) + this.b) * 31);
    }
}
