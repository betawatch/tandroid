// default package

import android.view.KeyEvent;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes3.dex */
public final /* synthetic */ class ey7 implements k8, cfc {
    public final /* synthetic */ az7 a;

    public /* synthetic */ ey7(az7 az7Var) {
        this.a = az7Var;
    }

    @Override // cfc
    public final void g(Object obj, TLRPC.Document document, Boolean bool) {
        az7 az7Var = this.a;
        az7Var.Z1 = true;
        sy7 k0 = az7Var.k0(obj, document);
        if (bool.booleanValue()) {
            k0.setScale(1.5f);
        }
        az7Var.a0(k0);
    }

    @Override // k8
    public final void o(KeyEvent keyEvent) {
        az7 az7Var;
        m8 m8Var;
        if (keyEvent.getKeyCode() == 4 && keyEvent.getRepeatCount() == 0 && (m8Var = (az7Var = this.a).r1) != null && m8Var.isShowing()) {
            az7Var.r1.d(true);
        }
    }
}
