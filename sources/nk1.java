// default package

import android.app.Activity;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class nk1 extends gg9 {
    public final /* synthetic */ rk1 d0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public nk1(rk1 rk1Var, Activity activity, yxb yxbVar, vk1 vk1Var) {
        super(activity, yxbVar, vk1Var);
        this.d0 = rk1Var;
    }

    @Override // dtc, android.view.View
    public final boolean canScrollHorizontally(int i) {
        return this.d0.y.Q0 && super.canScrollHorizontally(i);
    }
}
