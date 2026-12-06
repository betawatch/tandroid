// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class oza implements RequestDelegate {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ m2b b;
    public final /* synthetic */ long c;
    public final /* synthetic */ long d;
    public final /* synthetic */ long e;
    public final /* synthetic */ Object f;

    public /* synthetic */ oza(m2b m2bVar, long j, long j2, mkc mkcVar, long j3) {
        this.b = m2bVar;
        this.c = j;
        this.d = j2;
        this.f = mkcVar;
        this.e = j3;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        Object obj = this.f;
        switch (b) {
            case 0:
                m2b m2bVar = this.b;
                m2bVar.getClass();
                ul.e3(new uza(m2bVar, (wd) obj, tLObject, this.c, this.d, this.e, tL_error));
                break;
            default:
                ul.e3(new uza(this.b, tLObject, this.c, this.d, (mkc) obj, tL_error, this.e));
                break;
        }
    }

    public /* synthetic */ oza(m2b m2bVar, wd wdVar, long j, long j2, long j3) {
        this.b = m2bVar;
        this.f = wdVar;
        this.c = j;
        this.d = j2;
        this.e = j3;
    }
}
