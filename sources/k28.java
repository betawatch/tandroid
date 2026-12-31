// default package

import android.view.KeyEvent;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final /* synthetic */ class k28 implements m8, ujf {
    public final /* synthetic */ g38 a;

    public /* synthetic */ k28(g38 g38Var) {
        this.a = g38Var;
    }

    @Override // ujf
    public final void e(Object obj, TLRPC.Document document, Boolean bool) {
        g38 g38Var = this.a;
        g38Var.V1 = true;
        z28 e0 = g38Var.e0(obj, document);
        if (bool.booleanValue()) {
            e0.setScale(1.5f);
        }
        g38Var.U(e0);
    }

    @Override // m8
    public final void n(KeyEvent keyEvent) {
        g38 g38Var;
        o8 o8Var;
        if (keyEvent.getKeyCode() == 4 && keyEvent.getRepeatCount() == 0 && (o8Var = (g38Var = this.a).n1) != null && o8Var.isShowing()) {
            g38Var.n1.d(true);
        }
    }
}
