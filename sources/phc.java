// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class phc implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ vhc b;

    public /* synthetic */ phc(vhc vhcVar, byte b) {
        this.a = b;
        this.b = vhcVar;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(final TLObject tLObject, final TLRPC.TL_error tL_error) {
        byte b = this.a;
        final byte b2 = 0;
        final byte b3 = 1;
        final vhc vhcVar = this.b;
        switch (b) {
            case 0:
                bm.f3(new Runnable() { // from class: shc
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b4 = b2;
                        TLObject tLObject2 = tLObject;
                        TLRPC.TL_error tL_error2 = tL_error;
                        vhc vhcVar2 = vhcVar;
                        switch (b4) {
                            case 0:
                                vhcVar2.k0(tLObject2, tL_error2);
                                break;
                            default:
                                vhcVar2.l0(tLObject2, tL_error2);
                                break;
                        }
                    }
                });
                break;
            case 1:
                bm.f3(new rhc(vhcVar, tL_error, b3));
                break;
            case 2:
                bm.f3(new rhc(vhcVar, tL_error, b2));
                break;
            case 3:
                bm.f3(new rhc(vhcVar, tL_error, (byte) 3));
                break;
            default:
                vhcVar.getClass();
                bm.f3(new Runnable() { // from class: shc
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b4 = b3;
                        TLObject tLObject2 = tLObject;
                        TLRPC.TL_error tL_error2 = tL_error;
                        vhc vhcVar2 = vhcVar;
                        switch (b4) {
                            case 0:
                                vhcVar2.k0(tLObject2, tL_error2);
                                break;
                            default:
                                vhcVar2.l0(tLObject2, tL_error2);
                                break;
                        }
                    }
                });
                break;
        }
    }
}
