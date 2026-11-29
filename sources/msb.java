// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class msb implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ stb b;

    public /* synthetic */ msb(stb stbVar, byte b) {
        this.a = b;
        this.b = stbVar;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(final TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        final stb stbVar = this.b;
        switch (b) {
            case 0:
                stbVar.getClass();
                final byte b2 = 1;
                hm.c3(new Runnable() { // from class: lsb
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b3 = b2;
                        TLObject tLObject2 = tLObject;
                        stb stbVar2 = stbVar;
                        switch (b3) {
                            case 0:
                                stbVar2.a1(tLObject2);
                                break;
                            default:
                                stbVar2.getClass();
                                if (tLObject2 instanceof TLRPC.TL_wallPaper) {
                                    TLRPC.TL_wallPaper tL_wallPaper = (TLRPC.TL_wallPaper) tLObject2;
                                    if (tL_wallPaper.pattern) {
                                        stbVar2.Y0 = tL_wallPaper;
                                        stbVar2.g1(false);
                                        stbVar2.o1();
                                        stbVar2.W0.add(0, stbVar2.Y0);
                                        qtb qtbVar = stbVar2.S0;
                                        if (qtbVar != null) {
                                            qtbVar.f();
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
                hm.c3(new Runnable() { // from class: lsb
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b32 = b3;
                        TLObject tLObject2 = tLObject;
                        stb stbVar2 = stbVar;
                        switch (b32) {
                            case 0:
                                stbVar2.a1(tLObject2);
                                break;
                            default:
                                stbVar2.getClass();
                                if (tLObject2 instanceof TLRPC.TL_wallPaper) {
                                    TLRPC.TL_wallPaper tL_wallPaper = (TLRPC.TL_wallPaper) tLObject2;
                                    if (tL_wallPaper.pattern) {
                                        stbVar2.Y0 = tL_wallPaper;
                                        stbVar2.g1(false);
                                        stbVar2.o1();
                                        stbVar2.W0.add(0, stbVar2.Y0);
                                        qtb qtbVar = stbVar2.S0;
                                        if (qtbVar != null) {
                                            qtbVar.f();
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
