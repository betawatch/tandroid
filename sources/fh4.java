// default package

import org.telegram.messenger.beta.R;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class fh4 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ uh4 b;

    public /* synthetic */ fh4(uh4 uh4Var, byte b) {
        this.a = b;
        this.b = uh4Var;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, final TLRPC.TL_error tL_error) {
        byte b = this.a;
        final uh4 uh4Var = this.b;
        switch (b) {
            case 0:
                final byte b2 = 0;
                am.f3(new Runnable() { // from class: gh4
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b3 = b2;
                        TLRPC.TL_error tL_error2 = tL_error;
                        uh4 uh4Var2 = uh4Var;
                        switch (b3) {
                            case 0:
                                uh4Var2.F = 0;
                                if (tL_error2 == null) {
                                    ku2.u(null, 2131750701, m41.b0(uh4Var2), R.raw.contact_check, 36);
                                    break;
                                }
                                break;
                            default:
                                uh4Var2.h0(tL_error2);
                                break;
                        }
                    }
                });
                break;
            default:
                uh4Var.getClass();
                final byte b3 = 1;
                am.f3(new Runnable() { // from class: gh4
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b32 = b3;
                        TLRPC.TL_error tL_error2 = tL_error;
                        uh4 uh4Var2 = uh4Var;
                        switch (b32) {
                            case 0:
                                uh4Var2.F = 0;
                                if (tL_error2 == null) {
                                    ku2.u(null, 2131750701, m41.b0(uh4Var2), R.raw.contact_check, 36);
                                    break;
                                }
                                break;
                            default:
                                uh4Var2.h0(tL_error2);
                                break;
                        }
                    }
                });
                break;
        }
    }
}
