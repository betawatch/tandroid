// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class poa implements RequestDelegate {
    public final /* synthetic */ Runnable a;
    public final /* synthetic */ qoa b;

    public poa(qoa qoaVar, Runnable runnable) {
        this.b = qoaVar;
        this.a = runnable;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        an.h3(new dg9(this, tLObject, this.a, (byte) 26));
    }
}
