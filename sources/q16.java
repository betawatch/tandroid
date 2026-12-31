// default package

import android.view.KeyEvent;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class q16 implements m8, ujf {
    public final /* synthetic */ j26 a;

    public /* synthetic */ q16(j26 j26Var) {
        this.a = j26Var;
    }

    @Override // ujf
    public final void e(Object obj, TLRPC.Document document, Boolean bool) {
        z16 Y = this.a.Y(obj, document, true);
        if (bool.booleanValue()) {
            Y.setScale(1.5f);
        }
    }

    @Override // m8
    public final void n(KeyEvent keyEvent) {
        j26 j26Var;
        o8 o8Var;
        if (keyEvent.getKeyCode() == 4 && keyEvent.getRepeatCount() == 0 && (o8Var = (j26Var = this.a).w1) != null && o8Var.isShowing()) {
            j26Var.w1.d(true);
        }
    }
}
