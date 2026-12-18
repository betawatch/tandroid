// default package

import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.SessionsActivity;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class tra implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ SessionsActivity b;

    public /* synthetic */ tra(SessionsActivity sessionsActivity, byte b) {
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
                cm.f3(new cla(sessionsActivity, (byte) 8));
                break;
            case 1:
                final byte b3 = 1;
                cm.f3(new Runnable() { // from class: vra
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
                                        xv2.v(null, 2131754270, d51.b0(sessionsActivity2), R.raw.contact_check, 36);
                                    } else {
                                        xv2.v(null, 2131743401, d51.b0(sessionsActivity2), R.raw.error, 36);
                                    }
                                    sessionsActivity2.w0(false);
                                    break;
                                }
                                break;
                            case 1:
                                if (sessionsActivity2.getParentActivity() != null && tL_error2 == null && (tLObject2 instanceof TLRPC.TL_boolTrue)) {
                                    xv2.v(null, 2131754275, d51.b0(sessionsActivity2), R.raw.contact_check, 36);
                                    sessionsActivity2.w0(false);
                                    break;
                                }
                                break;
                            default:
                                if (sessionsActivity2.getParentActivity() != null && tL_error2 == null && (tLObject2 instanceof TLRPC.TL_boolTrue)) {
                                    xv2.v(null, 2131754275, d51.b0(sessionsActivity2), R.raw.contact_check, 36);
                                    sessionsActivity2.w0(false);
                                    break;
                                }
                                break;
                        }
                    }
                });
                for (int i = 0; i < 4; i++) {
                    ztc h = ztc.h(i);
                    if (h.o()) {
                        h.d = false;
                        h.u(false);
                        ep7.s1(i).l4(hwa.e, hwa.f);
                        ConnectionsManager.getInstance(i).setUserId(h.e());
                    }
                }
                break;
            case 2:
                final byte b4 = 2;
                cm.f3(new Runnable() { // from class: vra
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
                                        xv2.v(null, 2131754270, d51.b0(sessionsActivity2), R.raw.contact_check, 36);
                                    } else {
                                        xv2.v(null, 2131743401, d51.b0(sessionsActivity2), R.raw.error, 36);
                                    }
                                    sessionsActivity2.w0(false);
                                    break;
                                }
                                break;
                            case 1:
                                if (sessionsActivity2.getParentActivity() != null && tL_error2 == null && (tLObject2 instanceof TLRPC.TL_boolTrue)) {
                                    xv2.v(null, 2131754275, d51.b0(sessionsActivity2), R.raw.contact_check, 36);
                                    sessionsActivity2.w0(false);
                                    break;
                                }
                                break;
                            default:
                                if (sessionsActivity2.getParentActivity() != null && tL_error2 == null && (tLObject2 instanceof TLRPC.TL_boolTrue)) {
                                    xv2.v(null, 2131754275, d51.b0(sessionsActivity2), R.raw.contact_check, 36);
                                    sessionsActivity2.w0(false);
                                    break;
                                }
                                break;
                        }
                    }
                });
                for (int i2 = 0; i2 < 4; i2++) {
                    ztc h2 = ztc.h(i2);
                    if (h2.o()) {
                        h2.d = false;
                        h2.u(false);
                        ep7.s1(i2).l4(hwa.e, hwa.f);
                        ConnectionsManager.getInstance(i2).setUserId(h2.e());
                    }
                }
                break;
            default:
                cm.f3(new Runnable() { // from class: vra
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
                                        xv2.v(null, 2131754270, d51.b0(sessionsActivity2), R.raw.contact_check, 36);
                                    } else {
                                        xv2.v(null, 2131743401, d51.b0(sessionsActivity2), R.raw.error, 36);
                                    }
                                    sessionsActivity2.w0(false);
                                    break;
                                }
                                break;
                            case 1:
                                if (sessionsActivity2.getParentActivity() != null && tL_error2 == null && (tLObject2 instanceof TLRPC.TL_boolTrue)) {
                                    xv2.v(null, 2131754275, d51.b0(sessionsActivity2), R.raw.contact_check, 36);
                                    sessionsActivity2.w0(false);
                                    break;
                                }
                                break;
                            default:
                                if (sessionsActivity2.getParentActivity() != null && tL_error2 == null && (tLObject2 instanceof TLRPC.TL_boolTrue)) {
                                    xv2.v(null, 2131754275, d51.b0(sessionsActivity2), R.raw.contact_check, 36);
                                    sessionsActivity2.w0(false);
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
