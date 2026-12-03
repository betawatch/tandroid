// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes.dex */
public final class sca implements RequestDelegate {
    public final /* synthetic */ String a;
    public final /* synthetic */ uca b;

    public sca(uca ucaVar, String str) {
        this.b = ucaVar;
        this.a = str;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        pl.e3(new kca((Object) this, (Object) this.a, (byte) 1));
    }
}
