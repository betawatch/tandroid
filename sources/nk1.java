// default package

import android.app.Activity;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class nk1 extends hg9 {
    public final /* synthetic */ rk1 d0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public nk1(rk1 rk1Var, Activity activity, ayb aybVar, vk1 vk1Var) {
        super(activity, aybVar, vk1Var);
        this.d0 = rk1Var;
    }

    @Override // ftc, android.view.View
    public final boolean canScrollHorizontally(int i) {
        return this.d0.y.Q0 && super.canScrollHorizontally(i);
    }
}
