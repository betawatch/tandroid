// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final /* synthetic */ class gdc implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ odc b;

    public /* synthetic */ gdc(odc odcVar, byte b) {
        this.a = b;
        this.b = odcVar;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(final TLObject tLObject, final TLRPC.TL_error tL_error) {
        byte b = this.a;
        final byte b2 = 0;
        final byte b3 = 1;
        final odc odcVar = this.b;
        switch (b) {
            case 0:
                ol.d3(new Runnable() { // from class: idc
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b4 = b2;
                        TLObject tLObject2 = tLObject;
                        TLRPC.TL_error tL_error2 = tL_error;
                        odc odcVar2 = odcVar;
                        switch (b4) {
                            case 0:
                                odcVar2.p0(tLObject2, tL_error2);
                                break;
                            default:
                                odcVar2.q0(tLObject2, tL_error2);
                                break;
                        }
                    }
                });
                break;
            case 1:
                ol.d3(new jdc(odcVar, tL_error, b2));
                break;
            case 2:
                ol.d3(new jdc(odcVar, tL_error, b3));
                break;
            case 3:
                ol.d3(new jdc(odcVar, tL_error, (byte) 2));
                break;
            default:
                odcVar.getClass();
                ol.d3(new Runnable() { // from class: idc
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b4 = b3;
                        TLObject tLObject2 = tLObject;
                        TLRPC.TL_error tL_error2 = tL_error;
                        odc odcVar2 = odcVar;
                        switch (b4) {
                            case 0:
                                odcVar2.p0(tLObject2, tL_error2);
                                break;
                            default:
                                odcVar2.q0(tLObject2, tL_error2);
                                break;
                        }
                    }
                });
                break;
        }
    }
}
