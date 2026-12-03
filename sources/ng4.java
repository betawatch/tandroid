// default package

import org.telegram.messenger.beta.R;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ng4 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ch4 b;

    public /* synthetic */ ng4(ch4 ch4Var, byte b) {
        this.a = b;
        this.b = ch4Var;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, final TLRPC.TL_error tL_error) {
        byte b = this.a;
        final ch4 ch4Var = this.b;
        switch (b) {
            case 0:
                final byte b2 = 0;
                ol.d3(new Runnable() { // from class: og4
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b3 = b2;
                        TLRPC.TL_error tL_error2 = tL_error;
                        ch4 ch4Var2 = ch4Var;
                        switch (b3) {
                            case 0:
                                ch4Var2.F = 0;
                                if (tL_error2 == null) {
                                    wt2.v(null, 2131750699, b41.b0(ch4Var2), R.raw.contact_check, 36);
                                    break;
                                }
                                break;
                            default:
                                ch4Var2.g0(tL_error2);
                                break;
                        }
                    }
                });
                break;
            default:
                ch4Var.getClass();
                final byte b3 = 1;
                ol.d3(new Runnable() { // from class: og4
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b32 = b3;
                        TLRPC.TL_error tL_error2 = tL_error;
                        ch4 ch4Var2 = ch4Var;
                        switch (b32) {
                            case 0:
                                ch4Var2.F = 0;
                                if (tL_error2 == null) {
                                    wt2.v(null, 2131750699, b41.b0(ch4Var2), R.raw.contact_check, 36);
                                    break;
                                }
                                break;
                            default:
                                ch4Var2.g0(tL_error2);
                                break;
                        }
                    }
                });
                break;
        }
    }
}
