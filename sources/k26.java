// default package

import android.view.KeyEvent;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class k26 implements l8, bkc {
    public final /* synthetic */ d36 a;

    public /* synthetic */ k26(d36 d36Var) {
        this.a = d36Var;
    }

    @Override // bkc
    public final void h(Object obj, TLRPC.Document document, Boolean bool) {
        t26 g0 = this.a.g0(obj, document, true);
        if (bool.booleanValue()) {
            g0.setScale(1.5f);
        }
    }

    @Override // l8
    public final void m(KeyEvent keyEvent) {
        d36 d36Var;
        n8 n8Var;
        if (keyEvent.getKeyCode() == 4 && keyEvent.getRepeatCount() == 0 && (n8Var = (d36Var = this.a).L1) != null && n8Var.isShowing()) {
            d36Var.L1.d(true);
        }
    }
}
