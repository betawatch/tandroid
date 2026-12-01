// default package

import org.telegram.tgnet.TLRPC;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class ga5 extends cc0 {
    public final /* synthetic */ jc5 V;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ga5(jc5 jc5Var, LaunchActivity launchActivity) {
        super(launchActivity);
        this.V = jc5Var;
    }

    @Override // cc0, sx8
    public final void c() {
        jc5 jc5Var = this.V;
        k5 k5Var = jc5Var.j1;
        ha5 ha5Var = jc5Var.h1;
        long dialogId = ha5Var.getDialogId();
        if (dialogId > 0) {
            TLRPC.User X1 = fg7.s1(k5Var.a).X1(Long.valueOf(dialogId));
            ha5Var.H(null, jq5.m(k5Var.a, 0, X1), jq5.m(k5Var.a, 1, X1), false);
        }
    }
}
