// default package

import android.app.Activity;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final class ck1 extends qc9 {
    public final /* synthetic */ gk1 d0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ck1(gk1 gk1Var, Activity activity, stb stbVar, kk1 kk1Var) {
        super(activity, stbVar, kk1Var);
        this.d0 = gk1Var;
    }

    @Override // woc, android.view.View
    public final boolean canScrollHorizontally(int i) {
        return this.d0.x.Q0 && super.canScrollHorizontally(i);
    }
}
