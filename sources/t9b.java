// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final /* synthetic */ class t9b implements RequestDelegate {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ hdb b;
    public final /* synthetic */ long c;
    public final /* synthetic */ long d;
    public final /* synthetic */ long e;
    public final /* synthetic */ Object f;

    public /* synthetic */ t9b(hdb hdbVar, long j, long j2, ege egeVar, long j3) {
        this.b = hdbVar;
        this.c = j;
        this.d = j2;
        this.f = egeVar;
        this.e = j3;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        Object obj = this.f;
        switch (b) {
            case 0:
                hdb hdbVar = this.b;
                hdbVar.getClass();
                an.h3(new lab(hdbVar, (df) obj, tLObject, this.c, this.d, this.e, tL_error));
                break;
            default:
                an.h3(new lab(this.b, tLObject, this.c, this.d, (ege) obj, tL_error, this.e));
                break;
        }
    }

    public /* synthetic */ t9b(hdb hdbVar, df dfVar, long j, long j2, long j3) {
        this.b = hdbVar;
        this.f = dfVar;
        this.c = j;
        this.d = j2;
        this.e = j3;
    }
}
