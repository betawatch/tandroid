// default package

import android.view.KeyEvent;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class u36 implements m8, clc {
    public final /* synthetic */ o46 a;

    public /* synthetic */ u36(o46 o46Var) {
        this.a = o46Var;
    }

    @Override // m8
    public final void h(KeyEvent keyEvent) {
        o46 o46Var;
        o8 o8Var;
        if (keyEvent.getKeyCode() == 4 && keyEvent.getRepeatCount() == 0 && (o8Var = (o46Var = this.a).r1) != null && o8Var.isShowing()) {
            o46Var.r1.d(true);
        }
    }

    @Override // clc
    public final void j(Object obj, TLRPC.Document document, Boolean bool) {
        d46 Y = this.a.Y(obj, document, true);
        if (bool.booleanValue()) {
            Y.setScale(1.5f);
        }
    }
}
