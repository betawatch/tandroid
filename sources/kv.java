// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.o;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final /* synthetic */ class kv implements RequestDelegate {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ long b;
    public final /* synthetic */ int c;
    public final /* synthetic */ a38 d;

    public /* synthetic */ kv(kq7 kq7Var, long j, int i) {
        this.d = kq7Var;
        this.b = j;
        this.c = i;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        a38 a38Var = this.d;
        switch (b) {
            case 0:
                an.h3(new zk7((o) a38Var, tLObject, this.c, this.b, (byte) 2));
                break;
            default:
                kq7 kq7Var = (kq7) a38Var;
                kq7Var.q5.remove(this.b + "_" + this.c);
                if (tL_error == null && tLObject != null) {
                    kq7Var.f4((TLRPC.Updates) tLObject, false);
                    break;
                }
                break;
        }
    }

    public /* synthetic */ kv(o oVar, int i, long j) {
        this.d = oVar;
        this.c = i;
        this.b = j;
    }
}
