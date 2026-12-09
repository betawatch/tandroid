// default package

import android.app.Activity;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class nk1 extends kf9 {
    public final /* synthetic */ rk1 d0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public nk1(rk1 rk1Var, Activity activity, iwb iwbVar, vk1 vk1Var) {
        super(activity, iwbVar, vk1Var);
        this.d0 = rk1Var;
    }

    @Override // mrc, android.view.View
    public final boolean canScrollHorizontally(int i) {
        return this.d0.x.Q0 && super.canScrollHorizontally(i);
    }
}
