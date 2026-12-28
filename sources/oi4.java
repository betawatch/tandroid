// default package

import org.telegram.messenger.beta.R;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class oi4 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ej4 b;

    public /* synthetic */ oi4(ej4 ej4Var, byte b) {
        this.a = b;
        this.b = ej4Var;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, final TLRPC.TL_error tL_error) {
        byte b = this.a;
        final ej4 ej4Var = this.b;
        switch (b) {
            case 0:
                final byte b2 = 0;
                nm.h3(new Runnable() { // from class: pi4
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b3 = b2;
                        TLRPC.TL_error tL_error2 = tL_error;
                        ej4 ej4Var2 = ej4Var;
                        switch (b3) {
                            case 0:
                                ej4Var2.I = 0;
                                if (tL_error2 == null) {
                                    du2.v(null, 2131750665, u41.b0(ej4Var2), R.raw.contact_check, 36);
                                    break;
                                }
                                break;
                            default:
                                ej4Var2.o0(tL_error2);
                                break;
                        }
                    }
                });
                break;
            default:
                ej4Var.getClass();
                final byte b3 = 1;
                nm.h3(new Runnable() { // from class: pi4
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b32 = b3;
                        TLRPC.TL_error tL_error2 = tL_error;
                        ej4 ej4Var2 = ej4Var;
                        switch (b32) {
                            case 0:
                                ej4Var2.I = 0;
                                if (tL_error2 == null) {
                                    du2.v(null, 2131750665, u41.b0(ej4Var2), R.raw.contact_check, 36);
                                    break;
                                }
                                break;
                            default:
                                ej4Var2.o0(tL_error2);
                                break;
                        }
                    }
                });
                break;
        }
    }
}
