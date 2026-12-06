// default package

import org.telegram.messenger.beta.R;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class ch4 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ rh4 b;

    public /* synthetic */ ch4(rh4 rh4Var, byte b) {
        this.a = b;
        this.b = rh4Var;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, final TLRPC.TL_error tL_error) {
        byte b = this.a;
        final rh4 rh4Var = this.b;
        switch (b) {
            case 0:
                final byte b2 = 0;
                ul.e3(new Runnable() { // from class: dh4
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b3 = b2;
                        TLRPC.TL_error tL_error2 = tL_error;
                        rh4 rh4Var2 = rh4Var;
                        switch (b3) {
                            case 0:
                                rh4Var2.F = 0;
                                if (tL_error2 == null) {
                                    gu2.u(null, 2131750700, h41.b0(rh4Var2), R.raw.contact_check, 36);
                                    break;
                                }
                                break;
                            default:
                                rh4Var2.g0(tL_error2);
                                break;
                        }
                    }
                });
                break;
            default:
                rh4Var.getClass();
                final byte b3 = 1;
                ul.e3(new Runnable() { // from class: dh4
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b32 = b3;
                        TLRPC.TL_error tL_error2 = tL_error;
                        rh4 rh4Var2 = rh4Var;
                        switch (b32) {
                            case 0:
                                rh4Var2.F = 0;
                                if (tL_error2 == null) {
                                    gu2.u(null, 2131750700, h41.b0(rh4Var2), R.raw.contact_check, 36);
                                    break;
                                }
                                break;
                            default:
                                rh4Var2.g0(tL_error2);
                                break;
                        }
                    }
                });
                break;
        }
    }
}
