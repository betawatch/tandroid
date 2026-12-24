// default package

import org.telegram.messenger.beta.R;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final /* synthetic */ class sh4 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ hi4 b;

    public /* synthetic */ sh4(hi4 hi4Var, byte b) {
        this.a = b;
        this.b = hi4Var;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, final TLRPC.TL_error tL_error) {
        byte b = this.a;
        final hi4 hi4Var = this.b;
        switch (b) {
            case 0:
                final byte b2 = 0;
                bm.g3(new Runnable() { // from class: th4
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b3 = b2;
                        TLRPC.TL_error tL_error2 = tL_error;
                        hi4 hi4Var2 = hi4Var;
                        switch (b3) {
                            case 0:
                                hi4Var2.F = 0;
                                if (tL_error2 == null) {
                                    xu2.u(null, 2131750698, j41.b0(hi4Var2), R.raw.contact_check, 36);
                                    break;
                                }
                                break;
                            default:
                                hi4Var2.g0(tL_error2);
                                break;
                        }
                    }
                });
                break;
            default:
                hi4Var.getClass();
                final byte b3 = 1;
                bm.g3(new Runnable() { // from class: th4
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b32 = b3;
                        TLRPC.TL_error tL_error2 = tL_error;
                        hi4 hi4Var2 = hi4Var;
                        switch (b32) {
                            case 0:
                                hi4Var2.F = 0;
                                if (tL_error2 == null) {
                                    xu2.u(null, 2131750698, j41.b0(hi4Var2), R.raw.contact_check, 36);
                                    break;
                                }
                                break;
                            default:
                                hi4Var2.g0(tL_error2);
                                break;
                        }
                    }
                });
                break;
        }
    }
}
