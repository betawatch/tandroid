// default package

import android.app.Activity;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class jh2 extends j15 {
    public final /* synthetic */ rh2 i1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jh2(rh2 rh2Var, Activity activity, rh2 rh2Var2) {
        super(activity, rh2Var2);
        this.i1 = rh2Var;
    }

    @Override // j15
    public final void z0() {
        rh2 rh2Var = this.i1;
        rh2Var.getMessagesController().Q(rh2Var.getParentActivity(), rh2Var.n, rh2Var, new re1(this, (byte) 27));
    }
}
