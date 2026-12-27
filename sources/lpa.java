// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class lpa implements RequestDelegate {
    public final /* synthetic */ String a;
    public final /* synthetic */ npa b;

    public lpa(npa npaVar, String str) {
        this.b = npaVar;
        this.a = str;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        an.h3(new tja((Object) this, (Object) this.a, (byte) 5));
    }
}
