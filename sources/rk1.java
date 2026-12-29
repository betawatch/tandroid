// default package

import android.app.Activity;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class rk1 extends eh9 {
    public final /* synthetic */ vk1 g0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public rk1(vk1 vk1Var, Activity activity, ule uleVar, zk1 zk1Var) {
        super(activity, uleVar, zk1Var);
        this.g0 = vk1Var;
    }

    @Override // qjf, android.view.View
    public final boolean canScrollHorizontally(int i) {
        return this.g0.y.T0 && super.canScrollHorizontally(i);
    }
}
