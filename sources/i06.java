// default package

import android.view.KeyEvent;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class i06 implements k8, jgc {
    public final /* synthetic */ b16 a;

    public /* synthetic */ i06(b16 b16Var) {
        this.a = b16Var;
    }

    @Override // jgc
    public final void g(Object obj, TLRPC.Document document, Boolean bool) {
        r06 e0 = this.a.e0(obj, document, true);
        if (bool.booleanValue()) {
            e0.setScale(1.5f);
        }
    }

    @Override // k8
    public final void q(KeyEvent keyEvent) {
        b16 b16Var;
        m8 m8Var;
        if (keyEvent.getKeyCode() == 4 && keyEvent.getRepeatCount() == 0 && (m8Var = (b16Var = this.a).H1) != null && m8Var.isShowing()) {
            b16Var.H1.d(true);
        }
    }
}
