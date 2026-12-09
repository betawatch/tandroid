// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class ffa implements RequestDelegate {
    public final /* synthetic */ String a;
    public final /* synthetic */ hfa b;

    public ffa(hfa hfaVar, String str) {
        this.b = hfaVar;
        this.a = str;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        bm.f3(new wx9((Object) this, (Object) this.a, (byte) 19));
    }
}
