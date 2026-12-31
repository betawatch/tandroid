// default package

import java.util.Arrays;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class pfg {
    public final vp a;
    public final sa4 b;

    public /* synthetic */ pfg(vp vpVar, sa4 sa4Var) {
        this.a = vpVar;
        this.b = sa4Var;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof pfg)) {
            return false;
        }
        pfg pfgVar = (pfg) obj;
        return t5i.a(this.a, pfgVar.a) && t5i.a(this.b, pfgVar.b);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b});
    }

    public final String toString() {
        nw3 nw3Var = new nw3(this);
        nw3Var.j(this.a, "key");
        nw3Var.j(this.b, "feature");
        return nw3Var.toString();
    }
}
