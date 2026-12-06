// default package

import org.telegram.tgnet.TLRPC;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class pb5 extends vc0 {
    public final /* synthetic */ td5 V;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pb5(td5 td5Var, LaunchActivity launchActivity) {
        super(launchActivity);
        this.V = td5Var;
    }

    @Override // vc0, c09
    public final void c() {
        td5 td5Var = this.V;
        k5 k5Var = td5Var.j1;
        qb5 qb5Var = td5Var.h1;
        long dialogId = qb5Var.getDialogId();
        if (dialogId > 0) {
            TLRPC.User X1 = qh7.s1(k5Var.a).X1(Long.valueOf(dialogId));
            qb5Var.H(null, sr5.m(k5Var.a, 0, X1), sr5.m(k5Var.a, 1, X1), false);
        }
    }
}
