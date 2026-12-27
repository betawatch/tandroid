// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.o;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final /* synthetic */ class kv implements RequestDelegate {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ long b;
    public final /* synthetic */ int c;
    public final /* synthetic */ m28 d;

    public /* synthetic */ kv(wp7 wp7Var, long j, int i) {
        this.d = wp7Var;
        this.b = j;
        this.c = i;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        m28 m28Var = this.d;
        switch (b) {
            case 0:
                an.h3(new kk7((o) m28Var, tLObject, this.c, this.b, (byte) 2));
                break;
            default:
                wp7 wp7Var = (wp7) m28Var;
                wp7Var.q5.remove(this.b + "_" + this.c);
                if (tL_error == null && tLObject != null) {
                    wp7Var.f4((TLRPC.Updates) tLObject, false);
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
