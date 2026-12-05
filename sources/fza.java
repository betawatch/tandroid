// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class fza implements RequestDelegate {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ d2b b;
    public final /* synthetic */ long c;
    public final /* synthetic */ long d;
    public final /* synthetic */ long e;
    public final /* synthetic */ Object f;

    public /* synthetic */ fza(d2b d2bVar, long j, long j2, fkc fkcVar, long j3) {
        this.b = d2bVar;
        this.c = j;
        this.d = j2;
        this.f = fkcVar;
        this.e = j3;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        Object obj = this.f;
        switch (b) {
            case 0:
                d2b d2bVar = this.b;
                d2bVar.getClass();
                pl.e3(new lza(d2bVar, (qd) obj, tLObject, this.c, this.d, this.e, tL_error));
                break;
            default:
                pl.e3(new lza(this.b, tLObject, this.c, this.d, (fkc) obj, tL_error, this.e));
                break;
        }
    }

    public /* synthetic */ fza(d2b d2bVar, qd qdVar, long j, long j2, long j3) {
        this.b = d2bVar;
        this.f = qdVar;
        this.c = j;
        this.d = j2;
        this.e = j3;
    }
}
