// default package

import java.util.List;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class e37 {
    public final bv5 a;
    public final int b;
    public final long c;

    public e37(List list, int i, long j) {
        this.a = bv5.q(list);
        this.b = i;
        this.c = j;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e37)) {
            return false;
        }
        e37 e37Var = (e37) obj;
        return this.a.equals(e37Var.a) && this.b == e37Var.b && this.c == e37Var.c;
    }

    public final int hashCode() {
        return h4f.b(this.c) + (((this.a.hashCode() * 31) + this.b) * 31);
    }
}
