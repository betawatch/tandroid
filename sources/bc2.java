// default package

import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Components.UndoView;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class bc2 implements t90 {
    public final /* synthetic */ o8[] a;
    public final /* synthetic */ ec2 b;

    public bc2(ec2 ec2Var, o8[] o8VarArr) {
        this.b = ec2Var;
        this.a = o8VarArr;
    }

    @Override // t90
    public final void dismiss() {
        o8 o8Var = this.a[0];
        if (o8Var != null) {
            o8Var.dismiss();
        }
    }

    @Override // t90
    public final void f(int i, int i2) {
        yx1 yx1Var = this.b.K;
        if (yx1Var != null) {
            yx1Var.getMessagesController().a5(i, yx1Var.a());
            TLRPC.ChatFull chatFull = yx1Var.x8;
            TLRPC.UserFull userFull = yx1Var.y8;
            if (userFull == null && chatFull == null) {
                return;
            }
            yx1Var.o6();
            UndoView undoView = yx1Var.R3;
            if (undoView != null) {
                undoView.k(yx1Var.a(), i2, yx1Var.j(), Integer.valueOf(userFull != null ? userFull.ttl_period : chatFull.ttl_period), null, null);
            }
        }
    }

    @Override // t90
    public final void l() {
    }
}
