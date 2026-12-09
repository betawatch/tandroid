// default package

import org.telegram.messenger.beta.R;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class gh4 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ vh4 b;

    public /* synthetic */ gh4(vh4 vh4Var, byte b) {
        this.a = b;
        this.b = vh4Var;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, final TLRPC.TL_error tL_error) {
        byte b = this.a;
        final vh4 vh4Var = this.b;
        switch (b) {
            case 0:
                final byte b2 = 0;
                bm.f3(new Runnable() { // from class: hh4
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b3 = b2;
                        TLRPC.TL_error tL_error2 = tL_error;
                        vh4 vh4Var2 = vh4Var;
                        switch (b3) {
                            case 0:
                                vh4Var2.F = 0;
                                if (tL_error2 == null) {
                                    lu2.u(null, 2131750700, m41.b0(vh4Var2), R.raw.contact_check, 36);
                                    break;
                                }
                                break;
                            default:
                                vh4Var2.g0(tL_error2);
                                break;
                        }
                    }
                });
                break;
            default:
                vh4Var.getClass();
                final byte b3 = 1;
                bm.f3(new Runnable() { // from class: hh4
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b32 = b3;
                        TLRPC.TL_error tL_error2 = tL_error;
                        vh4 vh4Var2 = vh4Var;
                        switch (b32) {
                            case 0:
                                vh4Var2.F = 0;
                                if (tL_error2 == null) {
                                    lu2.u(null, 2131750700, m41.b0(vh4Var2), R.raw.contact_check, 36);
                                    break;
                                }
                                break;
                            default:
                                vh4Var2.g0(tL_error2);
                                break;
                        }
                    }
                });
                break;
        }
    }
}
