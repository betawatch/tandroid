// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.o;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final /* synthetic */ class ju implements RequestDelegate {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ long b;
    public final /* synthetic */ int c;
    public final /* synthetic */ nu7 d;

    public /* synthetic */ ju(li7 li7Var, long j, int i) {
        this.d = li7Var;
        this.b = j;
        this.c = i;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        nu7 nu7Var = this.d;
        switch (b) {
            case 0:
                am.f3(new gd7((o) nu7Var, tLObject, this.c, this.b, (byte) 2));
                break;
            default:
                li7 li7Var = (li7) nu7Var;
                li7Var.m5.remove(this.b + "_" + this.c);
                if (tL_error == null && tLObject != null) {
                    li7Var.Z3((TLRPC.Updates) tLObject, false);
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
