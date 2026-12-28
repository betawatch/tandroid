// default package

import java.util.List;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class d37 {
    public final dv5 a;
    public final int b;
    public final long c;

    public d37(List list, int i, long j) {
        this.a = dv5.q(list);
        this.b = i;
        this.c = j;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d37)) {
            return false;
        }
        d37 d37Var = (d37) obj;
        return this.a.equals(d37Var.a) && this.b == d37Var.b && this.c == d37Var.c;
    }

    public final int hashCode() {
        return frh.b(this.c) + (((this.a.hashCode() * 31) + this.b) * 31);
    }
}
