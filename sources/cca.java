// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes.dex */
public final class cca implements RequestDelegate {
    public final /* synthetic */ TLRPC.TL_messages_initHistoryImport a;
    public final /* synthetic */ fca b;

    public cca(fca fcaVar, TLRPC.TL_messages_initHistoryImport tL_messages_initHistoryImport) {
        this.b = fcaVar;
        this.a = tL_messages_initHistoryImport;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        gl.d3(new eu8((Object) this, tLObject, (Object) this.a, tL_error, (byte) 18));
    }
}
