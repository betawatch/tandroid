// default package

import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Components.UndoView;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class ls1 implements t90 {
    public final /* synthetic */ yx1 a;

    public ls1(yx1 yx1Var) {
        this.a = yx1Var;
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
        yx1 yx1Var = this.a;
        yx1Var.getMessagesController().a5(i, yx1Var.p6);
        if (yx1Var.y8 == null && yx1Var.x8 == null) {
            return;
        }
        yx1Var.o6();
        UndoView undoView = yx1Var.R3;
        if (undoView == null) {
            return;
        }
        long j = yx1Var.p6;
        TLRPC.User user = yx1Var.f;
        TLRPC.UserFull userFull = yx1Var.y8;
        undoView.k(j, i2, user, Integer.valueOf(userFull != null ? userFull.ttl_period : yx1Var.x8.ttl_period), null, null);
    }

    @Override // t90
    public final void l() {
    }
}
