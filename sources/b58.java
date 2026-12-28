// default package

import android.view.KeyEvent;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes3.dex */
public final /* synthetic */ class b58 implements k8, z7f {
    public final /* synthetic */ y58 a;

    public /* synthetic */ b58(y58 y58Var) {
        this.a = y58Var;
    }

    @Override // z7f
    public final void i(Object obj, TLRPC.Document document, Boolean bool) {
        y58 y58Var = this.a;
        y58Var.V1 = true;
        r58 e0 = y58Var.e0(obj, document);
        if (bool.booleanValue()) {
            e0.setScale(1.5f);
        }
        y58Var.U(e0);
    }

    @Override // k8
    public final void n(KeyEvent keyEvent) {
        y58 y58Var;
        m8 m8Var;
        if (keyEvent.getKeyCode() == 4 && keyEvent.getRepeatCount() == 0 && (m8Var = (y58Var = this.a).n1) != null && m8Var.isShowing()) {
            y58Var.n1.d(true);
        }
    }
}
