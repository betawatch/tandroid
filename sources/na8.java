// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.p;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class na8 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ p b;

    public /* synthetic */ na8(p pVar, byte b) {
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
                bm.f3(new Runnable() { // from class: ua8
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
                bm.f3(new ta8(pVar, tL_error, tLObject, b2));
                break;
            case 2:
                bm.f3(new h28(pVar, tL_error, (byte) 13));
                break;
            default:
                final byte b3 = 1;
                bm.f3(new Runnable() { // from class: ua8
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
