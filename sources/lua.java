// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class lua implements RequestDelegate {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ kxa b;
    public final /* synthetic */ long c;
    public final /* synthetic */ long d;
    public final /* synthetic */ long e;
    public final /* synthetic */ Object f;

    public /* synthetic */ lua(kxa kxaVar, long j, long j2, gfc gfcVar, long j3) {
        this.b = kxaVar;
        this.c = j;
        this.d = j2;
        this.f = gfcVar;
        this.e = j3;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        Object obj = this.f;
        switch (b) {
            case 0:
                kxa kxaVar = this.b;
                kxaVar.getClass();
                gl.d3(new rua(kxaVar, (hd) obj, tLObject, this.c, this.d, this.e, tL_error));
                break;
            default:
                gl.d3(new rua(this.b, tLObject, this.c, this.d, (gfc) obj, tL_error, this.e));
                break;
        }
    }

    public /* synthetic */ lua(kxa kxaVar, hd hdVar, long j, long j2, long j3) {
        this.b = kxaVar;
        this.f = hdVar;
        this.c = j;
        this.d = j2;
        this.e = j3;
    }
}
