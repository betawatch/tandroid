// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class dob implements RequestDelegate {
    public final /* synthetic */ long a;
    public final /* synthetic */ tc6 b;
    public final /* synthetic */ uob c;

    public dob(uob uobVar, long j, tc6 tc6Var) {
        this.c = uobVar;
        this.a = j;
        this.b = tc6Var;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        cn.g3(new th9(this, tLObject, this.a, this.b, (byte) 11));
    }
}
