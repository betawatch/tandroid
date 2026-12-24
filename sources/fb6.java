// default package

import android.view.KeyEvent;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class fb6 implements m8, gyc {
    public final /* synthetic */ zb6 a;

    public /* synthetic */ fb6(zb6 zb6Var) {
        this.a = zb6Var;
    }

    @Override // gyc
    public final void g(Object obj, TLRPC.Document document, Boolean bool) {
        pb6 Y = this.a.Y(obj, document, true);
        if (bool.booleanValue()) {
            Y.setScale(1.5f);
        }
    }

    @Override // m8
    public final void n(KeyEvent keyEvent) {
        zb6 zb6Var;
        o8 o8Var;
        if (keyEvent.getKeyCode() == 4 && keyEvent.getRepeatCount() == 0 && (o8Var = (zb6Var = this.a).w1) != null && o8Var.isShowing()) {
            zb6Var.w1.d(true);
        }
    }
}
