// default package

import org.telegram.tgnet.TLRPC;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class pd5 extends bd0 {
    public final /* synthetic */ sf5 V;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pd5(sf5 sf5Var, LaunchActivity launchActivity) {
        super(launchActivity);
        this.V = sf5Var;
    }

    @Override // bd0, d29
    public final void c() {
        sf5 sf5Var = this.V;
        k5 k5Var = sf5Var.j1;
        qd5 qd5Var = sf5Var.h1;
        long dialogId = qd5Var.getDialogId();
        if (dialogId > 0) {
            TLRPC.User X1 = ij7.s1(k5Var.a).X1(Long.valueOf(dialogId));
            qd5Var.H(null, qt5.m(k5Var.a, 0, X1), qt5.m(k5Var.a, 1, X1), false);
        }
    }
}
