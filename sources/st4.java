// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class st4 implements rt4 {
    public final int a;
    public final /* synthetic */ ut4 b;

    public st4(ut4 ut4Var, int i) {
        this.b = ut4Var;
        this.a = i;
    }

    @Override // rt4
    public final boolean a(ArrayList arrayList, ArrayList arrayList2) {
        ut4 ut4Var = this.b;
        qs4 qs4Var = ut4Var.z;
        int i = this.a;
        if (qs4Var == null || i >= 0 || !qs4Var.l().T(-1, 0)) {
            return ut4Var.U(arrayList, arrayList2, i, 1);
        }
        return false;
    }
}
