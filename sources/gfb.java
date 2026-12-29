// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class gfb implements RequestDelegate {
    public final /* synthetic */ long a;
    public final /* synthetic */ u66 b;
    public final /* synthetic */ xfb c;

    public gfb(xfb xfbVar, long j, u66 u66Var) {
        this.c = xfbVar;
        this.a = j;
        this.b = u66Var;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        nm.h3(new hb9(this, tLObject, this.a, this.b, (byte) 11));
    }
}
