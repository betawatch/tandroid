// default package

import java.util.Arrays;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class gtd {
    public final iq a;
    public final ng4 b;

    public /* synthetic */ gtd(iq iqVar, ng4 ng4Var) {
        this.a = iqVar;
        this.b = ng4Var;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof gtd)) {
            return false;
        }
        gtd gtdVar = (gtd) obj;
        return lif.a(this.a, gtdVar.a) && lif.a(this.b, gtdVar.b);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b});
    }

    public final String toString() {
        at4 at4Var = new at4(this);
        at4Var.b(this.a, "key");
        at4Var.b(this.b, "feature");
        return at4Var.toString();
    }
}
