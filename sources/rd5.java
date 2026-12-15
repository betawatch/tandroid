// default package

import org.telegram.tgnet.TLRPC;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class rd5 extends bd0 {
    public final /* synthetic */ uf5 V;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public rd5(uf5 uf5Var, LaunchActivity launchActivity) {
        super(launchActivity);
        this.V = uf5Var;
    }

    @Override // bd0, g29
    public final void c() {
        uf5 uf5Var = this.V;
        k5 k5Var = uf5Var.j1;
        sd5 sd5Var = uf5Var.h1;
        long dialogId = sd5Var.getDialogId();
        if (dialogId > 0) {
            TLRPC.User X1 = lj7.s1(k5Var.a).X1(Long.valueOf(dialogId));
            sd5Var.H(null, st5.m(k5Var.a, 0, X1), st5.m(k5Var.a, 1, X1), false);
        }
    }
}
