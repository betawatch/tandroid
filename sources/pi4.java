// default package

import org.telegram.messenger.beta.R;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class pi4 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ fj4 b;

    public /* synthetic */ pi4(fj4 fj4Var, byte b) {
        this.a = b;
        this.b = fj4Var;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, final TLRPC.TL_error tL_error) {
        byte b = this.a;
        final fj4 fj4Var = this.b;
        switch (b) {
            case 0:
                final byte b2 = 0;
                nm.h3(new Runnable() { // from class: qi4
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b3 = b2;
                        TLRPC.TL_error tL_error2 = tL_error;
                        fj4 fj4Var2 = fj4Var;
                        switch (b3) {
                            case 0:
                                fj4Var2.I = 0;
                                if (tL_error2 == null) {
                                    eu2.v(null, 2131750665, v41.b0(fj4Var2), R.raw.contact_check, 36);
                                    break;
                                }
                                break;
                            default:
                                fj4Var2.o0(tL_error2);
                                break;
                        }
                    }
                });
                break;
            default:
                fj4Var.getClass();
                final byte b3 = 1;
                nm.h3(new Runnable() { // from class: qi4
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b32 = b3;
                        TLRPC.TL_error tL_error2 = tL_error;
                        fj4 fj4Var2 = fj4Var;
                        switch (b32) {
                            case 0:
                                fj4Var2.I = 0;
                                if (tL_error2 == null) {
                                    eu2.v(null, 2131750665, v41.b0(fj4Var2), R.raw.contact_check, 36);
                                    break;
                                }
                                break;
                            default:
                                fj4Var2.o0(tL_error2);
                                break;
                        }
                    }
                });
                break;
        }
    }
}
