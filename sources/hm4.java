// default package

import org.telegram.messenger.beta.R;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class hm4 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ wm4 b;

    public /* synthetic */ hm4(wm4 wm4Var, byte b) {
        this.a = b;
        this.b = wm4Var;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, final TLRPC.TL_error tL_error) {
        byte b = this.a;
        final wm4 wm4Var = this.b;
        switch (b) {
            case 0:
                final byte b2 = 0;
                an.h3(new Runnable() { // from class: im4
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b3 = b2;
                        TLRPC.TL_error tL_error2 = tL_error;
                        wm4 wm4Var2 = wm4Var;
                        switch (b3) {
                            case 0:
                                wm4Var2.I = 0;
                                if (tL_error2 == null) {
                                    sw2.v(null, 2131750665, x51.b0(wm4Var2), R.raw.contact_check, 36);
                                    break;
                                }
                                break;
                            default:
                                wm4Var2.o0(tL_error2);
                                break;
                        }
                    }
                });
                break;
            default:
                wm4Var.getClass();
                final byte b3 = 1;
                an.h3(new Runnable() { // from class: im4
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b32 = b3;
                        TLRPC.TL_error tL_error2 = tL_error;
                        wm4 wm4Var2 = wm4Var;
                        switch (b32) {
                            case 0:
                                wm4Var2.I = 0;
                                if (tL_error2 == null) {
                                    sw2.v(null, 2131750665, x51.b0(wm4Var2), R.raw.contact_check, 36);
                                    break;
                                }
                                break;
                            default:
                                wm4Var2.o0(tL_error2);
                                break;
                        }
                    }
                });
                break;
        }
    }
}
