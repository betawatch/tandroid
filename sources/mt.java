// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.o;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final /* synthetic */ class mt implements RequestDelegate {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ long b;
    public final /* synthetic */ int c;
    public final /* synthetic */ ap7 d;

    public /* synthetic */ mt(ce7 ce7Var, long j, int i) {
        this.d = ce7Var;
        this.b = j;
        this.c = i;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        ap7 ap7Var = this.d;
        switch (b) {
            case 0:
                gl.d3(new y87((o) ap7Var, tLObject, this.c, this.b, (byte) 2));
                break;
            default:
                ce7 ce7Var = (ce7) ap7Var;
                ce7Var.i5.remove(this.b + "_" + this.c);
                if (tL_error == null && tLObject != null) {
                    ce7Var.Y3((TLRPC.Updates) tLObject, false);
                    break;
                }
                break;
        }
    }

    public /* synthetic */ mt(o oVar, int i, long j) {
        this.d = oVar;
        this.c = i;
        this.b = j;
    }
}
