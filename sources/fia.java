// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tlgen.TLMethod_messages_startHistoryImport;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final class fia implements RequestDelegate {
    public final /* synthetic */ TLMethod_messages_startHistoryImport a;
    public final /* synthetic */ gia b;

    public fia(gia giaVar, TLMethod_messages_startHistoryImport tLMethod_messages_startHistoryImport) {
        this.b = giaVar;
        this.a = tLMethod_messages_startHistoryImport;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        bm.g3(new za9(this, tL_error, this.a, (byte) 24));
    }
}
