// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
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
        ol.d3(new kca((Object) this, (Object) this.a, (byte) 1));
    }
}
