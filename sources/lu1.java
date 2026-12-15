// default package

import android.content.Context;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class lu1 extends nr0 {
    public final /* synthetic */ pu1 M;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public lu1(pu1 pu1Var, Context context, int i, rxb rxbVar) {
        super(i, rxbVar, context);
        this.M = pu1Var;
    }

    @Override // nr0
    public final int getSideMenuWidth() {
        gw1 gw1Var = this.M.R;
        int i = gw1.Pd;
        return gw1Var.l7();
    }
}
