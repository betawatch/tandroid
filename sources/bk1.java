// default package

import android.app.Activity;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class bk1 extends pc9 {
    public final /* synthetic */ fk1 d0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bk1(fk1 fk1Var, Activity activity, rtb rtbVar, jk1 jk1Var) {
        super(activity, rtbVar, jk1Var);
        this.d0 = fk1Var;
    }

    @Override // voc, android.view.View
    public final boolean canScrollHorizontally(int i) {
        return this.d0.x.Q0 && super.canScrollHorizontally(i);
    }
}
