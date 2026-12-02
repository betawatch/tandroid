// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes3.dex */
public final class oab implements RequestDelegate {
    public final /* synthetic */ long a;
    public final /* synthetic */ y26 b;
    public final /* synthetic */ ebb c;

    public oab(ebb ebbVar, long j, y26 y26Var) {
        this.c = ebbVar;
        this.a = j;
        this.b = y26Var;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        gl.d3(new r59(this, tLObject, this.a, this.b, (byte) 11));
    }
}
