// default package

import android.app.Activity;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class am1 extends sn9 {
    public final /* synthetic */ em1 g0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public am1(em1 em1Var, Activity activity, bqd bqdVar, im1 im1Var) {
        super(activity, bqdVar, im1Var);
        this.g0 = em1Var;
    }

    @Override // qne, android.view.View
    public final boolean canScrollHorizontally(int i) {
        return this.g0.y.T0 && super.canScrollHorizontally(i);
    }
}
