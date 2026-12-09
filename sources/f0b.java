// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class f0b implements RequestDelegate {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ h3b b;
    public final /* synthetic */ long c;
    public final /* synthetic */ long d;
    public final /* synthetic */ long e;
    public final /* synthetic */ Object f;

    public /* synthetic */ f0b(h3b h3bVar, long j, long j2, glc glcVar, long j3) {
        this.b = h3bVar;
        this.c = j;
        this.d = j2;
        this.f = glcVar;
        this.e = j3;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        Object obj = this.f;
        switch (b) {
            case 0:
                h3b h3bVar = this.b;
                h3bVar.getClass();
                bm.f3(new m0b(h3bVar, (de) obj, tLObject, this.c, this.d, this.e, tL_error));
                break;
            default:
                bm.f3(new m0b(this.b, tLObject, this.c, this.d, (glc) obj, tL_error, this.e));
                break;
        }
    }

    public /* synthetic */ f0b(h3b h3bVar, de deVar, long j, long j2, long j3) {
        this.b = h3bVar;
        this.f = deVar;
        this.c = j;
        this.d = j2;
        this.e = j3;
    }
}
