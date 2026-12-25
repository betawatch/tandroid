// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class r8c implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ y9c b;

    public /* synthetic */ r8c(y9c y9cVar, byte b) {
        this.a = b;
        this.b = y9cVar;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(final TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        final y9c y9cVar = this.b;
        switch (b) {
            case 0:
                y9cVar.getClass();
                final byte b2 = 1;
                cn.g3(new Runnable() { // from class: q8c
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b3 = b2;
                        TLObject tLObject2 = tLObject;
                        y9c y9cVar2 = y9cVar;
                        switch (b3) {
                            case 0:
                                y9cVar2.i1(tLObject2);
                                break;
                            default:
                                y9cVar2.getClass();
                                if (tLObject2 instanceof TLRPC.TL_wallPaper) {
                                    TLRPC.TL_wallPaper tL_wallPaper = (TLRPC.TL_wallPaper) tLObject2;
                                    if (tL_wallPaper.pattern) {
                                        y9cVar2.b1 = tL_wallPaper;
                                        y9cVar2.o1(false);
                                        y9cVar2.w1();
                                        y9cVar2.Z0.add(0, y9cVar2.b1);
                                        w9c w9cVar = y9cVar2.V0;
                                        if (w9cVar != null) {
                                            w9cVar.f();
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
                cn.g3(new Runnable() { // from class: q8c
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b32 = b3;
                        TLObject tLObject2 = tLObject;
                        y9c y9cVar2 = y9cVar;
                        switch (b32) {
                            case 0:
                                y9cVar2.i1(tLObject2);
                                break;
                            default:
                                y9cVar2.getClass();
                                if (tLObject2 instanceof TLRPC.TL_wallPaper) {
                                    TLRPC.TL_wallPaper tL_wallPaper = (TLRPC.TL_wallPaper) tLObject2;
                                    if (tL_wallPaper.pattern) {
                                        y9cVar2.b1 = tL_wallPaper;
                                        y9cVar2.o1(false);
                                        y9cVar2.w1();
                                        y9cVar2.Z0.add(0, y9cVar2.b1);
                                        w9c w9cVar = y9cVar2.V0;
                                        if (w9cVar != null) {
                                            w9cVar.f();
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
