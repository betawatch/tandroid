// default package

import java.util.List;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes.dex */
public final class b07 {
    public final or5 a;
    public final int b;
    public final long c;

    public b07(List list, int i, long j) {
        this.a = or5.q(list);
        this.b = i;
        this.c = j;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b07)) {
            return false;
        }
        b07 b07Var = (b07) obj;
        return this.a.equals(b07Var.a) && this.b == b07Var.b && this.c == b07Var.c;
    }

    public final int hashCode() {
        return tye.b(this.c) + (((this.a.hashCode() * 31) + this.b) * 31);
    }
}
