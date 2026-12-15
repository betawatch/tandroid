// default package

import java.util.List;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class b37 {
    public final yu5 a;
    public final int b;
    public final long c;

    public b37(List list, int i, long j) {
        this.a = yu5.q(list);
        this.b = i;
        this.c = j;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b37)) {
            return false;
        }
        b37 b37Var = (b37) obj;
        return this.a.equals(b37Var.a) && this.b == b37Var.b && this.c == b37Var.c;
    }

    public final int hashCode() {
        return d4f.b(this.c) + (((this.a.hashCode() * 31) + this.b) * 31);
    }
}
