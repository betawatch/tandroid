// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.p;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ec8 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ p b;

    public /* synthetic */ ec8(p pVar, byte b) {
        this.a = b;
        this.b = pVar;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(final TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        final byte b2 = 0;
        final p pVar = this.b;
        switch (b) {
            case 0:
                bm.g3(new Runnable() { // from class: mc8
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b3 = b2;
                        TLObject tLObject2 = tLObject;
                        p pVar2 = pVar;
                        switch (b3) {
                            case 0:
                                pVar2.r0(tLObject2);
                                break;
                            default:
                                pVar2.t0(tLObject2);
                                break;
                        }
                    }
                });
                break;
            case 1:
                bm.g3(new kc8(pVar, tL_error, tLObject, b2));
                break;
            case 2:
                bm.g3(new b08(pVar, tL_error, (byte) 18));
                break;
            default:
                final byte b3 = 1;
                bm.g3(new Runnable() { // from class: mc8
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b32 = b3;
                        TLObject tLObject2 = tLObject;
                        p pVar2 = pVar;
                        switch (b32) {
                            case 0:
                                pVar2.r0(tLObject2);
                                break;
                            default:
                                pVar2.t0(tLObject2);
                                break;
                        }
                    }
                });
                break;
        }
    }
}
