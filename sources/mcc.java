// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final /* synthetic */ class mcc implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ucc b;

    public /* synthetic */ mcc(ucc uccVar, byte b) {
        this.a = b;
        this.b = uccVar;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(final TLObject tLObject, final TLRPC.TL_error tL_error) {
        byte b = this.a;
        final byte b2 = 0;
        final byte b3 = 1;
        final ucc uccVar = this.b;
        switch (b) {
            case 0:
                gl.d3(new Runnable() { // from class: occ
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b4 = b2;
                        TLObject tLObject2 = tLObject;
                        TLRPC.TL_error tL_error2 = tL_error;
                        ucc uccVar2 = uccVar;
                        switch (b4) {
                            case 0:
                                uccVar2.p0(tLObject2, tL_error2);
                                break;
                            default:
                                uccVar2.q0(tLObject2, tL_error2);
                                break;
                        }
                    }
                });
                break;
            case 1:
                gl.d3(new pcc(uccVar, tL_error, b2));
                break;
            case 2:
                gl.d3(new pcc(uccVar, tL_error, b3));
                break;
            case 3:
                gl.d3(new pcc(uccVar, tL_error, (byte) 2));
                break;
            default:
                uccVar.getClass();
                gl.d3(new Runnable() { // from class: occ
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b4 = b3;
                        TLObject tLObject2 = tLObject;
                        TLRPC.TL_error tL_error2 = tL_error;
                        ucc uccVar2 = uccVar;
                        switch (b4) {
                            case 0:
                                uccVar2.p0(tLObject2, tL_error2);
                                break;
                            default:
                                uccVar2.q0(tLObject2, tL_error2);
                                break;
                        }
                    }
                });
                break;
        }
    }
}
