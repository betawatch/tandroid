// default package

import org.telegram.messenger.beta.R;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final /* synthetic */ class og4 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ dh4 b;

    public /* synthetic */ og4(dh4 dh4Var, byte b) {
        this.a = b;
        this.b = dh4Var;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, final TLRPC.TL_error tL_error) {
        byte b = this.a;
        final dh4 dh4Var = this.b;
        switch (b) {
            case 0:
                final byte b2 = 0;
                ol.d3(new Runnable() { // from class: pg4
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b3 = b2;
                        TLRPC.TL_error tL_error2 = tL_error;
                        dh4 dh4Var2 = dh4Var;
                        switch (b3) {
                            case 0:
                                dh4Var2.F = 0;
                                if (tL_error2 == null) {
                                    wt2.v(null, 2131750699, b41.b0(dh4Var2), R.raw.contact_check, 36);
                                    break;
                                }
                                break;
                            default:
                                dh4Var2.g0(tL_error2);
                                break;
                        }
                    }
                });
                break;
            default:
                dh4Var.getClass();
                final byte b3 = 1;
                ol.d3(new Runnable() { // from class: pg4
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b32 = b3;
                        TLRPC.TL_error tL_error2 = tL_error;
                        dh4 dh4Var2 = dh4Var;
                        switch (b32) {
                            case 0:
                                dh4Var2.F = 0;
                                if (tL_error2 == null) {
                                    wt2.v(null, 2131750699, b41.b0(dh4Var2), R.raw.contact_check, 36);
                                    break;
                                }
                                break;
                            default:
                                dh4Var2.g0(tL_error2);
                                break;
                        }
                    }
                });
                break;
        }
    }
}
