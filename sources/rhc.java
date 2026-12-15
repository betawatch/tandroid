// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final /* synthetic */ class rhc implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ xhc b;

    public /* synthetic */ rhc(xhc xhcVar, byte b) {
        this.a = b;
        this.b = xhcVar;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(final TLObject tLObject, final TLRPC.TL_error tL_error) {
        byte b = this.a;
        final byte b2 = 0;
        final byte b3 = 1;
        final xhc xhcVar = this.b;
        switch (b) {
            case 0:
                bm.f3(new Runnable() { // from class: uhc
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b4 = b2;
                        TLObject tLObject2 = tLObject;
                        TLRPC.TL_error tL_error2 = tL_error;
                        xhc xhcVar2 = xhcVar;
                        switch (b4) {
                            case 0:
                                xhcVar2.k0(tLObject2, tL_error2);
                                break;
                            default:
                                xhcVar2.l0(tLObject2, tL_error2);
                                break;
                        }
                    }
                });
                break;
            case 1:
                bm.f3(new thc(xhcVar, tL_error, b3));
                break;
            case 2:
                bm.f3(new thc(xhcVar, tL_error, b2));
                break;
            case 3:
                bm.f3(new thc(xhcVar, tL_error, (byte) 3));
                break;
            default:
                xhcVar.getClass();
                bm.f3(new Runnable() { // from class: uhc
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b4 = b3;
                        TLObject tLObject2 = tLObject;
                        TLRPC.TL_error tL_error2 = tL_error;
                        xhc xhcVar2 = xhcVar;
                        switch (b4) {
                            case 0:
                                xhcVar2.k0(tLObject2, tL_error2);
                                break;
                            default:
                                xhcVar2.l0(tLObject2, tL_error2);
                                break;
                        }
                    }
                });
                break;
        }
    }
}
