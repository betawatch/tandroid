// default package

import android.view.KeyEvent;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class bd8 implements m8, gyc {
    public final /* synthetic */ xd8 a;

    public /* synthetic */ bd8(xd8 xd8Var) {
        this.a = xd8Var;
    }

    @Override // gyc
    public final void g(Object obj, TLRPC.Document document, Boolean bool) {
        xd8 xd8Var = this.a;
        xd8Var.V1 = true;
        qd8 e0 = xd8Var.e0(obj, document);
        if (bool.booleanValue()) {
            e0.setScale(1.5f);
        }
        xd8Var.U(e0);
    }

    @Override // m8
    public final void n(KeyEvent keyEvent) {
        xd8 xd8Var;
        o8 o8Var;
        if (keyEvent.getKeyCode() == 4 && keyEvent.getRepeatCount() == 0 && (o8Var = (xd8Var = this.a).n1) != null && o8Var.isShowing()) {
            xd8Var.n1.d(true);
        }
    }
}
