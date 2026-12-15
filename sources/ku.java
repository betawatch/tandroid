// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.o;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final /* synthetic */ class ku implements RequestDelegate {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ long b;
    public final /* synthetic */ int c;
    public final /* synthetic */ qv7 d;

    public /* synthetic */ ku(oj7 oj7Var, long j, int i) {
        this.d = oj7Var;
        this.b = j;
        this.c = i;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        qv7 qv7Var = this.d;
        switch (b) {
            case 0:
                bm.f3(new je7((o) qv7Var, tLObject, this.c, this.b, (byte) 2));
                break;
            default:
                oj7 oj7Var = (oj7) qv7Var;
                oj7Var.m5.remove(this.b + "_" + this.c);
                if (tL_error == null && tLObject != null) {
                    oj7Var.Z3((TLRPC.Updates) tLObject, false);
                    break;
                }
                break;
        }
    }

    public /* synthetic */ ku(o oVar, int i, long j) {
        this.d = oVar;
        this.c = i;
        this.b = j;
    }
}
