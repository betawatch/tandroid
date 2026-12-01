// default package

import org.telegram.messenger.beta.R;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class tf4 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ig4 b;

    public /* synthetic */ tf4(ig4 ig4Var, byte b) {
        this.a = b;
        this.b = ig4Var;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, final TLRPC.TL_error tL_error) {
        byte b = this.a;
        final ig4 ig4Var = this.b;
        switch (b) {
            case 0:
                final byte b2 = 0;
                gl.d3(new Runnable() { // from class: uf4
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b3 = b2;
                        TLRPC.TL_error tL_error2 = tL_error;
                        ig4 ig4Var2 = ig4Var;
                        switch (b3) {
                            case 0:
                                ig4Var2.F = 0;
                                if (tL_error2 == null) {
                                    et2.u(null, 2131750699, p31.b0(ig4Var2), R.raw.contact_check, 36);
                                    break;
                                }
                                break;
                            default:
                                ig4Var2.f0(tL_error2);
                                break;
                        }
                    }
                });
                break;
            default:
                ig4Var.getClass();
                final byte b3 = 1;
                gl.d3(new Runnable() { // from class: uf4
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b32 = b3;
                        TLRPC.TL_error tL_error2 = tL_error;
                        ig4 ig4Var2 = ig4Var;
                        switch (b32) {
                            case 0:
                                ig4Var2.F = 0;
                                if (tL_error2 == null) {
                                    et2.u(null, 2131750699, p31.b0(ig4Var2), R.raw.contact_check, 36);
                                    break;
                                }
                                break;
                            default:
                                ig4Var2.f0(tL_error2);
                                break;
                        }
                    }
                });
                break;
        }
    }
}
