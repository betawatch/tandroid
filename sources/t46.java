// default package

import android.view.KeyEvent;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final /* synthetic */ class t46 implements m8, ymc {
    public final /* synthetic */ m56 a;

    public /* synthetic */ t46(m56 m56Var) {
        this.a = m56Var;
    }

    @Override // ymc
    public final void h(Object obj, TLRPC.Document document, Boolean bool) {
        c56 Y = this.a.Y(obj, document, true);
        if (bool.booleanValue()) {
            Y.setScale(1.5f);
        }
    }

    @Override // m8
    public final void n(KeyEvent keyEvent) {
        m56 m56Var;
        o8 o8Var;
        if (keyEvent.getKeyCode() == 4 && keyEvent.getRepeatCount() == 0 && (o8Var = (m56Var = this.a).s1) != null && o8Var.isShowing()) {
            m56Var.s1.d(true);
        }
    }
}
