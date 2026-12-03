// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final /* synthetic */ class hdc implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ pdc b;

    public /* synthetic */ hdc(pdc pdcVar, byte b) {
        this.a = b;
        this.b = pdcVar;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(final TLObject tLObject, final TLRPC.TL_error tL_error) {
        byte b = this.a;
        final byte b2 = 0;
        final byte b3 = 1;
        final pdc pdcVar = this.b;
        switch (b) {
            case 0:
                pl.e3(new Runnable() { // from class: jdc
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b4 = b2;
                        TLObject tLObject2 = tLObject;
                        TLRPC.TL_error tL_error2 = tL_error;
                        pdc pdcVar2 = pdcVar;
                        switch (b4) {
                            case 0:
                                pdcVar2.p0(tLObject2, tL_error2);
                                break;
                            default:
                                pdcVar2.q0(tLObject2, tL_error2);
                                break;
                        }
                    }
                });
                break;
            case 1:
                pl.e3(new kdc(pdcVar, tL_error, b2));
                break;
            case 2:
                pl.e3(new kdc(pdcVar, tL_error, b3));
                break;
            case 3:
                pl.e3(new kdc(pdcVar, tL_error, (byte) 2));
                break;
            default:
                pdcVar.getClass();
                pl.e3(new Runnable() { // from class: jdc
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b4 = b3;
                        TLObject tLObject2 = tLObject;
                        TLRPC.TL_error tL_error2 = tL_error;
                        pdc pdcVar2 = pdcVar;
                        switch (b4) {
                            case 0:
                                pdcVar2.p0(tLObject2, tL_error2);
                                break;
                            default:
                                pdcVar2.q0(tLObject2, tL_error2);
                                break;
                        }
                    }
                });
                break;
        }
    }
}
