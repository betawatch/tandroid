// default package

import java.util.List;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class e27 {
    public final bu5 a;
    public final int b;
    public final long c;

    public e27(List list, int i, long j) {
        this.a = bu5.q(list);
        this.b = i;
        this.c = j;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e27)) {
            return false;
        }
        e27 e27Var = (e27) obj;
        return this.a.equals(e27Var.a) && this.b == e27Var.b && this.c == e27Var.c;
    }

    public final int hashCode() {
        return z1f.b(this.c) + (((this.a.hashCode() * 31) + this.b) * 31);
    }
}
