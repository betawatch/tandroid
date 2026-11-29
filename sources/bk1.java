// default package

import android.app.Activity;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class bk1 extends y99 {
    public final /* synthetic */ fk1 d0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bk1(fk1 fk1Var, Activity activity, wqb wqbVar, jk1 jk1Var) {
        super(activity, wqbVar, jk1Var);
        this.d0 = fk1Var;
    }

    @Override // xlc, android.view.View
    public final boolean canScrollHorizontally(int i) {
        return this.d0.x.Q0 && super.canScrollHorizontally(i);
    }
}
