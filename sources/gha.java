// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class gha implements RequestDelegate {
    public final /* synthetic */ Runnable a;
    public final /* synthetic */ hha b;

    public gha(hha hhaVar, Runnable runnable) {
        this.b = hhaVar;
        this.a = runnable;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        nm.h3(new e49(this, tLObject, this.a, (byte) 28));
    }
}
