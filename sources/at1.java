// default package

import android.content.Context;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class at1 extends nw1 {
    public final /* synthetic */ gw1 N;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public at1(gw1 gw1Var, Context context, rxb rxbVar, sr1 sr1Var, tm0 tm0Var) {
        super(context, rxbVar, sr1Var, tm0Var);
        this.N = gw1Var;
    }

    @Override // nw1, android.view.View
    public final void setVisibility(int i) {
        super.setVisibility(i);
        this.N.Jd.s(3, i == 0, getMeasuredWidth() > 0);
    }
}
