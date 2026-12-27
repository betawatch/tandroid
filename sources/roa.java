// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class roa implements RequestDelegate {
    public final /* synthetic */ lgd a;
    public final /* synthetic */ soa b;

    public roa(soa soaVar, lgd lgdVar) {
        this.b = soaVar;
        this.a = lgdVar;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        an.h3(new m59(this, tL_error, this.a, tLObject, (byte) 18));
    }
}
