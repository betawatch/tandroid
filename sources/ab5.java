// default package

import org.telegram.tgnet.TLRPC;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final class ab5 extends pc0 {
    public final /* synthetic */ ed5 V;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ab5(ed5 ed5Var, LaunchActivity launchActivity) {
        super(launchActivity);
        this.V = ed5Var;
    }

    @Override // pc0, ky8
    public final void c() {
        ed5 ed5Var = this.V;
        k5 k5Var = ed5Var.j1;
        bb5 bb5Var = ed5Var.h1;
        long dialogId = bb5Var.getDialogId();
        if (dialogId > 0) {
            TLRPC.User X1 = zg7.s1(k5Var.a).X1(Long.valueOf(dialogId));
            bb5Var.H(null, dr5.m(k5Var.a, 0, X1), dr5.m(k5Var.a, 1, X1), false);
        }
    }
}
