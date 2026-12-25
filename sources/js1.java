// default package

import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Components.UndoView;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class js1 implements t90 {
    public final /* synthetic */ wx1 a;

    public js1(wx1 wx1Var) {
        this.a = wx1Var;
    }

    @Override // t90
    public final void dismiss() {
        o8 o8Var = this.a.o9;
        if (o8Var != null) {
            o8Var.dismiss();
        }
    }

    @Override // t90
    public final void f(int i, int i2) {
        wx1 wx1Var = this.a;
        wx1Var.getMessagesController().b5(i, wx1Var.p6);
        if (wx1Var.y8 == null && wx1Var.x8 == null) {
            return;
        }
        wx1Var.o6();
        UndoView undoView = wx1Var.R3;
        if (undoView == null) {
            return;
        }
        long j = wx1Var.p6;
        TLRPC.User user = wx1Var.f;
        TLRPC.UserFull userFull = wx1Var.y8;
        undoView.k(j, i2, user, Integer.valueOf(userFull != null ? userFull.ttl_period : wx1Var.x8.ttl_period), null, null);
    }

    @Override // t90
    public final void l() {
    }
}
