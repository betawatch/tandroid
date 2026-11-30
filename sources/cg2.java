// default package

import android.app.Activity;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class cg2 extends yy4 {
    public final /* synthetic */ kg2 m1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cg2(kg2 kg2Var, Activity activity, kg2 kg2Var2) {
        super(activity, kg2Var2);
        this.m1 = kg2Var;
    }

    @Override // yy4
    public final void F0() {
        kg2 kg2Var = this.m1;
        kg2Var.getMessagesController().Q(kg2Var.getParentActivity(), kg2Var.n, kg2Var, new td1(this, (byte) 27));
    }
}
