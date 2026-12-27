// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ctd implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ jud b;

    public /* synthetic */ ctd(jud judVar, byte b) {
        this.a = b;
        this.b = judVar;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(final TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        final jud judVar = this.b;
        switch (b) {
            case 0:
                judVar.getClass();
                final byte b2 = 1;
                an.h3(new Runnable() { // from class: btd
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b3 = b2;
                        TLObject tLObject2 = tLObject;
                        jud judVar2 = judVar;
                        switch (b3) {
                            case 0:
                                judVar2.i1(tLObject2);
                                break;
                            default:
                                judVar2.getClass();
                                if (tLObject2 instanceof TLRPC.TL_wallPaper) {
                                    TLRPC.TL_wallPaper tL_wallPaper = (TLRPC.TL_wallPaper) tLObject2;
                                    if (tL_wallPaper.pattern) {
                                        judVar2.b1 = tL_wallPaper;
                                        judVar2.o1(false);
                                        judVar2.w1();
                                        judVar2.Z0.add(0, judVar2.b1);
                                        hud hudVar = judVar2.V0;
                                        if (hudVar != null) {
                                            hudVar.f();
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
                an.h3(new Runnable() { // from class: btd
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b32 = b3;
                        TLObject tLObject2 = tLObject;
                        jud judVar2 = judVar;
                        switch (b32) {
                            case 0:
                                judVar2.i1(tLObject2);
                                break;
                            default:
                                judVar2.getClass();
                                if (tLObject2 instanceof TLRPC.TL_wallPaper) {
                                    TLRPC.TL_wallPaper tL_wallPaper = (TLRPC.TL_wallPaper) tLObject2;
                                    if (tL_wallPaper.pattern) {
                                        judVar2.b1 = tL_wallPaper;
                                        judVar2.o1(false);
                                        judVar2.w1();
                                        judVar2.Z0.add(0, judVar2.b1);
                                        hud hudVar = judVar2.V0;
                                        if (hudVar != null) {
                                            hudVar.f();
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
