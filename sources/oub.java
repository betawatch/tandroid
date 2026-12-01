// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final /* synthetic */ class oub implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ uvb b;

    public /* synthetic */ oub(uvb uvbVar, byte b) {
        this.a = b;
        this.b = uvbVar;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(final TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        final uvb uvbVar = this.b;
        switch (b) {
            case 0:
                uvbVar.getClass();
                final byte b2 = 1;
                gl.d3(new Runnable() { // from class: nub
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b3 = b2;
                        TLObject tLObject2 = tLObject;
                        uvb uvbVar2 = uvbVar;
                        switch (b3) {
                            case 0:
                                uvbVar2.a1(tLObject2);
                                break;
                            default:
                                uvbVar2.getClass();
                                if (tLObject2 instanceof TLRPC.TL_wallPaper) {
                                    TLRPC.TL_wallPaper tL_wallPaper = (TLRPC.TL_wallPaper) tLObject2;
                                    if (tL_wallPaper.pattern) {
                                        uvbVar2.Y0 = tL_wallPaper;
                                        uvbVar2.g1(false);
                                        uvbVar2.o1();
                                        uvbVar2.W0.add(0, uvbVar2.Y0);
                                        svb svbVar = uvbVar2.S0;
                                        if (svbVar != null) {
                                            svbVar.f();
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
                gl.d3(new Runnable() { // from class: nub
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b32 = b3;
                        TLObject tLObject2 = tLObject;
                        uvb uvbVar2 = uvbVar;
                        switch (b32) {
                            case 0:
                                uvbVar2.a1(tLObject2);
                                break;
                            default:
                                uvbVar2.getClass();
                                if (tLObject2 instanceof TLRPC.TL_wallPaper) {
                                    TLRPC.TL_wallPaper tL_wallPaper = (TLRPC.TL_wallPaper) tLObject2;
                                    if (tL_wallPaper.pattern) {
                                        uvbVar2.Y0 = tL_wallPaper;
                                        uvbVar2.g1(false);
                                        uvbVar2.o1();
                                        uvbVar2.W0.add(0, uvbVar2.Y0);
                                        svb svbVar = uvbVar2.S0;
                                        if (svbVar != null) {
                                            svbVar.f();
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
