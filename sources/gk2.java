// default package

import android.app.Activity;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class gk2 extends e95 {
    public final /* synthetic */ ok2 l1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gk2(ok2 ok2Var, Activity activity, ok2 ok2Var2) {
        super(activity, ok2Var2);
        this.l1 = ok2Var;
    }

    @Override // e95
    public final void A0() {
        ok2 ok2Var = this.l1;
        ok2Var.getMessagesController().Q(ok2Var.getParentActivity(), ok2Var.n, ok2Var, new ye1(this, (byte) 28));
    }
}
