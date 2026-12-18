// default package

import android.view.KeyEvent;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class mb8 implements m8, uvc {
    public final /* synthetic */ ic8 a;

    public /* synthetic */ mb8(ic8 ic8Var) {
        this.a = ic8Var;
    }

    @Override // uvc
    public final void g(Object obj, TLRPC.Document document, Boolean bool) {
        ic8 ic8Var = this.a;
        ic8Var.T1 = true;
        ac8 e0 = ic8Var.e0(obj, document);
        if (bool.booleanValue()) {
            e0.setScale(1.5f);
        }
        ic8Var.U(e0);
    }

    @Override // m8
    public final void o(KeyEvent keyEvent) {
        ic8 ic8Var;
        o8 o8Var;
        if (keyEvent.getKeyCode() == 4 && keyEvent.getRepeatCount() == 0 && (o8Var = (ic8Var = this.a).l1) != null && o8Var.isShowing()) {
            ic8Var.l1.d(true);
        }
    }
}
