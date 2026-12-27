// default package

import org.telegram.tgnet.TLRPC;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class lj5 extends ke0 {
    public final /* synthetic */ pl5 b0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public lj5(pl5 pl5Var, LaunchActivity launchActivity) {
        super(launchActivity);
        this.b0 = pl5Var;
    }

    @Override // ke0, ha9
    public final void c() {
        pl5 pl5Var = this.b0;
        k5 k5Var = pl5Var.m1;
        mj5 mj5Var = pl5Var.k1;
        long dialogId = mj5Var.getDialogId();
        if (dialogId > 0) {
            TLRPC.User b2 = kq7.w1(k5Var.a).b2(Long.valueOf(dialogId));
            mj5Var.H(null, oz5.m(k5Var.a, 0, b2), oz5.m(k5Var.a, 1, b2), false);
        }
    }
}
