// default package

import android.view.KeyEvent;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class n28 implements l8, bkc {
    public final /* synthetic */ j38 a;

    public /* synthetic */ n28(j38 j38Var) {
        this.a = j38Var;
    }

    @Override // bkc
    public final void h(Object obj, TLRPC.Document document, Boolean bool) {
        j38 j38Var = this.a;
        j38Var.j2 = true;
        b38 m0 = j38Var.m0(obj, document);
        if (bool.booleanValue()) {
            m0.setScale(1.5f);
        }
        j38Var.c0(m0);
    }

    @Override // l8
    public final void m(KeyEvent keyEvent) {
        j38 j38Var;
        n8 n8Var;
        if (keyEvent.getKeyCode() == 4 && keyEvent.getRepeatCount() == 0 && (n8Var = (j38Var = this.a).B1) != null && n8Var.isShowing()) {
            j38Var.B1.d(true);
        }
    }
}
