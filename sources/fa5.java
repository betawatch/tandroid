// default package

import org.telegram.tgnet.TLRPC;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final class fa5 extends cc0 {
    public final /* synthetic */ jc5 V;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fa5(jc5 jc5Var, LaunchActivity launchActivity) {
        super(launchActivity);
        this.V = jc5Var;
    }

    @Override // cc0, tx8
    public final void c() {
        jc5 jc5Var = this.V;
        k5 k5Var = jc5Var.j1;
        ga5 ga5Var = jc5Var.h1;
        long dialogId = ga5Var.getDialogId();
        if (dialogId > 0) {
            TLRPC.User X1 = fg7.s1(k5Var.a).X1(Long.valueOf(dialogId));
            ga5Var.H(null, iq5.m(k5Var.a, 0, X1), iq5.m(k5Var.a, 1, X1), false);
        }
    }
}
