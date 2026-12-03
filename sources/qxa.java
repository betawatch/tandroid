// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final /* synthetic */ class qxa implements RequestDelegate {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ p0b b;
    public final /* synthetic */ long c;
    public final /* synthetic */ long d;
    public final /* synthetic */ long e;
    public final /* synthetic */ Object f;

    public /* synthetic */ qxa(p0b p0bVar, long j, long j2, pic picVar, long j3) {
        this.b = p0bVar;
        this.c = j;
        this.d = j2;
        this.f = picVar;
        this.e = j3;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        Object obj = this.f;
        switch (b) {
            case 0:
                p0b p0bVar = this.b;
                p0bVar.getClass();
                ol.d3(new wxa(p0bVar, (pd) obj, tLObject, this.c, this.d, this.e, tL_error));
                break;
            default:
                ol.d3(new wxa(this.b, tLObject, this.c, this.d, (pic) obj, tL_error, this.e));
                break;
        }
    }

    public /* synthetic */ qxa(p0b p0bVar, pd pdVar, long j, long j2, long j3) {
        this.b = p0bVar;
        this.f = pdVar;
        this.c = j;
        this.d = j2;
        this.e = j3;
    }
}
