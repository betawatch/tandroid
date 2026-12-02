// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.o;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes.dex */
public final /* synthetic */ class lt implements RequestDelegate {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ long b;
    public final /* synthetic */ int c;
    public final /* synthetic */ kr7 d;

    public /* synthetic */ lt(fg7 fg7Var, long j, int i) {
        this.d = fg7Var;
        this.b = j;
        this.c = i;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        kr7 kr7Var = this.d;
        switch (b) {
            case 0:
                gl.d3(new bb7((o) kr7Var, tLObject, this.c, this.b, (byte) 2));
                break;
            default:
                fg7 fg7Var = (fg7) kr7Var;
                fg7Var.i5.remove(this.b + "_" + this.c);
                if (tL_error == null && tLObject != null) {
                    fg7Var.Y3((TLRPC.Updates) tLObject, false);
                    break;
                }
                break;
        }
    }

    public /* synthetic */ lt(o oVar, int i, long j) {
        this.d = oVar;
        this.c = i;
        this.b = j;
    }
}
