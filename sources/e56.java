// default package

import android.view.KeyEvent;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final /* synthetic */ class e56 implements m8, ypc {
    public final /* synthetic */ y56 a;

    public /* synthetic */ e56(y56 y56Var) {
        this.a = y56Var;
    }

    @Override // ypc
    public final void g(Object obj, TLRPC.Document document, Boolean bool) {
        o56 Y = this.a.Y(obj, document, true);
        if (bool.booleanValue()) {
            Y.setScale(1.5f);
        }
    }

    @Override // m8
    public final void m(KeyEvent keyEvent) {
        y56 y56Var;
        o8 o8Var;
        if (keyEvent.getKeyCode() == 4 && keyEvent.getRepeatCount() == 0 && (o8Var = (y56Var = this.a).t1) != null && o8Var.isShowing()) {
            y56Var.t1.d(true);
        }
    }
}
