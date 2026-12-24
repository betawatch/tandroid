// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes3.dex */
public final class dpb implements RequestDelegate {
    public final /* synthetic */ long a;
    public final /* synthetic */ kyc b;
    public final /* synthetic */ upb c;

    public dpb(upb upbVar, long j, kyc kycVar) {
        this.c = upbVar;
        this.a = j;
        this.b = kycVar;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        cn.g3(new ti9((Object) this, (Object) tLObject, this.a, (Object) this.b, (byte) 12));
    }
}
