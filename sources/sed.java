// default package

import java.util.Arrays;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class sed {
    public final uo a;
    public final ab4 b;

    public /* synthetic */ sed(uo uoVar, ab4 ab4Var) {
        this.a = uoVar;
        this.b = ab4Var;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof sed)) {
            return false;
        }
        sed sedVar = (sed) obj;
        return k3f.a(this.a, sedVar.a) && k3f.a(this.b, sedVar.b);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b});
    }

    public final String toString() {
        cq4 cq4Var = new cq4(this);
        cq4Var.a(this.a, "key");
        cq4Var.a(this.b, "feature");
        return cq4Var.toString();
    }
}
