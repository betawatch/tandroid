// default package

import org.telegram.tgnet.TLRPC;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class i95 extends sb0 {
    public final /* synthetic */ lb5 V;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i95(lb5 lb5Var, LaunchActivity launchActivity) {
        super(launchActivity);
        this.V = lb5Var;
    }

    @Override // sb0, pw8
    public final void c() {
        lb5 lb5Var = this.V;
        k5 k5Var = lb5Var.n1;
        j95 j95Var = lb5Var.l1;
        long dialogId = j95Var.getDialogId();
        if (dialogId > 0) {
            TLRPC.User X1 = ef7.s1(k5Var.a).X1(Long.valueOf(dialogId));
            j95Var.H(null, mp5.m(k5Var.a, 0, X1), mp5.m(k5Var.a, 1, X1), false);
        }
    }
}
