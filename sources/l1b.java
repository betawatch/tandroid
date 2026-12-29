// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final /* synthetic */ class l1b implements RequestDelegate {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ v4b b;
    public final /* synthetic */ long c;
    public final /* synthetic */ long d;
    public final /* synthetic */ long e;
    public final /* synthetic */ Object f;

    public /* synthetic */ l1b(v4b v4bVar, long j, long j2, ubf ubfVar, long j3) {
        this.b = v4bVar;
        this.c = j;
        this.d = j2;
        this.f = ubfVar;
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
                nm.h3(new d2b(v4bVar, (ze) obj, tLObject, this.c, this.d, this.e, tL_error));
                break;
            default:
                nm.h3(new d2b(this.b, tLObject, this.c, this.d, (ubf) obj, tL_error, this.e));
                break;
        }
    }

    public /* synthetic */ l1b(v4b v4bVar, ze zeVar, long j, long j2, long j3) {
        this.b = v4bVar;
        this.f = zeVar;
        this.c = j;
        this.d = j2;
        this.e = j3;
    }
}
