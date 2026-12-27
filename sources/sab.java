// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes3.dex */
public final /* synthetic */ class sab implements RequestDelegate {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ geb b;
    public final /* synthetic */ long c;
    public final /* synthetic */ long d;
    public final /* synthetic */ long e;
    public final /* synthetic */ Object f;

    public /* synthetic */ sab(geb gebVar, long j, long j2, qhe qheVar, long j3) {
        this.b = gebVar;
        this.c = j;
        this.d = j2;
        this.f = qheVar;
        this.e = j3;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        Object obj = this.f;
        switch (b) {
            case 0:
                geb gebVar = this.b;
                gebVar.getClass();
                an.h3(new lbb(gebVar, (df) obj, tLObject, this.c, this.d, this.e, tL_error));
                break;
            default:
                an.h3(new lbb(this.b, tLObject, this.c, this.d, (qhe) obj, tL_error, this.e));
                break;
        }
    }

    public /* synthetic */ sab(geb gebVar, df dfVar, long j, long j2, long j3) {
        this.b = gebVar;
        this.f = dfVar;
        this.c = j;
        this.d = j2;
        this.e = j3;
    }
}
