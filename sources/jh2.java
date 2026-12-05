// default package

import android.app.Activity;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class jh2 extends t15 {
    public final /* synthetic */ rh2 i1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jh2(rh2 rh2Var, Activity activity, rh2 rh2Var2) {
        super(activity, rh2Var2);
        this.i1 = rh2Var;
    }

    @Override // t15
    public final void z0() {
        rh2 rh2Var = this.i1;
        rh2Var.getMessagesController().Q(rh2Var.getParentActivity(), rh2Var.n, rh2Var, new se1(this, (byte) 27));
    }
}
