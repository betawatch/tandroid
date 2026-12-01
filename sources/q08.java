// default package

import android.view.KeyEvent;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final /* synthetic */ class q08 implements k8, rhc {
    public final /* synthetic */ m18 a;

    public /* synthetic */ q08(m18 m18Var) {
        this.a = m18Var;
    }

    @Override // rhc
    public final void g(Object obj, TLRPC.Document document, Boolean bool) {
        m18 m18Var = this.a;
        m18Var.f2 = true;
        e18 k0 = m18Var.k0(obj, document);
        if (bool.booleanValue()) {
            k0.setScale(1.5f);
        }
        m18Var.a0(k0);
    }

    @Override // k8
    public final void m(KeyEvent keyEvent) {
        m18 m18Var;
        m8 m8Var;
        if (keyEvent.getKeyCode() == 4 && keyEvent.getRepeatCount() == 0 && (m8Var = (m18Var = this.a).x1) != null && m8Var.isShowing()) {
            m18Var.x1.d(true);
        }
    }
}
