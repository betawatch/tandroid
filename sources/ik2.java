// default package

import android.app.Activity;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class ik2 extends g95 {
    public final /* synthetic */ qk2 l1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ik2(qk2 qk2Var, Activity activity, qk2 qk2Var2) {
        super(activity, qk2Var2);
        this.l1 = qk2Var;
    }

    @Override // g95
    public final void A0() {
        qk2 qk2Var = this.l1;
        qk2Var.getMessagesController().Q(qk2Var.getParentActivity(), qk2Var.n, qk2Var, new af1(this, (byte) 28));
    }
}
