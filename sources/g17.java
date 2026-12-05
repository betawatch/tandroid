// default package

import java.util.List;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class g17 {
    public final rs5 a;
    public final int b;
    public final long c;

    public g17(List list, int i, long j) {
        this.a = rs5.q(list);
        this.b = i;
        this.c = j;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof g17)) {
            return false;
        }
        g17 g17Var = (g17) obj;
        return this.a.equals(g17Var.a) && this.b == g17Var.b && this.c == g17Var.c;
    }

    public final int hashCode() {
        return h1f.b(this.c) + (((this.a.hashCode() * 31) + this.b) * 31);
    }
}
