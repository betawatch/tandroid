// default package

import android.app.Activity;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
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
