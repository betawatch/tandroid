// default package

import org.telegram.tgnet.TLRPC;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class jb5 extends qc0 {
    public final /* synthetic */ nd5 V;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jb5(nd5 nd5Var, LaunchActivity launchActivity) {
        super(launchActivity);
        this.V = nd5Var;
    }

    @Override // qc0, sz8
    public final void c() {
        nd5 nd5Var = this.V;
        k5 k5Var = nd5Var.j1;
        kb5 kb5Var = nd5Var.h1;
        long dialogId = kb5Var.getDialogId();
        if (dialogId > 0) {
            TLRPC.User X1 = kh7.s1(k5Var.a).X1(Long.valueOf(dialogId));
            kb5Var.H(null, lr5.m(k5Var.a, 0, X1), lr5.m(k5Var.a, 1, X1), false);
        }
    }
}
