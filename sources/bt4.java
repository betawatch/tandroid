// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes.dex */
public final class bt4 implements at4 {
    public final int a;
    public final /* synthetic */ dt4 b;

    public bt4(dt4 dt4Var, int i) {
        this.b = dt4Var;
        this.a = i;
    }

    @Override // at4
    public final boolean a(ArrayList arrayList, ArrayList arrayList2) {
        dt4 dt4Var = this.b;
        as4 as4Var = dt4Var.z;
        int i = this.a;
        if (as4Var == null || i >= 0 || !as4Var.l().T(-1, 0)) {
            return dt4Var.U(arrayList, arrayList2, i, 1);
        }
        return false;
    }
}
