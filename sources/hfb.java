// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes3.dex */
public final class hfb implements RequestDelegate {
    public final /* synthetic */ long a;
    public final /* synthetic */ ubf b;
    public final /* synthetic */ xfb c;

    public hfb(xfb xfbVar, long j, ubf ubfVar) {
        this.c = xfbVar;
        this.a = j;
        this.b = ubfVar;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        nm.h3(new hb9((Object) this, (Object) tLObject, this.a, (Object) this.b, (byte) 12));
    }
}
