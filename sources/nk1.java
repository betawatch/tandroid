// default package

import android.app.Activity;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class nk1 extends dg9 {
    public final /* synthetic */ rk1 d0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public nk1(rk1 rk1Var, Activity activity, rxb rxbVar, vk1 vk1Var) {
        super(activity, rxbVar, vk1Var);
        this.d0 = rk1Var;
    }

    @Override // vsc, android.view.View
    public final boolean canScrollHorizontally(int i) {
        return this.d0.y.Q0 && super.canScrollHorizontally(i);
    }
}
