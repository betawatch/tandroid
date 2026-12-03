// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final /* synthetic */ class hvb implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ nwb b;

    public /* synthetic */ hvb(nwb nwbVar, byte b) {
        this.a = b;
        this.b = nwbVar;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(final TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        final nwb nwbVar = this.b;
        switch (b) {
            case 0:
                nwbVar.getClass();
                final byte b2 = 1;
                ol.d3(new Runnable() { // from class: gvb
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b3 = b2;
                        TLObject tLObject2 = tLObject;
                        nwb nwbVar2 = nwbVar;
                        switch (b3) {
                            case 0:
                                nwbVar2.a1(tLObject2);
                                break;
                            default:
                                nwbVar2.getClass();
                                if (tLObject2 instanceof TLRPC.TL_wallPaper) {
                                    TLRPC.TL_wallPaper tL_wallPaper = (TLRPC.TL_wallPaper) tLObject2;
                                    if (tL_wallPaper.pattern) {
                                        nwbVar2.Y0 = tL_wallPaper;
                                        nwbVar2.g1(false);
                                        nwbVar2.o1();
                                        nwbVar2.W0.add(0, nwbVar2.Y0);
                                        lwb lwbVar = nwbVar2.S0;
                                        if (lwbVar != null) {
                                            lwbVar.f();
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
                ol.d3(new Runnable() { // from class: gvb
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b32 = b3;
                        TLObject tLObject2 = tLObject;
                        nwb nwbVar2 = nwbVar;
                        switch (b32) {
                            case 0:
                                nwbVar2.a1(tLObject2);
                                break;
                            default:
                                nwbVar2.getClass();
                                if (tLObject2 instanceof TLRPC.TL_wallPaper) {
                                    TLRPC.TL_wallPaper tL_wallPaper = (TLRPC.TL_wallPaper) tLObject2;
                                    if (tL_wallPaper.pattern) {
                                        nwbVar2.Y0 = tL_wallPaper;
                                        nwbVar2.g1(false);
                                        nwbVar2.o1();
                                        nwbVar2.W0.add(0, nwbVar2.Y0);
                                        lwb lwbVar = nwbVar2.S0;
                                        if (lwbVar != null) {
                                            lwbVar.f();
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
