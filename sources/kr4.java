// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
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
