// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.o;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final /* synthetic */ class mv implements RequestDelegate {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ long b;
    public final /* synthetic */ int c;
    public final /* synthetic */ f38 d;

    public /* synthetic */ mv(pq7 pq7Var, long j, int i) {
        this.d = pq7Var;
        this.b = j;
        this.c = i;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        f38 f38Var = this.d;
        switch (b) {
            case 0:
                cn.g3(new ll7((o) f38Var, tLObject, this.c, this.b, (byte) 2));
                break;
            default:
                pq7 pq7Var = (pq7) f38Var;
                pq7Var.q5.remove(this.b + "_" + this.c);
                if (tL_error == null && tLObject != null) {
                    pq7Var.d4((TLRPC.Updates) tLObject, false);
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
