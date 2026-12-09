// default package

import java.util.List;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class q27 {
    public final cu5 a;
    public final int b;
    public final long c;

    public q27(List list, int i, long j) {
        this.a = cu5.q(list);
        this.b = i;
        this.c = j;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof q27)) {
            return false;
        }
        q27 q27Var = (q27) obj;
        return this.a.equals(q27Var.a) && this.b == q27Var.b && this.c == q27Var.c;
    }

    public final int hashCode() {
        return i2f.b(this.c) + (((this.a.hashCode() * 31) + this.b) * 31);
    }
}
