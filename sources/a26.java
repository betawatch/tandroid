// default package

import android.view.KeyEvent;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class a26 implements k8, mic {
    public final /* synthetic */ t26 a;

    public /* synthetic */ a26(t26 t26Var) {
        this.a = t26Var;
    }

    @Override // mic
    public final void g(Object obj, TLRPC.Document document, Boolean bool) {
        j26 g0 = this.a.g0(obj, document, true);
        if (bool.booleanValue()) {
            g0.setScale(1.5f);
        }
    }

    @Override // k8
    public final void j(KeyEvent keyEvent) {
        t26 t26Var;
        m8 m8Var;
        if (keyEvent.getKeyCode() == 4 && keyEvent.getRepeatCount() == 0 && (m8Var = (t26Var = this.a).L1) != null && m8Var.isShowing()) {
            t26Var.L1.d(true);
        }
    }
}
