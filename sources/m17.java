// default package

import java.util.List;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class m17 {
    public final ys5 a;
    public final int b;
    public final long c;

    public m17(List list, int i, long j) {
        this.a = ys5.q(list);
        this.b = i;
        this.c = j;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof m17)) {
            return false;
        }
        m17 m17Var = (m17) obj;
        return this.a.equals(m17Var.a) && this.b == m17Var.b && this.c == m17Var.c;
    }

    public final int hashCode() {
        return l1f.b(this.c) + (((this.a.hashCode() * 31) + this.b) * 31);
    }
}
