// default package

import org.telegram.messenger.beta.R;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class re4 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ gf4 b;

    public /* synthetic */ re4(gf4 gf4Var, byte b) {
        this.a = b;
        this.b = gf4Var;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, final TLRPC.TL_error tL_error) {
        byte b = this.a;
        final gf4 gf4Var = this.b;
        switch (b) {
            case 0:
                final byte b2 = 0;
                gl.d3(new Runnable() { // from class: se4
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b3 = b2;
                        TLRPC.TL_error tL_error2 = tL_error;
                        gf4 gf4Var2 = gf4Var;
                        switch (b3) {
                            case 0:
                                gf4Var2.F = 0;
                                if (tL_error2 == null) {
                                    ks2.v(null, 2131750699, e31.b0(gf4Var2), R.raw.contact_check, 36);
                                    break;
                                }
                                break;
                            default:
                                gf4Var2.e0(tL_error2);
                                break;
                        }
                    }
                });
                break;
            default:
                gf4Var.getClass();
                final byte b3 = 1;
                gl.d3(new Runnable() { // from class: se4
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b32 = b3;
                        TLRPC.TL_error tL_error2 = tL_error;
                        gf4 gf4Var2 = gf4Var;
                        switch (b32) {
                            case 0:
                                gf4Var2.F = 0;
                                if (tL_error2 == null) {
                                    ks2.v(null, 2131750699, e31.b0(gf4Var2), R.raw.contact_check, 36);
                                    break;
                                }
                                break;
                            default:
                                gf4Var2.e0(tL_error2);
                                break;
                        }
                    }
                });
                break;
        }
    }
}
