// default package

import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Components.UndoView;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class q92 implements x70 {
    public final /* synthetic */ n8[] a;
    public final /* synthetic */ t92 b;

    public q92(t92 t92Var, n8[] n8VarArr) {
        this.b = t92Var;
        this.a = n8VarArr;
    }

    @Override // x70
    public final void dismiss() {
        n8 n8Var = this.a[0];
        if (n8Var != null) {
            n8Var.dismiss();
        }
    }

    @Override // x70
    public final void x(int i, int i2) {
        bw1 bw1Var = this.b.H;
        if (bw1Var != null) {
            bw1Var.getMessagesController().W4(i, bw1Var.a());
            TLRPC.ChatFull chatFull = bw1Var.s8;
            TLRPC.UserFull userFull = bw1Var.t8;
            if (userFull == null && chatFull == null) {
                return;
            }
            bw1Var.i6();
            UndoView undoView = bw1Var.N3;
            if (undoView != null) {
                undoView.k(bw1Var.a(), i2, bw1Var.h(), Integer.valueOf(userFull != null ? userFull.ttl_period : chatFull.ttl_period), null, null);
            }
        }
    }

    @Override // x70
    public final void L() {
    }
}
