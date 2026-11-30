// default package

import android.view.KeyEvent;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class fz5 implements k8, cfc {
    public final /* synthetic */ yz5 a;

    public /* synthetic */ fz5(yz5 yz5Var) {
        this.a = yz5Var;
    }

    @Override // cfc
    public final void g(Object obj, TLRPC.Document document, Boolean bool) {
        oz5 e0 = this.a.e0(obj, document, true);
        if (bool.booleanValue()) {
            e0.setScale(1.5f);
        }
    }

    @Override // k8
    public final void o(KeyEvent keyEvent) {
        yz5 yz5Var;
        m8 m8Var;
        if (keyEvent.getKeyCode() == 4 && keyEvent.getRepeatCount() == 0 && (m8Var = (yz5Var = this.a).B1) != null && m8Var.isShowing()) {
            yz5Var.B1.d(true);
        }
    }
}
