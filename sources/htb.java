// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class htb implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ nub b;

    public /* synthetic */ htb(nub nubVar, byte b) {
        this.a = b;
        this.b = nubVar;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(final TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        final nub nubVar = this.b;
        switch (b) {
            case 0:
                nubVar.getClass();
                final byte b2 = 1;
                hl.d3(new Runnable() { // from class: gtb
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b3 = b2;
                        TLObject tLObject2 = tLObject;
                        nub nubVar2 = nubVar;
                        switch (b3) {
                            case 0:
                                nubVar2.Z0(tLObject2);
                                break;
                            default:
                                nubVar2.getClass();
                                if (tLObject2 instanceof TLRPC.TL_wallPaper) {
                                    TLRPC.TL_wallPaper tL_wallPaper = (TLRPC.TL_wallPaper) tLObject2;
                                    if (tL_wallPaper.pattern) {
                                        nubVar2.Y0 = tL_wallPaper;
                                        nubVar2.f1(false);
                                        nubVar2.n1();
                                        nubVar2.W0.add(0, nubVar2.Y0);
                                        lub lubVar = nubVar2.S0;
                                        if (lubVar != null) {
                                            lubVar.f();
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
                hl.d3(new Runnable() { // from class: gtb
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b32 = b3;
                        TLObject tLObject2 = tLObject;
                        nub nubVar2 = nubVar;
                        switch (b32) {
                            case 0:
                                nubVar2.Z0(tLObject2);
                                break;
                            default:
                                nubVar2.getClass();
                                if (tLObject2 instanceof TLRPC.TL_wallPaper) {
                                    TLRPC.TL_wallPaper tL_wallPaper = (TLRPC.TL_wallPaper) tLObject2;
                                    if (tL_wallPaper.pattern) {
                                        nubVar2.Y0 = tL_wallPaper;
                                        nubVar2.f1(false);
                                        nubVar2.n1();
                                        nubVar2.W0.add(0, nubVar2.Y0);
                                        lub lubVar = nubVar2.S0;
                                        if (lubVar != null) {
                                            lubVar.f();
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
