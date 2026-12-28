// default package

import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class q77 implements Runnable {
    public final /* synthetic */ String a;
    public final /* synthetic */ String b;
    public final /* synthetic */ gj7 c;
    public final /* synthetic */ xl7 d;
    public final /* synthetic */ x77 e;

    public q77(x77 x77Var, String str, String str2, gj7 gj7Var, xl7 xl7Var) {
        this.e = x77Var;
        this.a = str;
        this.b = str2;
        this.c = gj7Var;
        this.d = xl7Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        x77 x77Var = this.e;
        if (x77Var.C0 == this) {
            x77Var.C0 = null;
            qzc qzcVar = x77Var.A0;
            if (qzcVar != null || x77Var.z0) {
                if (x77Var.z0) {
                    return;
                }
                x77Var.T(true, qzcVar, this.a, "");
                return;
            }
            String str = this.b;
            x77Var.u0 = str;
            gj7 gj7Var = this.c;
            TLObject g2 = gj7Var.g2(str);
            if (g2 instanceof qzc) {
                x77Var.R((qzc) g2);
                return;
            }
            qtd qtdVar = new qtd();
            qtdVar.username = x77Var.u0;
            x77Var.x0 = ConnectionsManager.getInstance(x77Var.f).sendRequest(qtdVar, new rv0((Object) this, str, (Object) gj7Var, (Object) this.d, (byte) 9));
        }
    }
}
