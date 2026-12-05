// default package

import java.util.Arrays;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class kpf {
    public final Boolean a;
    public final Boolean b;
    public final Boolean c;
    public final Boolean d;
    public final Boolean e;

    public /* synthetic */ kpf(rn2 rn2Var) {
        this.a = (Boolean) rn2Var.b;
        this.b = (Boolean) rn2Var.c;
        this.c = (Boolean) rn2Var.d;
        this.d = (Boolean) rn2Var.e;
        this.e = (Boolean) rn2Var.f;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof kpf)) {
            return false;
        }
        kpf kpfVar = (kpf) obj;
        return k3f.a(this.a, kpfVar.a) && k3f.a(this.b, kpfVar.b) && k3f.a(this.c, kpfVar.c) && k3f.a(this.d, kpfVar.d) && k3f.a(this.e, kpfVar.e);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b, this.c, this.d, this.e});
    }
}
