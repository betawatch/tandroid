// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes3.dex */
public final class eob implements RequestDelegate {
    public final /* synthetic */ long a;
    public final /* synthetic */ cxc b;
    public final /* synthetic */ uob c;

    public eob(uob uobVar, long j, cxc cxcVar) {
        this.c = uobVar;
        this.a = j;
        this.b = cxcVar;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        cn.g3(new th9((Object) this, (Object) tLObject, this.a, (Object) this.b, (byte) 12));
    }
}
