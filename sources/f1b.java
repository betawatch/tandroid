// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class f1b implements RequestDelegate {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ s4b b;
    public final /* synthetic */ long c;
    public final /* synthetic */ long d;
    public final /* synthetic */ long e;
    public final /* synthetic */ Object f;

    public /* synthetic */ f1b(s4b s4bVar, long j, long j2, xmc xmcVar, long j3) {
        this.b = s4bVar;
        this.c = j;
        this.d = j2;
        this.f = xmcVar;
        this.e = j3;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        Object obj = this.f;
        switch (b) {
            case 0:
                s4b s4bVar = this.b;
                s4bVar.getClass();
                bm.f3(new s1b(s4bVar, (de) obj, tLObject, this.c, this.d, this.e, tL_error));
                break;
            default:
                bm.f3(new s1b(this.b, tLObject, this.c, this.d, (xmc) obj, tL_error, this.e));
                break;
        }
    }

    public /* synthetic */ f1b(s4b s4bVar, de deVar, long j, long j2, long j3) {
        this.b = s4bVar;
        this.f = deVar;
        this.c = j;
        this.d = j2;
        this.e = j3;
    }
}
