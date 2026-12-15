// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class du4 implements cu4 {
    public final int a;
    public final /* synthetic */ fu4 b;

    public du4(fu4 fu4Var, int i) {
        this.b = fu4Var;
        this.a = i;
    }

    @Override // cu4
    public final boolean a(ArrayList arrayList, ArrayList arrayList2) {
        fu4 fu4Var = this.b;
        bt4 bt4Var = fu4Var.z;
        int i = this.a;
        if (bt4Var == null || i >= 0 || !bt4Var.l().T(-1, 0)) {
            return fu4Var.U(arrayList, arrayList2, i, 1);
        }
        return false;
    }
}
