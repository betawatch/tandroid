// default package

import org.telegram.messenger.beta.R;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class kl4 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ zl4 b;

    public /* synthetic */ kl4(zl4 zl4Var, byte b) {
        this.a = b;
        this.b = zl4Var;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, final TLRPC.TL_error tL_error) {
        byte b = this.a;
        final zl4 zl4Var = this.b;
        switch (b) {
            case 0:
                final byte b2 = 0;
                cm.f3(new Runnable() { // from class: ll4
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b3 = b2;
                        TLRPC.TL_error tL_error2 = tL_error;
                        zl4 zl4Var2 = zl4Var;
                        switch (b3) {
                            case 0:
                                zl4Var2.I = 0;
                                if (tL_error2 == null) {
                                    xv2.v(null, 2131750701, d51.b0(zl4Var2), R.raw.contact_check, 36);
                                    break;
                                }
                                break;
                            default:
                                zl4Var2.n0(tL_error2);
                                break;
                        }
                    }
                });
                break;
            default:
                zl4Var.getClass();
                final byte b3 = 1;
                cm.f3(new Runnable() { // from class: ll4
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b32 = b3;
                        TLRPC.TL_error tL_error2 = tL_error;
                        zl4 zl4Var2 = zl4Var;
                        switch (b32) {
                            case 0:
                                zl4Var2.I = 0;
                                if (tL_error2 == null) {
                                    xv2.v(null, 2131750701, d51.b0(zl4Var2), R.raw.contact_check, 36);
                                    break;
                                }
                                break;
                            default:
                                zl4Var2.n0(tL_error2);
                                break;
                        }
                    }
                });
                break;
        }
    }
}
