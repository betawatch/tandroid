// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class tva implements RequestDelegate {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ sya b;
    public final /* synthetic */ long c;
    public final /* synthetic */ long d;
    public final /* synthetic */ long e;
    public final /* synthetic */ Object f;

    public /* synthetic */ tva(sya syaVar, long j, long j2, ngc ngcVar, long j3) {
        this.b = syaVar;
        this.c = j;
        this.d = j2;
        this.f = ngcVar;
        this.e = j3;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        Object obj = this.f;
        switch (b) {
            case 0:
                sya syaVar = this.b;
                syaVar.getClass();
                hl.d3(new zva(syaVar, (id) obj, tLObject, this.c, this.d, this.e, tL_error));
                break;
            default:
                hl.d3(new zva(this.b, tLObject, this.c, this.d, (ngc) obj, tL_error, this.e));
                break;
        }
    }

    public /* synthetic */ tva(sya syaVar, id idVar, long j, long j2, long j3) {
        this.b = syaVar;
        this.f = idVar;
        this.c = j;
        this.d = j2;
        this.e = j3;
    }
}
