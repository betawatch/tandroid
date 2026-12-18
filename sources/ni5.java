// default package

import org.telegram.tgnet.TLRPC;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class ni5 extends md0 {
    public final /* synthetic */ rk5 b0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ni5(rk5 rk5Var, LaunchActivity launchActivity) {
        super(launchActivity);
        this.b0 = rk5Var;
    }

    @Override // md0, a99
    public final void c() {
        rk5 rk5Var = this.b0;
        k5 k5Var = rk5Var.m1;
        oi5 oi5Var = rk5Var.k1;
        long dialogId = oi5Var.getDialogId();
        if (dialogId > 0) {
            TLRPC.User X1 = ep7.s1(k5Var.a).X1(Long.valueOf(dialogId));
            oi5Var.H(null, qy5.m(k5Var.a, 0, X1), qy5.m(k5Var.a, 1, X1), false);
        }
    }
}
