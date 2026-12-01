// default package

import android.view.KeyEvent;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class g16 implements k8, ohc {
    public final /* synthetic */ z16 a;

    public /* synthetic */ g16(z16 z16Var) {
        this.a = z16Var;
    }

    @Override // ohc
    public final void g(Object obj, TLRPC.Document document, Boolean bool) {
        p16 e0 = this.a.e0(obj, document, true);
        if (bool.booleanValue()) {
            e0.setScale(1.5f);
        }
    }

    @Override // k8
    public final void n(KeyEvent keyEvent) {
        z16 z16Var;
        m8 m8Var;
        if (keyEvent.getKeyCode() == 4 && keyEvent.getRepeatCount() == 0 && (m8Var = (z16Var = this.a).H1) != null && m8Var.isShowing()) {
            z16Var.H1.d(true);
        }
    }
}
