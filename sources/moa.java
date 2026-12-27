// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class moa implements RequestDelegate {
    public final /* synthetic */ String a;
    public final /* synthetic */ ooa b;

    public moa(ooa ooaVar, String str) {
        this.b = ooaVar;
        this.a = str;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        an.h3(new oma((Object) this, (Object) this.a, (byte) 2));
    }
}
