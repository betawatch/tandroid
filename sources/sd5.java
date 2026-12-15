// default package

import org.telegram.tgnet.TLRPC;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class sd5 extends bd0 {
    public final /* synthetic */ vf5 V;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public sd5(vf5 vf5Var, LaunchActivity launchActivity) {
        super(launchActivity);
        this.V = vf5Var;
    }

    @Override // bd0, h29
    public final void c() {
        vf5 vf5Var = this.V;
        k5 k5Var = vf5Var.j1;
        td5 td5Var = vf5Var.h1;
        long dialogId = td5Var.getDialogId();
        if (dialogId > 0) {
            TLRPC.User X1 = mj7.s1(k5Var.a).X1(Long.valueOf(dialogId));
            td5Var.H(null, tt5.m(k5Var.a, 0, X1), tt5.m(k5Var.a, 1, X1), false);
        }
    }
}
