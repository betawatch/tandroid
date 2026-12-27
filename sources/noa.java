// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class noa implements RequestDelegate {
    public final /* synthetic */ had a;
    public final /* synthetic */ ooa b;

    public noa(ooa ooaVar, had hadVar) {
        this.b = ooaVar;
        this.a = hadVar;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        an.h3(new dg9(this, tL_error, this.a, (byte) 25));
    }
}
