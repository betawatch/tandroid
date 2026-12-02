// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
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
