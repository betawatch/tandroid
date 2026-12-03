// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final /* synthetic */ class gvb implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ mwb b;

    public /* synthetic */ gvb(mwb mwbVar, byte b) {
        this.a = b;
        this.b = mwbVar;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(final TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        final mwb mwbVar = this.b;
        switch (b) {
            case 0:
                mwbVar.getClass();
                final byte b2 = 1;
                ol.d3(new Runnable() { // from class: fvb
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b3 = b2;
                        TLObject tLObject2 = tLObject;
                        mwb mwbVar2 = mwbVar;
                        switch (b3) {
                            case 0:
                                mwbVar2.a1(tLObject2);
                                break;
                            default:
                                mwbVar2.getClass();
                                if (tLObject2 instanceof TLRPC.TL_wallPaper) {
                                    TLRPC.TL_wallPaper tL_wallPaper = (TLRPC.TL_wallPaper) tLObject2;
                                    if (tL_wallPaper.pattern) {
                                        mwbVar2.Y0 = tL_wallPaper;
                                        mwbVar2.g1(false);
                                        mwbVar2.o1();
                                        mwbVar2.W0.add(0, mwbVar2.Y0);
                                        kwb kwbVar = mwbVar2.S0;
                                        if (kwbVar != null) {
                                            kwbVar.f();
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
                ol.d3(new Runnable() { // from class: fvb
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b32 = b3;
                        TLObject tLObject2 = tLObject;
                        mwb mwbVar2 = mwbVar;
                        switch (b32) {
                            case 0:
                                mwbVar2.a1(tLObject2);
                                break;
                            default:
                                mwbVar2.getClass();
                                if (tLObject2 instanceof TLRPC.TL_wallPaper) {
                                    TLRPC.TL_wallPaper tL_wallPaper = (TLRPC.TL_wallPaper) tLObject2;
                                    if (tL_wallPaper.pattern) {
                                        mwbVar2.Y0 = tL_wallPaper;
                                        mwbVar2.g1(false);
                                        mwbVar2.o1();
                                        mwbVar2.W0.add(0, mwbVar2.Y0);
                                        kwb kwbVar = mwbVar2.S0;
                                        if (kwbVar != null) {
                                            kwbVar.f();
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
