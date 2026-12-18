// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.o;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final /* synthetic */ class mu implements RequestDelegate {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ long b;
    public final /* synthetic */ int c;
    public final /* synthetic */ r18 d;

    public /* synthetic */ mu(ep7 ep7Var, long j, int i) {
        this.d = ep7Var;
        this.b = j;
        this.c = i;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        r18 r18Var = this.d;
        switch (b) {
            case 0:
                cm.f3(new zj7((o) r18Var, tLObject, this.c, this.b, (byte) 2));
                break;
            default:
                ep7 ep7Var = (ep7) r18Var;
                ep7Var.p5.remove(this.b + "_" + this.c);
                if (tL_error == null && tLObject != null) {
                    ep7Var.Z3((TLRPC.Updates) tLObject, false);
                    break;
                }
                break;
        }
    }

    public /* synthetic */ mu(o oVar, int i, long j) {
        this.d = oVar;
        this.c = i;
        this.b = j;
    }
}
