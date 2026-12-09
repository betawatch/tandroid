// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.o;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final /* synthetic */ class ju implements RequestDelegate {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ long b;
    public final /* synthetic */ int c;
    public final /* synthetic */ zu7 d;

    public /* synthetic */ ju(xi7 xi7Var, long j, int i) {
        this.d = xi7Var;
        this.b = j;
        this.c = i;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        zu7 zu7Var = this.d;
        switch (b) {
            case 0:
                bm.f3(new sd7((o) zu7Var, tLObject, this.c, this.b, (byte) 2));
                break;
            default:
                xi7 xi7Var = (xi7) zu7Var;
                xi7Var.m5.remove(this.b + "_" + this.c);
                if (tL_error == null && tLObject != null) {
                    xi7Var.Z3((TLRPC.Updates) tLObject, false);
                    break;
                }
                break;
        }
    }

    public /* synthetic */ ju(o oVar, int i, long j) {
        this.d = oVar;
        this.c = i;
        this.b = j;
    }
}
