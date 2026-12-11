// default package

import org.telegram.tgnet.TLRPC;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class uc5 extends ad0 {
    public final /* synthetic */ xe5 V;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public uc5(xe5 xe5Var, LaunchActivity launchActivity) {
        super(launchActivity);
        this.V = xe5Var;
    }

    @Override // ad0, a19
    public final void c() {
        xe5 xe5Var = this.V;
        k5 k5Var = xe5Var.j1;
        vc5 vc5Var = xe5Var.h1;
        long dialogId = vc5Var.getDialogId();
        if (dialogId > 0) {
            TLRPC.User X1 = li7.s1(k5Var.a).X1(Long.valueOf(dialogId));
            vc5Var.H(null, vs5.m(k5Var.a, 0, X1), vs5.m(k5Var.a, 1, X1), false);
        }
    }
}
