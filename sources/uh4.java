// default package

import org.telegram.messenger.beta.R;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class uh4 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ji4 b;

    public /* synthetic */ uh4(ji4 ji4Var, byte b) {
        this.a = b;
        this.b = ji4Var;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, final TLRPC.TL_error tL_error) {
        byte b = this.a;
        final ji4 ji4Var = this.b;
        switch (b) {
            case 0:
                final byte b2 = 0;
                bm.f3(new Runnable() { // from class: vh4
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b3 = b2;
                        TLRPC.TL_error tL_error2 = tL_error;
                        ji4 ji4Var2 = ji4Var;
                        switch (b3) {
                            case 0:
                                ji4Var2.F = 0;
                                if (tL_error2 == null) {
                                    zu2.u(null, 2131750701, m41.b0(ji4Var2), R.raw.contact_check, 36);
                                    break;
                                }
                                break;
                            default:
                                ji4Var2.h0(tL_error2);
                                break;
                        }
                    }
                });
                break;
            default:
                ji4Var.getClass();
                final byte b3 = 1;
                bm.f3(new Runnable() { // from class: vh4
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b32 = b3;
                        TLRPC.TL_error tL_error2 = tL_error;
                        ji4 ji4Var2 = ji4Var;
                        switch (b32) {
                            case 0:
                                ji4Var2.F = 0;
                                if (tL_error2 == null) {
                                    zu2.u(null, 2131750701, m41.b0(ji4Var2), R.raw.contact_check, 36);
                                    break;
                                }
                                break;
                            default:
                                ji4Var2.h0(tL_error2);
                                break;
                        }
                    }
                });
                break;
        }
    }
}
