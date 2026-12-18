// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class coa implements RequestDelegate {
    public final /* synthetic */ String a;
    public final /* synthetic */ eoa b;

    public coa(eoa eoaVar, String str) {
        this.b = eoaVar;
        this.a = str;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        cm.f3(new gka((Object) this, (Object) this.a, (byte) 3));
    }
}
