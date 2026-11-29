// default package

import android.view.KeyEvent;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class a06 implements k8, nfc {
    public final /* synthetic */ t06 a;

    public /* synthetic */ a06(t06 t06Var) {
        this.a = t06Var;
    }

    @Override // nfc
    public final void h(Object obj, TLRPC.Document document, Boolean bool) {
        j06 e0 = this.a.e0(obj, document, true);
        if (bool.booleanValue()) {
            e0.setScale(1.5f);
        }
    }

    @Override // k8
    public final void q(KeyEvent keyEvent) {
        t06 t06Var;
        m8 m8Var;
        if (keyEvent.getKeyCode() == 4 && keyEvent.getRepeatCount() == 0 && (m8Var = (t06Var = this.a).H1) != null && m8Var.isShowing()) {
            t06Var.H1.d(true);
        }
    }
}
