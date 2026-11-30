// default package

import java.util.List;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class dz6 {
    public final sq5 a;
    public final int b;
    public final long c;

    public dz6(List list, int i, long j) {
        this.a = sq5.q(list);
        this.b = i;
        this.c = j;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof dz6)) {
            return false;
        }
        dz6 dz6Var = (dz6) obj;
        return this.a.equals(dz6Var.a) && this.b == dz6Var.b && this.c == dz6Var.c;
    }

    public final int hashCode() {
        return pxe.b(this.c) + (((this.a.hashCode() * 31) + this.b) * 31);
    }
}
