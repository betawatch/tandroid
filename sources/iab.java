// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes3.dex */
public final /* synthetic */ class iab implements RequestDelegate {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ ndb b;
    public final /* synthetic */ long c;
    public final /* synthetic */ long d;
    public final /* synthetic */ long e;
    public final /* synthetic */ Object f;

    public /* synthetic */ iab(ndb ndbVar, long j, long j2, cxc cxcVar, long j3) {
        this.b = ndbVar;
        this.c = j;
        this.d = j2;
        this.f = cxcVar;
        this.e = j3;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        Object obj = this.f;
        switch (b) {
            case 0:
                ndb ndbVar = this.b;
                ndbVar.getClass();
                cn.g3(new tab(ndbVar, (ef) obj, tLObject, this.c, this.d, this.e, tL_error));
                break;
            default:
                cn.g3(new tab(this.b, tLObject, this.c, this.d, (cxc) obj, tL_error, this.e));
                break;
        }
    }

    public /* synthetic */ iab(ndb ndbVar, ef efVar, long j, long j2, long j3) {
        this.b = ndbVar;
        this.f = efVar;
        this.c = j;
        this.d = j2;
        this.e = j3;
    }
}
