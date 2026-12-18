// default package

import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Components.UndoView;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class ab2 implements t80 {
    public final /* synthetic */ o8[] a;
    public final /* synthetic */ db2 b;

    public ab2(db2 db2Var, o8[] o8VarArr) {
        this.b = db2Var;
        this.a = o8VarArr;
    }

    @Override // t80
    public final void dismiss() {
        o8 o8Var = this.a[0];
        if (o8Var != null) {
            o8Var.dismiss();
        }
    }

    @Override // t80
    public final void e(int i, int i2) {
        zw1 zw1Var = this.b.K;
        if (zw1Var != null) {
            zw1Var.getMessagesController().W4(i, zw1Var.a());
            TLRPC.ChatFull chatFull = zw1Var.v8;
            TLRPC.UserFull userFull = zw1Var.w8;
            if (userFull == null && chatFull == null) {
                return;
            }
            zw1Var.o6();
            UndoView undoView = zw1Var.Q3;
            if (undoView != null) {
                undoView.k(zw1Var.a(), i2, zw1Var.j(), Integer.valueOf(userFull != null ? userFull.ttl_period : chatFull.ttl_period), null, null);
            }
        }
    }

    @Override // t80
    public final void j() {
    }
}
