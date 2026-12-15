// default package

import android.app.Activity;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class nk1 extends jg9 {
    public final /* synthetic */ rk1 d0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public nk1(rk1 rk1Var, Activity activity, cyb cybVar, vk1 vk1Var) {
        super(activity, cybVar, vk1Var);
        this.d0 = rk1Var;
    }

    @Override // htc, android.view.View
    public final boolean canScrollHorizontally(int i) {
        return this.d0.y.Q0 && super.canScrollHorizontally(i);
    }
}
