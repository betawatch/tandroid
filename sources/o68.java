// default package

import android.view.KeyEvent;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes3.dex */
public final /* synthetic */ class o68 implements m8, ypc {
    public final /* synthetic */ l78 a;

    public /* synthetic */ o68(l78 l78Var) {
        this.a = l78Var;
    }

    @Override // ypc
    public final void g(Object obj, TLRPC.Document document, Boolean bool) {
        l78 l78Var = this.a;
        l78Var.S1 = true;
        d78 e0 = l78Var.e0(obj, document);
        if (bool.booleanValue()) {
            e0.setScale(1.5f);
        }
        l78Var.U(e0);
    }

    @Override // m8
    public final void m(KeyEvent keyEvent) {
        l78 l78Var;
        o8 o8Var;
        if (keyEvent.getKeyCode() == 4 && keyEvent.getRepeatCount() == 0 && (o8Var = (l78Var = this.a).k1) != null && o8Var.isShowing()) {
            l78Var.k1.d(true);
        }
    }
}
