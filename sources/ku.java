// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.o;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final /* synthetic */ class ku implements RequestDelegate {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ long b;
    public final /* synthetic */ int c;
    public final /* synthetic */ nv7 d;

    public /* synthetic */ ku(lj7 lj7Var, long j, int i) {
        this.d = lj7Var;
        this.b = j;
        this.c = i;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        nv7 nv7Var = this.d;
        switch (b) {
            case 0:
                bm.f3(new ge7((o) nv7Var, tLObject, this.c, this.b, (byte) 2));
                break;
            default:
                lj7 lj7Var = (lj7) nv7Var;
                lj7Var.m5.remove(this.b + "_" + this.c);
                if (tL_error == null && tLObject != null) {
                    lj7Var.Z3((TLRPC.Updates) tLObject, false);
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
