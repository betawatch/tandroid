// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class nfc implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ tfc b;

    public /* synthetic */ nfc(tfc tfcVar, byte b) {
        this.a = b;
        this.b = tfcVar;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(final TLObject tLObject, final TLRPC.TL_error tL_error) {
        byte b = this.a;
        final byte b2 = 0;
        final byte b3 = 1;
        final tfc tfcVar = this.b;
        switch (b) {
            case 0:
                am.f3(new Runnable() { // from class: qfc
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b4 = b2;
                        TLObject tLObject2 = tLObject;
                        TLRPC.TL_error tL_error2 = tL_error;
                        tfc tfcVar2 = tfcVar;
                        switch (b4) {
                            case 0:
                                tfcVar2.k0(tLObject2, tL_error2);
                                break;
                            default:
                                tfcVar2.l0(tLObject2, tL_error2);
                                break;
                        }
                    }
                });
                break;
            case 1:
                am.f3(new pfc(tfcVar, tL_error, b3));
                break;
            case 2:
                am.f3(new pfc(tfcVar, tL_error, b2));
                break;
            case 3:
                am.f3(new pfc(tfcVar, tL_error, (byte) 3));
                break;
            default:
                tfcVar.getClass();
                am.f3(new Runnable() { // from class: qfc
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b4 = b3;
                        TLObject tLObject2 = tLObject;
                        TLRPC.TL_error tL_error2 = tL_error;
                        tfc tfcVar2 = tfcVar;
                        switch (b4) {
                            case 0:
                                tfcVar2.k0(tLObject2, tL_error2);
                                break;
                            default:
                                tfcVar2.l0(tLObject2, tL_error2);
                                break;
                        }
                    }
                });
                break;
        }
    }
}
