// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class aac implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ hbc b;

    public /* synthetic */ aac(hbc hbcVar, byte b) {
        this.a = b;
        this.b = hbcVar;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(final TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        final hbc hbcVar = this.b;
        switch (b) {
            case 0:
                hbcVar.getClass();
                final byte b2 = 1;
                cn.g3(new Runnable() { // from class: z9c
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b3 = b2;
                        TLObject tLObject2 = tLObject;
                        hbc hbcVar2 = hbcVar;
                        switch (b3) {
                            case 0:
                                hbcVar2.i1(tLObject2);
                                break;
                            default:
                                hbcVar2.getClass();
                                if (tLObject2 instanceof TLRPC.TL_wallPaper) {
                                    TLRPC.TL_wallPaper tL_wallPaper = (TLRPC.TL_wallPaper) tLObject2;
                                    if (tL_wallPaper.pattern) {
                                        hbcVar2.b1 = tL_wallPaper;
                                        hbcVar2.o1(false);
                                        hbcVar2.w1();
                                        hbcVar2.Z0.add(0, hbcVar2.b1);
                                        fbc fbcVar = hbcVar2.V0;
                                        if (fbcVar != null) {
                                            fbcVar.f();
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
                cn.g3(new Runnable() { // from class: z9c
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b32 = b3;
                        TLObject tLObject2 = tLObject;
                        hbc hbcVar2 = hbcVar;
                        switch (b32) {
                            case 0:
                                hbcVar2.i1(tLObject2);
                                break;
                            default:
                                hbcVar2.getClass();
                                if (tLObject2 instanceof TLRPC.TL_wallPaper) {
                                    TLRPC.TL_wallPaper tL_wallPaper = (TLRPC.TL_wallPaper) tLObject2;
                                    if (tL_wallPaper.pattern) {
                                        hbcVar2.b1 = tL_wallPaper;
                                        hbcVar2.o1(false);
                                        hbcVar2.w1();
                                        hbcVar2.Z0.add(0, hbcVar2.b1);
                                        fbc fbcVar = hbcVar2.V0;
                                        if (fbcVar != null) {
                                            fbcVar.f();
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
