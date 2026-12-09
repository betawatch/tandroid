// default package

import android.content.Context;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class pu1 extends mr0 {
    public final /* synthetic */ tu1 M;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pu1(tu1 tu1Var, Context context, int i, iwb iwbVar) {
        super(i, iwbVar, context);
        this.M = tu1Var;
    }

    @Override // mr0
    public final int getSideMenuWidth() {
        kw1 kw1Var = this.M.R;
        int i = kw1.Md;
        return kw1Var.n7();
    }
}
