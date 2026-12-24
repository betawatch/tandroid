// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class gq0 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ kyc b;
    public final /* synthetic */ kyc c;

    public /* synthetic */ gq0(kyc kycVar, kyc kycVar2, byte b) {
        this.a = b;
        this.b = kycVar;
        this.c = kycVar2;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        switch (this.a) {
            case 0:
                cn.g3(new o57(tL_error, this.b, this.c));
                break;
            default:
                cn.g3(new om7(tL_error, this.b, tLObject, this.c, (byte) 9));
                break;
        }
    }
}
