// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class iha implements RequestDelegate {
    public final /* synthetic */ qce a;
    public final /* synthetic */ jha b;

    public iha(jha jhaVar, qce qceVar) {
        this.b = jhaVar;
        this.a = qceVar;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        nm.h3(new pz8(this, tL_error, this.a, tLObject));
    }
}
