// default package

import android.view.KeyEvent;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class a56 implements k8, z7f {
    public final /* synthetic */ t56 a;

    public /* synthetic */ a56(t56 t56Var) {
        this.a = t56Var;
    }

    @Override // z7f
    public final void i(Object obj, TLRPC.Document document, Boolean bool) {
        j56 Y = this.a.Y(obj, document, true);
        if (bool.booleanValue()) {
            Y.setScale(1.5f);
        }
    }

    @Override // k8
    public final void n(KeyEvent keyEvent) {
        t56 t56Var;
        m8 m8Var;
        if (keyEvent.getKeyCode() == 4 && keyEvent.getRepeatCount() == 0 && (m8Var = (t56Var = this.a).w1) != null && m8Var.isShowing()) {
            t56Var.w1.d(true);
        }
    }
}
