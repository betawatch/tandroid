// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class mub implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ svb b;

    public /* synthetic */ mub(svb svbVar, byte b) {
        this.a = b;
        this.b = svbVar;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(final TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        final svb svbVar = this.b;
        switch (b) {
            case 0:
                svbVar.getClass();
                final byte b2 = 1;
                gl.d3(new Runnable() { // from class: lub
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b3 = b2;
                        TLObject tLObject2 = tLObject;
                        svb svbVar2 = svbVar;
                        switch (b3) {
                            case 0:
                                svbVar2.Z0(tLObject2);
                                break;
                            default:
                                svbVar2.getClass();
                                if (tLObject2 instanceof TLRPC.TL_wallPaper) {
                                    TLRPC.TL_wallPaper tL_wallPaper = (TLRPC.TL_wallPaper) tLObject2;
                                    if (tL_wallPaper.pattern) {
                                        svbVar2.Y0 = tL_wallPaper;
                                        svbVar2.f1(false);
                                        svbVar2.n1();
                                        svbVar2.W0.add(0, svbVar2.Y0);
                                        qvb qvbVar = svbVar2.S0;
                                        if (qvbVar != null) {
                                            qvbVar.f();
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
                gl.d3(new Runnable() { // from class: lub
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b32 = b3;
                        TLObject tLObject2 = tLObject;
                        svb svbVar2 = svbVar;
                        switch (b32) {
                            case 0:
                                svbVar2.Z0(tLObject2);
                                break;
                            default:
                                svbVar2.getClass();
                                if (tLObject2 instanceof TLRPC.TL_wallPaper) {
                                    TLRPC.TL_wallPaper tL_wallPaper = (TLRPC.TL_wallPaper) tLObject2;
                                    if (tL_wallPaper.pattern) {
                                        svbVar2.Y0 = tL_wallPaper;
                                        svbVar2.f1(false);
                                        svbVar2.n1();
                                        svbVar2.W0.add(0, svbVar2.Y0);
                                        qvb qvbVar = svbVar2.S0;
                                        if (qvbVar != null) {
                                            qvbVar.f();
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
