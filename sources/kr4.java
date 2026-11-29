// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class kr4 implements jr4 {
    public final int a;
    public final /* synthetic */ mr4 b;

    public kr4(mr4 mr4Var, int i) {
        this.b = mr4Var;
        this.a = i;
    }

    @Override // jr4
    public final boolean a(ArrayList arrayList, ArrayList arrayList2) {
        mr4 mr4Var = this.b;
        jq4 jq4Var = mr4Var.z;
        int i = this.a;
        if (jq4Var == null || i >= 0 || !jq4Var.l().T(-1, 0)) {
            return mr4Var.U(arrayList, arrayList2, i, 1);
        }
        return false;
    }
}
