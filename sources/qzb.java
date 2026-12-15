// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class qzb implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ w0c b;

    public /* synthetic */ qzb(w0c w0cVar, byte b) {
        this.a = b;
        this.b = w0cVar;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(final TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        final w0c w0cVar = this.b;
        switch (b) {
            case 0:
                w0cVar.getClass();
                final byte b2 = 1;
                bm.f3(new Runnable() { // from class: pzb
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b3 = b2;
                        TLObject tLObject2 = tLObject;
                        w0c w0cVar2 = w0cVar;
                        switch (b3) {
                            case 0:
                                w0cVar2.b1(tLObject2);
                                break;
                            default:
                                w0cVar2.getClass();
                                if (tLObject2 instanceof TLRPC.TL_wallPaper) {
                                    TLRPC.TL_wallPaper tL_wallPaper = (TLRPC.TL_wallPaper) tLObject2;
                                    if (tL_wallPaper.pattern) {
                                        w0cVar2.Y0 = tL_wallPaper;
                                        w0cVar2.h1(false);
                                        w0cVar2.p1();
                                        w0cVar2.W0.add(0, w0cVar2.Y0);
                                        u0c u0cVar = w0cVar2.S0;
                                        if (u0cVar != null) {
                                            u0cVar.f();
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
                bm.f3(new Runnable() { // from class: pzb
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b32 = b3;
                        TLObject tLObject2 = tLObject;
                        w0c w0cVar2 = w0cVar;
                        switch (b32) {
                            case 0:
                                w0cVar2.b1(tLObject2);
                                break;
                            default:
                                w0cVar2.getClass();
                                if (tLObject2 instanceof TLRPC.TL_wallPaper) {
                                    TLRPC.TL_wallPaper tL_wallPaper = (TLRPC.TL_wallPaper) tLObject2;
                                    if (tL_wallPaper.pattern) {
                                        w0cVar2.Y0 = tL_wallPaper;
                                        w0cVar2.h1(false);
                                        w0cVar2.p1();
                                        w0cVar2.W0.add(0, w0cVar2.Y0);
                                        u0c u0cVar = w0cVar2.S0;
                                        if (u0cVar != null) {
                                            u0cVar.f();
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
