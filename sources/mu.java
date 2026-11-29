// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.o;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final /* synthetic */ class mu implements RequestDelegate {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ long b;
    public final /* synthetic */ int c;
    public final /* synthetic */ kp7 d;

    public /* synthetic */ mu(ye7 ye7Var, long j, int i) {
        this.d = ye7Var;
        this.b = j;
        this.c = i;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        kp7 kp7Var = this.d;
        switch (b) {
            case 0:
                hm.c3(new u97((o) kp7Var, tLObject, this.c, this.b, (byte) 2));
                break;
            default:
                ye7 ye7Var = (ye7) kp7Var;
                ye7Var.j5.remove(this.b + "_" + this.c);
                if (tL_error == null && tLObject != null) {
                    ye7Var.Z3((TLRPC.Updates) tLObject, false);
                    break;
                }
                break;
        }
    }

    public /* synthetic */ mu(o oVar, int i, long j) {
        this.d = oVar;
        this.c = i;
        this.b = j;
    }
}
