// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes3.dex */
public final class pab implements RequestDelegate {
    public final /* synthetic */ long a;
    public final /* synthetic */ vhc b;
    public final /* synthetic */ ebb c;

    public pab(ebb ebbVar, long j, vhc vhcVar) {
        this.c = ebbVar;
        this.a = j;
        this.b = vhcVar;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        gl.d3(new r59((Object) this, (Object) tLObject, this.a, (Object) this.b, (byte) 12));
    }
}
