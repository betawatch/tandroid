// default package

import android.app.Activity;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class fm1 extends xn9 {
    public final /* synthetic */ jm1 g0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fm1(jm1 jm1Var, Activity activity, z6c z6cVar, nm1 nm1Var) {
        super(activity, z6cVar, nm1Var);
        this.g0 = jm1Var;
    }

    @Override // o4d, android.view.View
    public final boolean canScrollHorizontally(int i) {
        return this.g0.y.T0 && super.canScrollHorizontally(i);
    }
}
