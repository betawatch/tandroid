// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class cha implements RequestDelegate {
    public final /* synthetic */ t3e a;
    public final /* synthetic */ fha b;

    public cha(fha fhaVar, t3e t3eVar) {
        this.b = fhaVar;
        this.a = t3eVar;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        nm.h3(new pz8((Object) this, (Object) tLObject, (Object) this.a, (Object) tL_error, (byte) 18));
    }
}
