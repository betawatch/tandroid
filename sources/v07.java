// default package

import java.util.List;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes.dex */
public final class v07 {
    public final js5 a;
    public final int b;
    public final long c;

    public v07(List list, int i, long j) {
        this.a = js5.q(list);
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
        return rze.b(this.c) + (((this.a.hashCode() * 31) + this.b) * 31);
    }
}
