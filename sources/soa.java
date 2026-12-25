// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tlgen.TLMethod_messages_initHistoryImport;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class soa implements RequestDelegate {
    public final /* synthetic */ TLMethod_messages_initHistoryImport a;
    public final /* synthetic */ voa b;

    public soa(voa voaVar, TLMethod_messages_initHistoryImport tLMethod_messages_initHistoryImport) {
        this.b = voaVar;
        this.a = tLMethod_messages_initHistoryImport;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        cn.g3(new r59((Object) this, (Object) tLObject, (Object) this.a, (Object) tL_error, (byte) 18));
    }
}
