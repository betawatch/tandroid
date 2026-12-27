// default package

import java.util.List;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class m97 {
    public final r06 a;
    public final int b;
    public final long c;

    public m97(List list, int i, long j) {
        this.a = r06.q(list);
        this.b = i;
        this.c = j;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof m97)) {
            return false;
        }
        m97 m97Var = (m97) obj;
        return this.a.equals(m97Var.a) && this.b == m97Var.b && this.c == m97Var.c;
    }

    public final int hashCode() {
        return czg.b(this.c) + (((this.a.hashCode() * 31) + this.b) * 31);
    }
}
