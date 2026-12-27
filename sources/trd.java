// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class trd implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ atd b;

    public /* synthetic */ trd(atd atdVar, byte b) {
        this.a = b;
        this.b = atdVar;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(final TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        final atd atdVar = this.b;
        switch (b) {
            case 0:
                atdVar.getClass();
                final byte b2 = 1;
                an.h3(new Runnable() { // from class: srd
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b3 = b2;
                        TLObject tLObject2 = tLObject;
                        atd atdVar2 = atdVar;
                        switch (b3) {
                            case 0:
                                atdVar2.i1(tLObject2);
                                break;
                            default:
                                atdVar2.getClass();
                                if (tLObject2 instanceof TLRPC.TL_wallPaper) {
                                    TLRPC.TL_wallPaper tL_wallPaper = (TLRPC.TL_wallPaper) tLObject2;
                                    if (tL_wallPaper.pattern) {
                                        atdVar2.b1 = tL_wallPaper;
                                        atdVar2.o1(false);
                                        atdVar2.w1();
                                        atdVar2.Z0.add(0, atdVar2.b1);
                                        ysd ysdVar = atdVar2.V0;
                                        if (ysdVar != null) {
                                            ysdVar.f();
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
                an.h3(new Runnable() { // from class: srd
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b32 = b3;
                        TLObject tLObject2 = tLObject;
                        atd atdVar2 = atdVar;
                        switch (b32) {
                            case 0:
                                atdVar2.i1(tLObject2);
                                break;
                            default:
                                atdVar2.getClass();
                                if (tLObject2 instanceof TLRPC.TL_wallPaper) {
                                    TLRPC.TL_wallPaper tL_wallPaper = (TLRPC.TL_wallPaper) tLObject2;
                                    if (tL_wallPaper.pattern) {
                                        atdVar2.b1 = tL_wallPaper;
                                        atdVar2.o1(false);
                                        atdVar2.w1();
                                        atdVar2.Z0.add(0, atdVar2.b1);
                                        ysd ysdVar = atdVar2.V0;
                                        if (ysdVar != null) {
                                            ysdVar.f();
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
