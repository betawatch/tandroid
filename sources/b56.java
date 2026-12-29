// default package

import android.view.KeyEvent;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class b56 implements k8, qbf {
    public final /* synthetic */ u56 a;

    public /* synthetic */ b56(u56 u56Var) {
        this.a = u56Var;
    }

    @Override // qbf
    public final void i(Object obj, TLRPC.Document document, Boolean bool) {
        k56 Y = this.a.Y(obj, document, true);
        if (bool.booleanValue()) {
            Y.setScale(1.5f);
        }
    }

    @Override // k8
    public final void n(KeyEvent keyEvent) {
        u56 u56Var;
        m8 m8Var;
        if (keyEvent.getKeyCode() == 4 && keyEvent.getRepeatCount() == 0 && (m8Var = (u56Var = this.a).w1) != null && m8Var.isShowing()) {
            u56Var.w1.d(true);
        }
    }
}
