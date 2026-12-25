// default package

import android.view.KeyEvent;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class ac8 implements m8, ywc {
    public final /* synthetic */ xc8 a;

    public /* synthetic */ ac8(xc8 xc8Var) {
        this.a = xc8Var;
    }

    @Override // ywc
    public final void g(Object obj, TLRPC.Document document, Boolean bool) {
        xc8 xc8Var = this.a;
        xc8Var.V1 = true;
        qc8 e0 = xc8Var.e0(obj, document);
        if (bool.booleanValue()) {
            e0.setScale(1.5f);
        }
        xc8Var.U(e0);
    }

    @Override // m8
    public final void n(KeyEvent keyEvent) {
        xc8 xc8Var;
        o8 o8Var;
        if (keyEvent.getKeyCode() == 4 && keyEvent.getRepeatCount() == 0 && (o8Var = (xc8Var = this.a).n1) != null && o8Var.isShowing()) {
            xc8Var.n1.d(true);
        }
    }
}
