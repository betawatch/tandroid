// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final /* synthetic */ class i1b implements RequestDelegate {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ v4b b;
    public final /* synthetic */ long c;
    public final /* synthetic */ long d;
    public final /* synthetic */ long e;
    public final /* synthetic */ Object f;

    public /* synthetic */ i1b(v4b v4bVar, long j, long j2, cnc cncVar, long j3) {
        this.b = v4bVar;
        this.c = j;
        this.d = j2;
        this.f = cncVar;
        this.e = j3;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        Object obj = this.f;
        switch (b) {
            case 0:
                v4b v4bVar = this.b;
                v4bVar.getClass();
                bm.f3(new v1b(v4bVar, (de) obj, tLObject, this.c, this.d, this.e, tL_error));
                break;
            default:
                bm.f3(new v1b(this.b, tLObject, this.c, this.d, (cnc) obj, tL_error, this.e));
                break;
        }
    }

    public /* synthetic */ i1b(v4b v4bVar, de deVar, long j, long j2, long j3) {
        this.b = v4bVar;
        this.f = deVar;
        this.c = j;
        this.d = j2;
        this.e = j3;
    }
}
