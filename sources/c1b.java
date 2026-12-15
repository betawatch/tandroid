// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final /* synthetic */ class c1b implements RequestDelegate {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ p4b b;
    public final /* synthetic */ long c;
    public final /* synthetic */ long d;
    public final /* synthetic */ long e;
    public final /* synthetic */ Object f;

    public /* synthetic */ c1b(p4b p4bVar, long j, long j2, qmc qmcVar, long j3) {
        this.b = p4bVar;
        this.c = j;
        this.d = j2;
        this.f = qmcVar;
        this.e = j3;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        Object obj = this.f;
        switch (b) {
            case 0:
                p4b p4bVar = this.b;
                p4bVar.getClass();
                bm.f3(new p1b(p4bVar, (de) obj, tLObject, this.c, this.d, this.e, tL_error));
                break;
            default:
                bm.f3(new p1b(this.b, tLObject, this.c, this.d, (qmc) obj, tL_error, this.e));
                break;
        }
    }

    public /* synthetic */ c1b(p4b p4bVar, de deVar, long j, long j2, long j3) {
        this.b = p4bVar;
        this.f = deVar;
        this.c = j;
        this.d = j2;
        this.e = j3;
    }
}
