// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final /* synthetic */ class rza implements RequestDelegate {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ c3b b;
    public final /* synthetic */ long c;
    public final /* synthetic */ long d;
    public final /* synthetic */ long e;
    public final /* synthetic */ Object f;

    public /* synthetic */ rza(c3b c3bVar, long j, long j2, d8f d8fVar, long j3) {
        this.b = c3bVar;
        this.c = j;
        this.d = j2;
        this.f = d8fVar;
        this.e = j3;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        Object obj = this.f;
        switch (b) {
            case 0:
                c3b c3bVar = this.b;
                c3bVar.getClass();
                nm.h3(new h0b(c3bVar, (ze) obj, tLObject, this.c, this.d, this.e, tL_error));
                break;
            default:
                nm.h3(new h0b(this.b, tLObject, this.c, this.d, (d8f) obj, tL_error, this.e));
                break;
        }
    }

    public /* synthetic */ rza(c3b c3bVar, ze zeVar, long j, long j2, long j3) {
        this.b = c3bVar;
        this.f = zeVar;
        this.c = j;
        this.d = j2;
        this.e = j3;
    }
}
