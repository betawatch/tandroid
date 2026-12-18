// default package

import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Components.UndoView;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class mr1 implements t80 {
    public final /* synthetic */ zw1 a;

    public mr1(zw1 zw1Var) {
        this.a = zw1Var;
    }

    @Override // t80
    public final void dismiss() {
        o8 o8Var = this.a.m9;
        if (o8Var != null) {
            o8Var.dismiss();
        }
    }

    @Override // t80
    public final void e(int i, int i2) {
        zw1 zw1Var = this.a;
        zw1Var.getMessagesController().W4(i, zw1Var.o6);
        if (zw1Var.w8 == null && zw1Var.v8 == null) {
            return;
        }
        zw1Var.o6();
        UndoView undoView = zw1Var.Q3;
        if (undoView == null) {
            return;
        }
        long j = zw1Var.o6;
        TLRPC.User user = zw1Var.f;
        TLRPC.UserFull userFull = zw1Var.w8;
        undoView.k(j, i2, user, Integer.valueOf(userFull != null ? userFull.ttl_period : zw1Var.v8.ttl_period), null, null);
    }

    @Override // t80
    public final void j() {
    }
}
