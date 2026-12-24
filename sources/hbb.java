// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes3.dex */
public final /* synthetic */ class hbb implements RequestDelegate {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ meb b;
    public final /* synthetic */ long c;
    public final /* synthetic */ long d;
    public final /* synthetic */ long e;
    public final /* synthetic */ Object f;

    public /* synthetic */ hbb(meb mebVar, long j, long j2, kyc kycVar, long j3) {
        this.b = mebVar;
        this.c = j;
        this.d = j2;
        this.f = kycVar;
        this.e = j3;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        Object obj = this.f;
        switch (b) {
            case 0:
                meb mebVar = this.b;
                mebVar.getClass();
                cn.g3(new sbb(mebVar, (ef) obj, tLObject, this.c, this.d, this.e, tL_error));
                break;
            default:
                cn.g3(new sbb(this.b, tLObject, this.c, this.d, (kyc) obj, tL_error, this.e));
                break;
        }
    }

    public /* synthetic */ hbb(meb mebVar, ef efVar, long j, long j2, long j3) {
        this.b = mebVar;
        this.f = efVar;
        this.c = j;
        this.d = j2;
        this.e = j3;
    }
}
