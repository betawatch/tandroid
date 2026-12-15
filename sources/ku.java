// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.o;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final /* synthetic */ class ku implements RequestDelegate {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ long b;
    public final /* synthetic */ int c;
    public final /* synthetic */ kv7 d;

    public /* synthetic */ ku(ij7 ij7Var, long j, int i) {
        this.d = ij7Var;
        this.b = j;
        this.c = i;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        kv7 kv7Var = this.d;
        switch (b) {
            case 0:
                bm.f3(new de7((o) kv7Var, tLObject, this.c, this.b, (byte) 2));
                break;
            default:
                ij7 ij7Var = (ij7) kv7Var;
                ij7Var.m5.remove(this.b + "_" + this.c);
                if (tL_error == null && tLObject != null) {
                    ij7Var.Z3((TLRPC.Updates) tLObject, false);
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
