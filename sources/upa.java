// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tlgen.TLMethod_messages_startHistoryImport;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes3.dex */
public final class upa implements RequestDelegate {
    public final /* synthetic */ TLMethod_messages_startHistoryImport a;
    public final /* synthetic */ vpa b;

    public upa(vpa vpaVar, TLMethod_messages_startHistoryImport tLMethod_messages_startHistoryImport) {
        this.b = vpaVar;
        this.a = tLMethod_messages_startHistoryImport;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        cn.g3(new dd9(this, tL_error, this.a, (byte) 26));
    }
}
