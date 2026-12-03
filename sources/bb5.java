// default package

import org.telegram.tgnet.TLRPC;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final class bb5 extends qc0 {
    public final /* synthetic */ fd5 V;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bb5(fd5 fd5Var, LaunchActivity launchActivity) {
        super(launchActivity);
        this.V = fd5Var;
    }

    @Override // qc0, ly8
    public final void c() {
        fd5 fd5Var = this.V;
        k5 k5Var = fd5Var.j1;
        cb5 cb5Var = fd5Var.h1;
        long dialogId = cb5Var.getDialogId();
        if (dialogId > 0) {
            TLRPC.User X1 = ah7.s1(k5Var.a).X1(Long.valueOf(dialogId));
            cb5Var.H(null, er5.m(k5Var.a, 0, X1), er5.m(k5Var.a, 1, X1), false);
        }
    }
}
