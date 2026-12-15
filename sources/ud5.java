// default package

import org.telegram.tgnet.TLRPC;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class ud5 extends bd0 {
    public final /* synthetic */ xf5 V;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ud5(xf5 xf5Var, LaunchActivity launchActivity) {
        super(launchActivity);
        this.V = xf5Var;
    }

    @Override // bd0, j29
    public final void c() {
        xf5 xf5Var = this.V;
        k5 k5Var = xf5Var.j1;
        vd5 vd5Var = xf5Var.h1;
        long dialogId = vd5Var.getDialogId();
        if (dialogId > 0) {
            TLRPC.User X1 = oj7.s1(k5Var.a).X1(Long.valueOf(dialogId));
            vd5Var.H(null, vt5.m(k5Var.a, 0, X1), vt5.m(k5Var.a, 1, X1), false);
        }
    }
}
