// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class g1b implements RequestDelegate {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ t4b b;
    public final /* synthetic */ long c;
    public final /* synthetic */ long d;
    public final /* synthetic */ long e;
    public final /* synthetic */ Object f;

    public /* synthetic */ g1b(t4b t4bVar, long j, long j2, zmc zmcVar, long j3) {
        this.b = t4bVar;
        this.c = j;
        this.d = j2;
        this.f = zmcVar;
        this.e = j3;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        Object obj = this.f;
        switch (b) {
            case 0:
                t4b t4bVar = this.b;
                t4bVar.getClass();
                bm.f3(new t1b(t4bVar, (de) obj, tLObject, this.c, this.d, this.e, tL_error));
                break;
            default:
                bm.f3(new t1b(this.b, tLObject, this.c, this.d, (zmc) obj, tL_error, this.e));
                break;
        }
    }

    public /* synthetic */ g1b(t4b t4bVar, de deVar, long j, long j2, long j3) {
        this.b = t4bVar;
        this.f = deVar;
        this.c = j;
        this.d = j2;
        this.e = j3;
    }
}
