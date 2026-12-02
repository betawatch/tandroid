// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class rxa implements RequestDelegate {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ q0b b;
    public final /* synthetic */ long c;
    public final /* synthetic */ long d;
    public final /* synthetic */ long e;
    public final /* synthetic */ Object f;

    public /* synthetic */ rxa(q0b q0bVar, long j, long j2, qic qicVar, long j3) {
        this.b = q0bVar;
        this.c = j;
        this.d = j2;
        this.f = qicVar;
        this.e = j3;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        Object obj = this.f;
        switch (b) {
            case 0:
                q0b q0bVar = this.b;
                q0bVar.getClass();
                ol.d3(new xxa(q0bVar, (pd) obj, tLObject, this.c, this.d, this.e, tL_error));
                break;
            default:
                ol.d3(new xxa(this.b, tLObject, this.c, this.d, (qic) obj, tL_error, this.e));
                break;
        }
    }

    public /* synthetic */ rxa(q0b q0bVar, pd pdVar, long j, long j2, long j3) {
        this.b = q0bVar;
        this.f = pdVar;
        this.c = j;
        this.d = j2;
        this.e = j3;
    }
}
