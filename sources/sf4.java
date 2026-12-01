// default package

import org.telegram.messenger.beta.R;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final /* synthetic */ class sf4 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ hg4 b;

    public /* synthetic */ sf4(hg4 hg4Var, byte b) {
        this.a = b;
        this.b = hg4Var;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, final TLRPC.TL_error tL_error) {
        byte b = this.a;
        final hg4 hg4Var = this.b;
        switch (b) {
            case 0:
                final byte b2 = 0;
                gl.d3(new Runnable() { // from class: tf4
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b3 = b2;
                        TLRPC.TL_error tL_error2 = tL_error;
                        hg4 hg4Var2 = hg4Var;
                        switch (b3) {
                            case 0:
                                hg4Var2.F = 0;
                                if (tL_error2 == null) {
                                    et2.u(null, 2131750699, p31.b0(hg4Var2), R.raw.contact_check, 36);
                                    break;
                                }
                                break;
                            default:
                                hg4Var2.g0(tL_error2);
                                break;
                        }
                    }
                });
                break;
            default:
                hg4Var.getClass();
                final byte b3 = 1;
                gl.d3(new Runnable() { // from class: tf4
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b32 = b3;
                        TLRPC.TL_error tL_error2 = tL_error;
                        hg4 hg4Var2 = hg4Var;
                        switch (b32) {
                            case 0:
                                hg4Var2.F = 0;
                                if (tL_error2 == null) {
                                    et2.u(null, 2131750699, p31.b0(hg4Var2), R.raw.contact_check, 36);
                                    break;
                                }
                                break;
                            default:
                                hg4Var2.g0(tL_error2);
                                break;
                        }
                    }
                });
                break;
        }
    }
}
