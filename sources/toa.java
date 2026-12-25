// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class toa implements RequestDelegate {
    public final /* synthetic */ String a;
    public final /* synthetic */ voa b;

    public toa(voa voaVar, String str) {
        this.b = voaVar;
        this.a = str;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        cn.g3(new yka((Object) this, (Object) this.a, (byte) 3));
    }
}
