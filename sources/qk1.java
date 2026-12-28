// default package

import android.app.Activity;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class qk1 extends mf9 {
    public final /* synthetic */ uk1 g0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qk1(uk1 uk1Var, Activity activity, wie wieVar, yk1 yk1Var) {
        super(activity, wieVar, yk1Var);
        this.g0 = uk1Var;
    }

    @Override // tff, android.view.View
    public final boolean canScrollHorizontally(int i) {
        return this.g0.y.T0 && super.canScrollHorizontally(i);
    }
}
