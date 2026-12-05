// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class jt4 implements it4 {
    public final int a;
    public final /* synthetic */ lt4 b;

    public jt4(lt4 lt4Var, int i) {
        this.b = lt4Var;
        this.a = i;
    }

    @Override // it4
    public final boolean a(ArrayList arrayList, ArrayList arrayList2) {
        lt4 lt4Var = this.b;
        is4 is4Var = lt4Var.z;
        int i = this.a;
        if (is4Var == null || i >= 0 || !is4Var.l().T(-1, 0)) {
            return lt4Var.U(arrayList, arrayList2, i, 1);
        }
        return false;
    }
}
