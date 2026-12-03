// default package

import android.view.KeyEvent;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final /* synthetic */ class b26 implements k8, mic {
    public final /* synthetic */ u26 a;

    public /* synthetic */ b26(u26 u26Var) {
        this.a = u26Var;
    }

    @Override // mic
    public final void g(Object obj, TLRPC.Document document, Boolean bool) {
        k26 g0 = this.a.g0(obj, document, true);
        if (bool.booleanValue()) {
            g0.setScale(1.5f);
        }
    }

    @Override // k8
    public final void j(KeyEvent keyEvent) {
        u26 u26Var;
        m8 m8Var;
        if (keyEvent.getKeyCode() == 4 && keyEvent.getRepeatCount() == 0 && (m8Var = (u26Var = this.a).L1) != null && m8Var.isShowing()) {
            u26Var.L1.d(true);
        }
    }
}
