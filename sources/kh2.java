// default package

import android.app.Activity;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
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
