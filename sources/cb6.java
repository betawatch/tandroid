// default package

import android.view.KeyEvent;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class cb6 implements m8, ywc {
    public final /* synthetic */ wb6 a;

    public /* synthetic */ cb6(wb6 wb6Var) {
        this.a = wb6Var;
    }

    @Override // ywc
    public final void g(Object obj, TLRPC.Document document, Boolean bool) {
        mb6 Y = this.a.Y(obj, document, true);
        if (bool.booleanValue()) {
            Y.setScale(1.5f);
        }
    }

    @Override // m8
    public final void n(KeyEvent keyEvent) {
        wb6 wb6Var;
        o8 o8Var;
        if (keyEvent.getKeyCode() == 4 && keyEvent.getRepeatCount() == 0 && (o8Var = (wb6Var = this.a).w1) != null && o8Var.isShowing()) {
            wb6Var.w1.d(true);
        }
    }
}
