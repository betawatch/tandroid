// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final /* synthetic */ class d2c implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ k3c b;

    public /* synthetic */ d2c(k3c k3cVar, byte b) {
        this.a = b;
        this.b = k3cVar;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(final TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        final k3c k3cVar = this.b;
        switch (b) {
            case 0:
                k3cVar.getClass();
                final byte b2 = 1;
                bm.g3(new Runnable() { // from class: c2c
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b3 = b2;
                        TLObject tLObject2 = tLObject;
                        k3c k3cVar2 = k3cVar;
                        switch (b3) {
                            case 0:
                                k3cVar2.b1(tLObject2);
                                break;
                            default:
                                k3cVar2.getClass();
                                if (tLObject2 instanceof TLRPC.TL_wallPaper) {
                                    TLRPC.TL_wallPaper tL_wallPaper = (TLRPC.TL_wallPaper) tLObject2;
                                    if (tL_wallPaper.pattern) {
                                        k3cVar2.Y0 = tL_wallPaper;
                                        k3cVar2.h1(false);
                                        k3cVar2.p1();
                                        k3cVar2.W0.add(0, k3cVar2.Y0);
                                        i3c i3cVar = k3cVar2.S0;
                                        if (i3cVar != null) {
                                            i3cVar.f();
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
                bm.g3(new Runnable() { // from class: c2c
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b32 = b3;
                        TLObject tLObject2 = tLObject;
                        k3c k3cVar2 = k3cVar;
                        switch (b32) {
                            case 0:
                                k3cVar2.b1(tLObject2);
                                break;
                            default:
                                k3cVar2.getClass();
                                if (tLObject2 instanceof TLRPC.TL_wallPaper) {
                                    TLRPC.TL_wallPaper tL_wallPaper = (TLRPC.TL_wallPaper) tLObject2;
                                    if (tL_wallPaper.pattern) {
                                        k3cVar2.Y0 = tL_wallPaper;
                                        k3cVar2.h1(false);
                                        k3cVar2.p1();
                                        k3cVar2.W0.add(0, k3cVar2.Y0);
                                        i3c i3cVar = k3cVar2.S0;
                                        if (i3cVar != null) {
                                            i3cVar.f();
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
