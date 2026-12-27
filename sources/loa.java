// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class loa implements RequestDelegate {
    public final /* synthetic */ o7d a;
    public final /* synthetic */ ooa b;

    public loa(ooa ooaVar, o7d o7dVar) {
        this.b = ooaVar;
        this.a = o7dVar;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        an.h3(new m59((Object) this, (Object) tLObject, (Object) this.a, (Object) tL_error, (byte) 17));
    }
}
