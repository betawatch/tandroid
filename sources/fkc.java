// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final /* synthetic */ class fkc implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ lkc b;

    public /* synthetic */ fkc(lkc lkcVar, byte b) {
        this.a = b;
        this.b = lkcVar;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(final TLObject tLObject, final TLRPC.TL_error tL_error) {
        byte b = this.a;
        final byte b2 = 0;
        final byte b3 = 1;
        final lkc lkcVar = this.b;
        switch (b) {
            case 0:
                bm.g3(new Runnable() { // from class: ikc
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b4 = b2;
                        TLObject tLObject2 = tLObject;
                        TLRPC.TL_error tL_error2 = tL_error;
                        lkc lkcVar2 = lkcVar;
                        switch (b4) {
                            case 0:
                                lkcVar2.j0(tLObject2, tL_error2);
                                break;
                            default:
                                lkcVar2.k0(tLObject2, tL_error2);
                                break;
                        }
                    }
                });
                break;
            case 1:
                bm.g3(new hkc(lkcVar, tL_error, b3));
                break;
            case 2:
                bm.g3(new hkc(lkcVar, tL_error, b2));
                break;
            case 3:
                bm.g3(new hkc(lkcVar, tL_error, (byte) 3));
                break;
            default:
                lkcVar.getClass();
                bm.g3(new Runnable() { // from class: ikc
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b4 = b3;
                        TLObject tLObject2 = tLObject;
                        TLRPC.TL_error tL_error2 = tL_error;
                        lkc lkcVar2 = lkcVar;
                        switch (b4) {
                            case 0:
                                lkcVar2.j0(tLObject2, tL_error2);
                                break;
                            default:
                                lkcVar2.k0(tLObject2, tL_error2);
                                break;
                        }
                    }
                });
                break;
        }
    }
}
