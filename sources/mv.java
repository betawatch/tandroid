// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.o;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final /* synthetic */ class mv implements RequestDelegate {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ long b;
    public final /* synthetic */ int c;
    public final /* synthetic */ r28 d;

    public /* synthetic */ mv(cq7 cq7Var, long j, int i) {
        this.d = cq7Var;
        this.b = j;
        this.c = i;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        r28 r28Var = this.d;
        switch (b) {
            case 0:
                cn.g3(new vk7((o) r28Var, tLObject, this.c, this.b, (byte) 2));
                break;
            default:
                cq7 cq7Var = (cq7) r28Var;
                cq7Var.q5.remove(this.b + "_" + this.c);
                if (tL_error == null && tLObject != null) {
                    cq7Var.e4((TLRPC.Updates) tLObject, false);
                    break;
                }
                break;
        }
    }

    public /* synthetic */ mv(o oVar, int i, long j) {
        this.d = oVar;
        this.c = i;
        this.b = j;
    }
}
