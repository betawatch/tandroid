// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final /* synthetic */ class jzb implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ p0c b;

    public /* synthetic */ jzb(p0c p0cVar, byte b) {
        this.a = b;
        this.b = p0cVar;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(final TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        final p0c p0cVar = this.b;
        switch (b) {
            case 0:
                p0cVar.getClass();
                final byte b2 = 1;
                bm.f3(new Runnable() { // from class: izb
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b3 = b2;
                        TLObject tLObject2 = tLObject;
                        p0c p0cVar2 = p0cVar;
                        switch (b3) {
                            case 0:
                                p0cVar2.b1(tLObject2);
                                break;
                            default:
                                p0cVar2.getClass();
                                if (tLObject2 instanceof TLRPC.TL_wallPaper) {
                                    TLRPC.TL_wallPaper tL_wallPaper = (TLRPC.TL_wallPaper) tLObject2;
                                    if (tL_wallPaper.pattern) {
                                        p0cVar2.Y0 = tL_wallPaper;
                                        p0cVar2.h1(false);
                                        p0cVar2.p1();
                                        p0cVar2.W0.add(0, p0cVar2.Y0);
                                        n0c n0cVar = p0cVar2.S0;
                                        if (n0cVar != null) {
                                            n0cVar.f();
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
                bm.f3(new Runnable() { // from class: izb
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b32 = b3;
                        TLObject tLObject2 = tLObject;
                        p0c p0cVar2 = p0cVar;
                        switch (b32) {
                            case 0:
                                p0cVar2.b1(tLObject2);
                                break;
                            default:
                                p0cVar2.getClass();
                                if (tLObject2 instanceof TLRPC.TL_wallPaper) {
                                    TLRPC.TL_wallPaper tL_wallPaper = (TLRPC.TL_wallPaper) tLObject2;
                                    if (tL_wallPaper.pattern) {
                                        p0cVar2.Y0 = tL_wallPaper;
                                        p0cVar2.h1(false);
                                        p0cVar2.p1();
                                        p0cVar2.W0.add(0, p0cVar2.Y0);
                                        n0c n0cVar = p0cVar2.S0;
                                        if (n0cVar != null) {
                                            n0cVar.f();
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
