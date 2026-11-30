// default package

import android.app.Activity;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class cj1 extends p99 {
    public final /* synthetic */ gj1 d0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cj1(gj1 gj1Var, Activity activity, kqb kqbVar, kj1 kj1Var) {
        super(activity, kqbVar, kj1Var);
        this.d0 = gj1Var;
    }

    @Override // mlc, android.view.View
    public final boolean canScrollHorizontally(int i) {
        return this.d0.x.Q0 && super.canScrollHorizontally(i);
    }
}
