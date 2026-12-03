// default package

import java.util.List;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes.dex */
public final class v07 {
    public final ks5 a;
    public final int b;
    public final long c;

    public v07(List list, int i, long j) {
        this.a = ks5.q(list);
        this.b = i;
        this.c = j;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof v07)) {
            return false;
        }
        v07 v07Var = (v07) obj;
        return this.a.equals(v07Var.a) && this.b == v07Var.b && this.c == v07Var.c;
    }

    public final int hashCode() {
        return qze.b(this.c) + (((this.a.hashCode() * 31) + this.b) * 31);
    }
}
