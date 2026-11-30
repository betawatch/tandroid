// default package

import org.telegram.tgnet.TLRPC;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class e85 extends sb0 {
    public final /* synthetic */ ha5 V;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e85(ha5 ha5Var, LaunchActivity launchActivity) {
        super(launchActivity);
        this.V = ha5Var;
    }

    @Override // sb0, gv8
    public final void c() {
        ha5 ha5Var = this.V;
        k5 k5Var = ha5Var.n1;
        f85 f85Var = ha5Var.l1;
        long dialogId = f85Var.getDialogId();
        if (dialogId > 0) {
            TLRPC.User X1 = ce7.s1(k5Var.a).X1(Long.valueOf(dialogId));
            f85Var.H(null, io5.m(k5Var.a, 0, X1), io5.m(k5Var.a, 1, X1), false);
        }
    }
}
