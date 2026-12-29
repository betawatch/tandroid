// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class eha implements RequestDelegate {
    public final /* synthetic */ m6e a;
    public final /* synthetic */ fha b;

    public eha(fha fhaVar, m6e m6eVar) {
        this.b = fhaVar;
        this.a = m6eVar;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        nm.h3(new e49(this, tL_error, this.a, (byte) 27));
    }
}
