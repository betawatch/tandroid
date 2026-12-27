// default package

import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.SessionsActivity;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class cta implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ SessionsActivity b;

    public /* synthetic */ cta(SessionsActivity sessionsActivity, byte b) {
        this.a = b;
        this.b = sessionsActivity;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(final TLObject tLObject, final TLRPC.TL_error tL_error) {
        byte b = this.a;
        final byte b2 = 0;
        final SessionsActivity sessionsActivity = this.b;
        switch (b) {
            case 0:
                an.h3(new yja(sessionsActivity, (byte) 12));
                break;
            case 1:
                final byte b3 = 1;
                an.h3(new Runnable() { // from class: eta
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b4 = b3;
                        TLObject tLObject2 = tLObject;
                        TLRPC.TL_error tL_error2 = tL_error;
                        SessionsActivity sessionsActivity2 = sessionsActivity;
                        switch (b4) {
                            case 0:
                                if (sessionsActivity2.getParentActivity() != null) {
                                    if (tL_error2 == null && (tLObject2 instanceof TLRPC.TL_boolTrue)) {
                                        sw2.v(null, 2131754238, x51.b0(sessionsActivity2), R.raw.contact_check, 36);
                                    } else {
                                        sw2.v(null, 2131743328, x51.b0(sessionsActivity2), R.raw.error, 36);
                                    }
                                    sessionsActivity2.x0(false);
                                    break;
                                }
                                break;
                            case 1:
                                if (sessionsActivity2.getParentActivity() != null && tL_error2 == null && (tLObject2 instanceof TLRPC.TL_boolTrue)) {
                                    sw2.v(null, 2131754243, x51.b0(sessionsActivity2), R.raw.contact_check, 36);
                                    sessionsActivity2.x0(false);
                                    break;
                                }
                                break;
                            default:
                                if (sessionsActivity2.getParentActivity() != null && tL_error2 == null && (tLObject2 instanceof TLRPC.TL_boolTrue)) {
                                    sw2.v(null, 2131754243, x51.b0(sessionsActivity2), R.raw.contact_check, 36);
                                    sessionsActivity2.x0(false);
                                    break;
                                }
                                break;
                        }
                    }
                });
                for (int i = 0; i < 4; i++) {
                    mfe h = mfe.h(i);
                    if (h.o()) {
                        h.d = false;
                        h.u(false);
                        kq7.w1(i).r4(pxa.e, pxa.f);
                        ConnectionsManager.getInstance(i).setUserId(h.e());
                    }
                }
                break;
            case 2:
                final byte b4 = 2;
                an.h3(new Runnable() { // from class: eta
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b42 = b4;
                        TLObject tLObject2 = tLObject;
                        TLRPC.TL_error tL_error2 = tL_error;
                        SessionsActivity sessionsActivity2 = sessionsActivity;
                        switch (b42) {
                            case 0:
                                if (sessionsActivity2.getParentActivity() != null) {
                                    if (tL_error2 == null && (tLObject2 instanceof TLRPC.TL_boolTrue)) {
                                        sw2.v(null, 2131754238, x51.b0(sessionsActivity2), R.raw.contact_check, 36);
                                    } else {
                                        sw2.v(null, 2131743328, x51.b0(sessionsActivity2), R.raw.error, 36);
                                    }
                                    sessionsActivity2.x0(false);
                                    break;
                                }
                                break;
                            case 1:
                                if (sessionsActivity2.getParentActivity() != null && tL_error2 == null && (tLObject2 instanceof TLRPC.TL_boolTrue)) {
                                    sw2.v(null, 2131754243, x51.b0(sessionsActivity2), R.raw.contact_check, 36);
                                    sessionsActivity2.x0(false);
                                    break;
                                }
                                break;
                            default:
                                if (sessionsActivity2.getParentActivity() != null && tL_error2 == null && (tLObject2 instanceof TLRPC.TL_boolTrue)) {
                                    sw2.v(null, 2131754243, x51.b0(sessionsActivity2), R.raw.contact_check, 36);
                                    sessionsActivity2.x0(false);
                                    break;
                                }
                                break;
                        }
                    }
                });
                for (int i2 = 0; i2 < 4; i2++) {
                    mfe h2 = mfe.h(i2);
                    if (h2.o()) {
                        h2.d = false;
                        h2.u(false);
                        kq7.w1(i2).r4(pxa.e, pxa.f);
                        ConnectionsManager.getInstance(i2).setUserId(h2.e());
                    }
                }
                break;
            default:
                an.h3(new Runnable() { // from class: eta
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b42 = b2;
                        TLObject tLObject2 = tLObject;
                        TLRPC.TL_error tL_error2 = tL_error;
                        SessionsActivity sessionsActivity2 = sessionsActivity;
                        switch (b42) {
                            case 0:
                                if (sessionsActivity2.getParentActivity() != null) {
                                    if (tL_error2 == null && (tLObject2 instanceof TLRPC.TL_boolTrue)) {
                                        sw2.v(null, 2131754238, x51.b0(sessionsActivity2), R.raw.contact_check, 36);
                                    } else {
                                        sw2.v(null, 2131743328, x51.b0(sessionsActivity2), R.raw.error, 36);
                                    }
                                    sessionsActivity2.x0(false);
                                    break;
                                }
                                break;
                            case 1:
                                if (sessionsActivity2.getParentActivity() != null && tL_error2 == null && (tLObject2 instanceof TLRPC.TL_boolTrue)) {
                                    sw2.v(null, 2131754243, x51.b0(sessionsActivity2), R.raw.contact_check, 36);
                                    sessionsActivity2.x0(false);
                                    break;
                                }
                                break;
                            default:
                                if (sessionsActivity2.getParentActivity() != null && tL_error2 == null && (tLObject2 instanceof TLRPC.TL_boolTrue)) {
                                    sw2.v(null, 2131754243, x51.b0(sessionsActivity2), R.raw.contact_check, 36);
                                    sessionsActivity2.x0(false);
                                    break;
                                }
                                break;
                        }
                    }
                });
                break;
        }
    }
}
