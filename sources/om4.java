// default package

import org.telegram.messenger.beta.R;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class om4 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ dn4 b;

    public /* synthetic */ om4(dn4 dn4Var, byte b) {
        this.a = b;
        this.b = dn4Var;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, final TLRPC.TL_error tL_error) {
        byte b = this.a;
        final dn4 dn4Var = this.b;
        switch (b) {
            case 0:
                final byte b2 = 0;
                cn.g3(new Runnable() { // from class: pm4
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b3 = b2;
                        TLRPC.TL_error tL_error2 = tL_error;
                        dn4 dn4Var2 = dn4Var;
                        switch (b3) {
                            case 0:
                                dn4Var2.I = 0;
                                if (tL_error2 == null) {
                                    ax2.v(null, 2131750665, d61.b0(dn4Var2), R.raw.contact_check, 36);
                                    break;
                                }
                                break;
                            default:
                                dn4Var2.n0(tL_error2);
                                break;
                        }
                    }
                });
                break;
            default:
                dn4Var.getClass();
                final byte b3 = 1;
                cn.g3(new Runnable() { // from class: pm4
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b32 = b3;
                        TLRPC.TL_error tL_error2 = tL_error;
                        dn4 dn4Var2 = dn4Var;
                        switch (b32) {
                            case 0:
                                dn4Var2.I = 0;
                                if (tL_error2 == null) {
                                    ax2.v(null, 2131750665, d61.b0(dn4Var2), R.raw.contact_check, 36);
                                    break;
                                }
                                break;
                            default:
                                dn4Var2.n0(tL_error2);
                                break;
                        }
                    }
                });
                break;
        }
    }
}
