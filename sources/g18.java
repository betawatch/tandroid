// default package

import android.view.KeyEvent;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final /* synthetic */ class g18 implements k8, mic {
    public final /* synthetic */ c28 a;

    public /* synthetic */ g18(c28 c28Var) {
        this.a = c28Var;
    }

    @Override // mic
    public final void g(Object obj, TLRPC.Document document, Boolean bool) {
        c28 c28Var = this.a;
        c28Var.j2 = true;
        u18 m0 = c28Var.m0(obj, document);
        if (bool.booleanValue()) {
            m0.setScale(1.5f);
        }
        c28Var.c0(m0);
    }

    @Override // k8
    public final void j(KeyEvent keyEvent) {
        c28 c28Var;
        m8 m8Var;
        if (keyEvent.getKeyCode() == 4 && keyEvent.getRepeatCount() == 0 && (m8Var = (c28Var = this.a).B1) != null && m8Var.isShowing()) {
            c28Var.B1.d(true);
        }
    }
}
