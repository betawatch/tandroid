// default package

import android.view.KeyEvent;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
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
