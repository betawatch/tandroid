// default package

import java.util.Arrays;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class rfd {
    public final gp a;
    public final ib4 b;

    public /* synthetic */ rfd(gp gpVar, ib4 ib4Var) {
        this.a = gpVar;
        this.b = ib4Var;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof rfd)) {
            return false;
        }
        rfd rfdVar = (rfd) obj;
        return m4f.a(this.a, rfdVar.a) && m4f.a(this.b, rfdVar.b);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b});
    }

    public final String toString() {
        kt4 kt4Var = new kt4(this);
        kt4Var.d(this.a, "key");
        kt4Var.d(this.b, "feature");
        return kt4Var.toString();
    }
}
