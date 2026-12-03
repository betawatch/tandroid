// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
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
