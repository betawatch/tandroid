// default package

import android.app.Activity;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class bm1 extends ro9 {
    public final /* synthetic */ fm1 g0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bm1(fm1 fm1Var, Activity activity, krd krdVar, jm1 jm1Var) {
        super(activity, krdVar, jm1Var);
        this.g0 = fm1Var;
    }

    @Override // fpe, android.view.View
    public final boolean canScrollHorizontally(int i) {
        return this.g0.y.T0 && super.canScrollHorizontally(i);
    }
}
