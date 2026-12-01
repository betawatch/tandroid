// default package

import android.view.KeyEvent;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final /* synthetic */ class f16 implements k8, rhc {
    public final /* synthetic */ y16 a;

    public /* synthetic */ f16(y16 y16Var) {
        this.a = y16Var;
    }

    @Override // rhc
    public final void g(Object obj, TLRPC.Document document, Boolean bool) {
        o16 e0 = this.a.e0(obj, document, true);
        if (bool.booleanValue()) {
            e0.setScale(1.5f);
        }
    }

    @Override // k8
    public final void m(KeyEvent keyEvent) {
        y16 y16Var;
        m8 m8Var;
        if (keyEvent.getKeyCode() == 4 && keyEvent.getRepeatCount() == 0 && (m8Var = (y16Var = this.a).H1) != null && m8Var.isShowing()) {
            y16Var.H1.d(true);
        }
    }
}
