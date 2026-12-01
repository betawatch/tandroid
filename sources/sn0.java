// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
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
