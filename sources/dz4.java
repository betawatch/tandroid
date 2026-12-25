// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class dz4 implements cz4 {
    public final int a;
    public final /* synthetic */ fz4 b;

    public dz4(fz4 fz4Var, int i) {
        this.b = fz4Var;
        this.a = i;
    }

    @Override // cz4
    public final boolean a(ArrayList arrayList, ArrayList arrayList2) {
        fz4 fz4Var = this.b;
        cy4 cy4Var = fz4Var.z;
        int i = this.a;
        if (cy4Var == null || i >= 0 || !cy4Var.l().T(-1, 0)) {
            return fz4Var.U(arrayList, arrayList2, i, 1);
        }
        return false;
    }
}
