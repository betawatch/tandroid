// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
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
