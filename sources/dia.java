// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tlgen.TLMethod_messages_initHistoryImport;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public final class dia implements RequestDelegate {
    public final /* synthetic */ TLMethod_messages_initHistoryImport a;
    public final /* synthetic */ gia b;

    public dia(gia giaVar, TLMethod_messages_initHistoryImport tLMethod_messages_initHistoryImport) {
        this.b = giaVar;
        this.a = tLMethod_messages_initHistoryImport;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        bm.g3(new zz8((Object) this, tLObject, (Object) this.a, tL_error, (byte) 17));
    }
}
