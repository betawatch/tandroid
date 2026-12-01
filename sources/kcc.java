// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class kcc implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ scc b;

    public /* synthetic */ kcc(scc sccVar, byte b) {
        this.a = b;
        this.b = sccVar;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(final TLObject tLObject, final TLRPC.TL_error tL_error) {
        byte b = this.a;
        final byte b2 = 0;
        final byte b3 = 1;
        final scc sccVar = this.b;
        switch (b) {
            case 0:
                gl.d3(new Runnable() { // from class: mcc
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b4 = b2;
                        TLObject tLObject2 = tLObject;
                        TLRPC.TL_error tL_error2 = tL_error;
                        scc sccVar2 = sccVar;
                        switch (b4) {
                            case 0:
                                sccVar2.o0(tLObject2, tL_error2);
                                break;
                            default:
                                sccVar2.p0(tLObject2, tL_error2);
                                break;
                        }
                    }
                });
                break;
            case 1:
                gl.d3(new ncc(sccVar, tL_error, b2));
                break;
            case 2:
                gl.d3(new ncc(sccVar, tL_error, b3));
                break;
            case 3:
                gl.d3(new ncc(sccVar, tL_error, (byte) 2));
                break;
            default:
                sccVar.getClass();
                gl.d3(new Runnable() { // from class: mcc
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b4 = b3;
                        TLObject tLObject2 = tLObject;
                        TLRPC.TL_error tL_error2 = tL_error;
                        scc sccVar2 = sccVar;
                        switch (b4) {
                            case 0:
                                sccVar2.o0(tLObject2, tL_error2);
                                break;
                            default:
                                sccVar2.p0(tLObject2, tL_error2);
                                break;
                        }
                    }
                });
                break;
        }
    }
}
