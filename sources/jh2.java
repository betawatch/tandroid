// default package

import android.app.Activity;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final class jh2 extends k15 {
    public final /* synthetic */ rh2 i1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jh2(rh2 rh2Var, Activity activity, rh2 rh2Var2) {
        super(activity, rh2Var2);
        this.i1 = rh2Var;
    }

    @Override // k15
    public final void z0() {
        rh2 rh2Var = this.i1;
        rh2Var.getMessagesController().Q(rh2Var.getParentActivity(), rh2Var.n, rh2Var, new re1(this, (byte) 27));
    }
}
