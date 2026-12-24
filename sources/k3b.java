// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes3.dex */
public final /* synthetic */ class k3b implements RequestDelegate {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ o6b b;
    public final /* synthetic */ long c;
    public final /* synthetic */ long d;
    public final /* synthetic */ long e;
    public final /* synthetic */ Object f;

    public /* synthetic */ k3b(o6b o6bVar, long j, long j2, cqc cqcVar, long j3) {
        this.b = o6bVar;
        this.c = j;
        this.d = j2;
        this.f = cqcVar;
        this.e = j3;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        Object obj = this.f;
        switch (b) {
            case 0:
                o6b o6bVar = this.b;
                o6bVar.getClass();
                bm.g3(new v3b(o6bVar, (de) obj, tLObject, this.c, this.d, this.e, tL_error));
                break;
            default:
                bm.g3(new v3b(this.b, tLObject, this.c, this.d, (cqc) obj, tL_error, this.e));
                break;
        }
    }

    public /* synthetic */ k3b(o6b o6bVar, de deVar, long j, long j2, long j3) {
        this.b = o6bVar;
        this.f = deVar;
        this.c = j;
        this.d = j2;
        this.e = j3;
    }
}
