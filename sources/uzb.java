// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final /* synthetic */ class uzb implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ a1c b;

    public /* synthetic */ uzb(a1c a1cVar, byte b) {
        this.a = b;
        this.b = a1cVar;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(final TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        final a1c a1cVar = this.b;
        switch (b) {
            case 0:
                a1cVar.getClass();
                final byte b2 = 1;
                bm.f3(new Runnable() { // from class: tzb
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b3 = b2;
                        TLObject tLObject2 = tLObject;
                        a1c a1cVar2 = a1cVar;
                        switch (b3) {
                            case 0:
                                a1cVar2.b1(tLObject2);
                                break;
                            default:
                                a1cVar2.getClass();
                                if (tLObject2 instanceof TLRPC.TL_wallPaper) {
                                    TLRPC.TL_wallPaper tL_wallPaper = (TLRPC.TL_wallPaper) tLObject2;
                                    if (tL_wallPaper.pattern) {
                                        a1cVar2.Y0 = tL_wallPaper;
                                        a1cVar2.h1(false);
                                        a1cVar2.p1();
                                        a1cVar2.W0.add(0, a1cVar2.Y0);
                                        y0c y0cVar = a1cVar2.S0;
                                        if (y0cVar != null) {
                                            y0cVar.f();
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
                bm.f3(new Runnable() { // from class: tzb
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b32 = b3;
                        TLObject tLObject2 = tLObject;
                        a1c a1cVar2 = a1cVar;
                        switch (b32) {
                            case 0:
                                a1cVar2.b1(tLObject2);
                                break;
                            default:
                                a1cVar2.getClass();
                                if (tLObject2 instanceof TLRPC.TL_wallPaper) {
                                    TLRPC.TL_wallPaper tL_wallPaper = (TLRPC.TL_wallPaper) tLObject2;
                                    if (tL_wallPaper.pattern) {
                                        a1cVar2.Y0 = tL_wallPaper;
                                        a1cVar2.h1(false);
                                        a1cVar2.p1();
                                        a1cVar2.W0.add(0, a1cVar2.Y0);
                                        y0c y0cVar = a1cVar2.S0;
                                        if (y0cVar != null) {
                                            y0cVar.f();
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
