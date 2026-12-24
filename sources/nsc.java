// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class nsc implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ usc b;

    public /* synthetic */ nsc(usc uscVar, byte b) {
        this.a = b;
        this.b = uscVar;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(final TLObject tLObject, final TLRPC.TL_error tL_error) {
        byte b = this.a;
        final byte b2 = 0;
        final byte b3 = 1;
        final usc uscVar = this.b;
        switch (b) {
            case 0:
                cn.g3(new Runnable() { // from class: qsc
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b4 = b2;
                        TLObject tLObject2 = tLObject;
                        TLRPC.TL_error tL_error2 = tL_error;
                        usc uscVar2 = uscVar;
                        switch (b4) {
                            case 0:
                                uscVar2.q0(tLObject2, tL_error2);
                                break;
                            default:
                                uscVar2.r0(tLObject2, tL_error2);
                                break;
                        }
                    }
                });
                break;
            case 1:
                cn.g3(new psc(uscVar, tL_error, b3));
                break;
            case 2:
                cn.g3(new psc(uscVar, tL_error, b2));
                break;
            case 3:
                cn.g3(new psc(uscVar, tL_error, (byte) 3));
                break;
            default:
                uscVar.getClass();
                cn.g3(new Runnable() { // from class: qsc
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b4 = b3;
                        TLObject tLObject2 = tLObject;
                        TLRPC.TL_error tL_error2 = tL_error;
                        usc uscVar2 = uscVar;
                        switch (b4) {
                            case 0:
                                uscVar2.q0(tLObject2, tL_error2);
                                break;
                            default:
                                uscVar2.r0(tLObject2, tL_error2);
                                break;
                        }
                    }
                });
                break;
        }
    }
}
