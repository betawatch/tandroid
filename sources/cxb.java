// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class cxb implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ jyb b;

    public /* synthetic */ cxb(jyb jybVar, byte b) {
        this.a = b;
        this.b = jybVar;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(final TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        final jyb jybVar = this.b;
        switch (b) {
            case 0:
                jybVar.getClass();
                final byte b2 = 1;
                ul.e3(new Runnable() { // from class: bxb
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b3 = b2;
                        TLObject tLObject2 = tLObject;
                        jyb jybVar2 = jybVar;
                        switch (b3) {
                            case 0:
                                jybVar2.a1(tLObject2);
                                break;
                            default:
                                jybVar2.getClass();
                                if (tLObject2 instanceof TLRPC.TL_wallPaper) {
                                    TLRPC.TL_wallPaper tL_wallPaper = (TLRPC.TL_wallPaper) tLObject2;
                                    if (tL_wallPaper.pattern) {
                                        jybVar2.Y0 = tL_wallPaper;
                                        jybVar2.g1(false);
                                        jybVar2.o1();
                                        jybVar2.W0.add(0, jybVar2.Y0);
                                        hyb hybVar = jybVar2.S0;
                                        if (hybVar != null) {
                                            hybVar.f();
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
                ul.e3(new Runnable() { // from class: bxb
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b32 = b3;
                        TLObject tLObject2 = tLObject;
                        jyb jybVar2 = jybVar;
                        switch (b32) {
                            case 0:
                                jybVar2.a1(tLObject2);
                                break;
                            default:
                                jybVar2.getClass();
                                if (tLObject2 instanceof TLRPC.TL_wallPaper) {
                                    TLRPC.TL_wallPaper tL_wallPaper = (TLRPC.TL_wallPaper) tLObject2;
                                    if (tL_wallPaper.pattern) {
                                        jybVar2.Y0 = tL_wallPaper;
                                        jybVar2.g1(false);
                                        jybVar2.o1();
                                        jybVar2.W0.add(0, jybVar2.Y0);
                                        hyb hybVar = jybVar2.S0;
                                        if (hybVar != null) {
                                            hybVar.f();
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
