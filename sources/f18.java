// default package

import android.view.KeyEvent;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final /* synthetic */ class f18 implements k8, lic {
    public final /* synthetic */ b28 a;

    public /* synthetic */ f18(b28 b28Var) {
        this.a = b28Var;
    }

    @Override // lic
    public final void g(Object obj, TLRPC.Document document, Boolean bool) {
        b28 b28Var = this.a;
        b28Var.j2 = true;
        t18 m0 = b28Var.m0(obj, document);
        if (bool.booleanValue()) {
            m0.setScale(1.5f);
        }
        b28Var.c0(m0);
    }

    @Override // k8
    public final void j(KeyEvent keyEvent) {
        b28 b28Var;
        m8 m8Var;
        if (keyEvent.getKeyCode() == 4 && keyEvent.getRepeatCount() == 0 && (m8Var = (b28Var = this.a).B1) != null && m8Var.isShowing()) {
            b28Var.B1.d(true);
        }
    }
}
