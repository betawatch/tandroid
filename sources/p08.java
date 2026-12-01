// default package

import android.view.KeyEvent;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class p08 implements k8, ohc {
    public final /* synthetic */ l18 a;

    public /* synthetic */ p08(l18 l18Var) {
        this.a = l18Var;
    }

    @Override // ohc
    public final void g(Object obj, TLRPC.Document document, Boolean bool) {
        l18 l18Var = this.a;
        l18Var.f2 = true;
        d18 k0 = l18Var.k0(obj, document);
        if (bool.booleanValue()) {
            k0.setScale(1.5f);
        }
        l18Var.a0(k0);
    }

    @Override // k8
    public final void n(KeyEvent keyEvent) {
        l18 l18Var;
        m8 m8Var;
        if (keyEvent.getKeyCode() == 4 && keyEvent.getRepeatCount() == 0 && (m8Var = (l18Var = this.a).x1) != null && m8Var.isShowing()) {
            l18Var.x1.d(true);
        }
    }
}
