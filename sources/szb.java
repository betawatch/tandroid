// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class szb implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ y0c b;

    public /* synthetic */ szb(y0c y0cVar, byte b) {
        this.a = b;
        this.b = y0cVar;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(final TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        final y0c y0cVar = this.b;
        switch (b) {
            case 0:
                y0cVar.getClass();
                final byte b2 = 1;
                bm.f3(new Runnable() { // from class: rzb
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b3 = b2;
                        TLObject tLObject2 = tLObject;
                        y0c y0cVar2 = y0cVar;
                        switch (b3) {
                            case 0:
                                y0cVar2.b1(tLObject2);
                                break;
                            default:
                                y0cVar2.getClass();
                                if (tLObject2 instanceof TLRPC.TL_wallPaper) {
                                    TLRPC.TL_wallPaper tL_wallPaper = (TLRPC.TL_wallPaper) tLObject2;
                                    if (tL_wallPaper.pattern) {
                                        y0cVar2.Y0 = tL_wallPaper;
                                        y0cVar2.h1(false);
                                        y0cVar2.p1();
                                        y0cVar2.W0.add(0, y0cVar2.Y0);
                                        w0c w0cVar = y0cVar2.S0;
                                        if (w0cVar != null) {
                                            w0cVar.f();
                                            break;
                                        }
                                    }
                                }
                                break;
                        }
                    }
                });
                break;
            default:
                final byte b3 = 0;
                bm.f3(new Runnable() { // from class: rzb
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b32 = b3;
                        TLObject tLObject2 = tLObject;
                        y0c y0cVar2 = y0cVar;
                        switch (b32) {
                            case 0:
                                y0cVar2.b1(tLObject2);
                                break;
                            default:
                                y0cVar2.getClass();
                                if (tLObject2 instanceof TLRPC.TL_wallPaper) {
                                    TLRPC.TL_wallPaper tL_wallPaper = (TLRPC.TL_wallPaper) tLObject2;
                                    if (tL_wallPaper.pattern) {
                                        y0cVar2.Y0 = tL_wallPaper;
                                        y0cVar2.h1(false);
                                        y0cVar2.p1();
                                        y0cVar2.W0.add(0, y0cVar2.Y0);
                                        w0c w0cVar = y0cVar2.S0;
                                        if (w0cVar != null) {
                                            w0cVar.f();
                                            break;
                                        }
                                    }
                                }
                                break;
                        }
                    }
                });
                break;
        }
    }
}
