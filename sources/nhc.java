// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class nhc implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ thc b;

    public /* synthetic */ nhc(thc thcVar, byte b) {
        this.a = b;
        this.b = thcVar;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(final TLObject tLObject, final TLRPC.TL_error tL_error) {
        byte b = this.a;
        final byte b2 = 0;
        final byte b3 = 1;
        final thc thcVar = this.b;
        switch (b) {
            case 0:
                bm.f3(new Runnable() { // from class: qhc
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b4 = b2;
                        TLObject tLObject2 = tLObject;
                        TLRPC.TL_error tL_error2 = tL_error;
                        thc thcVar2 = thcVar;
                        switch (b4) {
                            case 0:
                                thcVar2.k0(tLObject2, tL_error2);
                                break;
                            default:
                                thcVar2.l0(tLObject2, tL_error2);
                                break;
                        }
                    }
                });
                break;
            case 1:
                bm.f3(new phc(thcVar, tL_error, b3));
                break;
            case 2:
                bm.f3(new phc(thcVar, tL_error, b2));
                break;
            case 3:
                bm.f3(new phc(thcVar, tL_error, (byte) 3));
                break;
            default:
                thcVar.getClass();
                bm.f3(new Runnable() { // from class: qhc
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b4 = b3;
                        TLObject tLObject2 = tLObject;
                        TLRPC.TL_error tL_error2 = tL_error;
                        thc thcVar2 = thcVar;
                        switch (b4) {
                            case 0:
                                thcVar2.k0(tLObject2, tL_error2);
                                break;
                            default:
                                thcVar2.l0(tLObject2, tL_error2);
                                break;
                        }
                    }
                });
                break;
        }
    }
}
