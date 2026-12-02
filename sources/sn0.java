// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final /* synthetic */ class sn0 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ vhc b;
    public final /* synthetic */ vhc c;

    public /* synthetic */ sn0(vhc vhcVar, vhc vhcVar2, byte b) {
        this.a = b;
        this.b = vhcVar;
        this.c = vhcVar2;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        switch (this.a) {
            case 0:
                gl.d3(new gv6(tL_error, this.b, this.c));
                break;
            default:
                gl.d3(new yc7(tL_error, this.b, tLObject, this.c, (byte) 9));
                break;
        }
    }
}
