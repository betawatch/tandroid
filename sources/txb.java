// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class txb implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ zyb b;

    public /* synthetic */ txb(zyb zybVar, byte b) {
        this.a = b;
        this.b = zybVar;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(final TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        final zyb zybVar = this.b;
        switch (b) {
            case 0:
                zybVar.getClass();
                final byte b2 = 1;
                am.f3(new Runnable() { // from class: sxb
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b3 = b2;
                        TLObject tLObject2 = tLObject;
                        zyb zybVar2 = zybVar;
                        switch (b3) {
                            case 0:
                                zybVar2.b1(tLObject2);
                                break;
                            default:
                                zybVar2.getClass();
                                if (tLObject2 instanceof TLRPC.TL_wallPaper) {
                                    TLRPC.TL_wallPaper tL_wallPaper = (TLRPC.TL_wallPaper) tLObject2;
                                    if (tL_wallPaper.pattern) {
                                        zybVar2.Y0 = tL_wallPaper;
                                        zybVar2.h1(false);
                                        zybVar2.p1();
                                        zybVar2.W0.add(0, zybVar2.Y0);
                                        xyb xybVar = zybVar2.S0;
                                        if (xybVar != null) {
                                            xybVar.f();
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
                am.f3(new Runnable() { // from class: sxb
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b32 = b3;
                        TLObject tLObject2 = tLObject;
                        zyb zybVar2 = zybVar;
                        switch (b32) {
                            case 0:
                                zybVar2.b1(tLObject2);
                                break;
                            default:
                                zybVar2.getClass();
                                if (tLObject2 instanceof TLRPC.TL_wallPaper) {
                                    TLRPC.TL_wallPaper tL_wallPaper = (TLRPC.TL_wallPaper) tLObject2;
                                    if (tL_wallPaper.pattern) {
                                        zybVar2.Y0 = tL_wallPaper;
                                        zybVar2.h1(false);
                                        zybVar2.p1();
                                        zybVar2.W0.add(0, zybVar2.Y0);
                                        xyb xybVar = zybVar2.S0;
                                        if (xybVar != null) {
                                            xybVar.f();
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
