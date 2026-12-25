// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tlgen.TLMethod_messages_startHistoryImport;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes3.dex */
public final class uoa implements RequestDelegate {
    public final /* synthetic */ TLMethod_messages_startHistoryImport a;
    public final /* synthetic */ voa b;

    public uoa(voa voaVar, TLMethod_messages_startHistoryImport tLMethod_messages_startHistoryImport) {
        this.b = voaVar;
        this.a = tLMethod_messages_startHistoryImport;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        cn.g3(new ig9(this, tL_error, this.a, (byte) 25));
    }
}
