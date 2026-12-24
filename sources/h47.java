// default package

import java.util.List;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public final class h47 {
    public final lv5 a;
    public final int b;
    public final long c;

    public h47(List list, int i, long j) {
        this.a = lv5.q(list);
        this.b = i;
        this.c = j;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof h47)) {
            return false;
        }
        h47 h47Var = (h47) obj;
        return this.a.equals(h47Var.a) && this.b == h47Var.b && this.c == h47Var.c;
    }

    public final int hashCode() {
        return l7f.b(this.c) + (((this.a.hashCode() * 31) + this.b) * 31);
    }
}
