// default package

import org.telegram.messenger.beta.R;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class mm4 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ bn4 b;

    public /* synthetic */ mm4(bn4 bn4Var, byte b) {
        this.a = b;
        this.b = bn4Var;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, final TLRPC.TL_error tL_error) {
        byte b = this.a;
        final bn4 bn4Var = this.b;
        switch (b) {
            case 0:
                final byte b2 = 0;
                cn.g3(new Runnable() { // from class: nm4
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b3 = b2;
                        TLRPC.TL_error tL_error2 = tL_error;
                        bn4 bn4Var2 = bn4Var;
                        switch (b3) {
                            case 0:
                                bn4Var2.I = 0;
                                if (tL_error2 == null) {
                                    yw2.v(null, 2131750665, b61.b0(bn4Var2), R.raw.contact_check, 36);
                                    break;
                                }
                                break;
                            default:
                                bn4Var2.n0(tL_error2);
                                break;
                        }
                    }
                });
                break;
            default:
                bn4Var.getClass();
                final byte b3 = 1;
                cn.g3(new Runnable() { // from class: nm4
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b32 = b3;
                        TLRPC.TL_error tL_error2 = tL_error;
                        bn4 bn4Var2 = bn4Var;
                        switch (b32) {
                            case 0:
                                bn4Var2.I = 0;
                                if (tL_error2 == null) {
                                    yw2.v(null, 2131750665, b61.b0(bn4Var2), R.raw.contact_check, 36);
                                    break;
                                }
                                break;
                            default:
                                bn4Var2.n0(tL_error2);
                                break;
                        }
                    }
                });
                break;
        }
    }
}
