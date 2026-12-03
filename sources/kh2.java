// default package

import android.app.Activity;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final class kh2 extends l15 {
    public final /* synthetic */ sh2 i1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public kh2(sh2 sh2Var, Activity activity, sh2 sh2Var2) {
        super(activity, sh2Var2);
        this.i1 = sh2Var;
    }

    @Override // l15
    public final void z0() {
        sh2 sh2Var = this.i1;
        sh2Var.getMessagesController().Q(sh2Var.getParentActivity(), sh2Var.n, sh2Var, new se1(this, (byte) 27));
    }
}
