// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tlgen.TLMethod_messages_initHistoryImport;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class spa implements RequestDelegate {
    public final /* synthetic */ TLMethod_messages_initHistoryImport a;
    public final /* synthetic */ vpa b;

    public spa(vpa vpaVar, TLMethod_messages_initHistoryImport tLMethod_messages_initHistoryImport) {
        this.b = vpaVar;
        this.a = tLMethod_messages_initHistoryImport;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        cn.g3(new q69((Object) this, (Object) tLObject, (Object) this.a, (Object) tL_error, (byte) 18));
    }
}
