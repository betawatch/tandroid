// default package

import org.telegram.tgnet.TLRPC;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class uj5 extends me0 {
    public final /* synthetic */ yl5 b0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public uj5(yl5 yl5Var, LaunchActivity launchActivity) {
        super(launchActivity);
        this.b0 = yl5Var;
    }

    @Override // me0, la9
    public final void c() {
        yl5 yl5Var = this.b0;
        k5 k5Var = yl5Var.m1;
        vj5 vj5Var = yl5Var.k1;
        long dialogId = vj5Var.getDialogId();
        if (dialogId > 0) {
            TLRPC.User a2 = pq7.v1(k5Var.a).a2(Long.valueOf(dialogId));
            vj5Var.H(null, xz5.m(k5Var.a, 0, a2), xz5.m(k5Var.a, 1, a2), false);
        }
    }
}
