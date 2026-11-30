// default package

import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.SessionsActivity;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class hea implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ SessionsActivity b;

    public /* synthetic */ hea(SessionsActivity sessionsActivity, byte b) {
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
                hl.d3(new q0a(sessionsActivity, (byte) 18));
                break;
            case 1:
                final byte b3 = 1;
                hl.d3(new Runnable() { // from class: jea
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
                                        ls2.u(null, 2131754270, e31.b0(sessionsActivity2), R.raw.contact_check, 36);
                                    } else {
                                        ls2.u(null, 2131743526, e31.b0(sessionsActivity2), R.raw.error, 36);
                                    }
                                    sessionsActivity2.o0(false);
                                    break;
                                }
                                break;
                            case 1:
                                if (sessionsActivity2.getParentActivity() != null && tL_error2 == null && (tLObject2 instanceof TLRPC.TL_boolTrue)) {
                                    ls2.u(null, 2131754275, e31.b0(sessionsActivity2), R.raw.contact_check, 36);
                                    sessionsActivity2.o0(false);
                                    break;
                                }
                                break;
                            default:
                                if (sessionsActivity2.getParentActivity() != null && tL_error2 == null && (tLObject2 instanceof TLRPC.TL_boolTrue)) {
                                    ls2.u(null, 2131754275, e31.b0(sessionsActivity2), R.raw.contact_check, 36);
                                    sessionsActivity2.o0(false);
                                    break;
                                }
                                break;
                        }
                    }
                });
                for (int i = 0; i < 4; i++) {
                    wec h = wec.h(i);
                    if (h.o()) {
                        h.d = false;
                        h.u(false);
                        ef7.s1(i).k4(qia.e, qia.f);
                        ConnectionsManager.getInstance(i).setUserId(h.e());
                    }
                }
                break;
            case 2:
                final byte b4 = 2;
                hl.d3(new Runnable() { // from class: jea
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
                                        ls2.u(null, 2131754270, e31.b0(sessionsActivity2), R.raw.contact_check, 36);
                                    } else {
                                        ls2.u(null, 2131743526, e31.b0(sessionsActivity2), R.raw.error, 36);
                                    }
                                    sessionsActivity2.o0(false);
                                    break;
                                }
                                break;
                            case 1:
                                if (sessionsActivity2.getParentActivity() != null && tL_error2 == null && (tLObject2 instanceof TLRPC.TL_boolTrue)) {
                                    ls2.u(null, 2131754275, e31.b0(sessionsActivity2), R.raw.contact_check, 36);
                                    sessionsActivity2.o0(false);
                                    break;
                                }
                                break;
                            default:
                                if (sessionsActivity2.getParentActivity() != null && tL_error2 == null && (tLObject2 instanceof TLRPC.TL_boolTrue)) {
                                    ls2.u(null, 2131754275, e31.b0(sessionsActivity2), R.raw.contact_check, 36);
                                    sessionsActivity2.o0(false);
                                    break;
                                }
                                break;
                        }
                    }
                });
                for (int i2 = 0; i2 < 4; i2++) {
                    wec h2 = wec.h(i2);
                    if (h2.o()) {
                        h2.d = false;
                        h2.u(false);
                        ef7.s1(i2).k4(qia.e, qia.f);
                        ConnectionsManager.getInstance(i2).setUserId(h2.e());
                    }
                }
                break;
            default:
                hl.d3(new Runnable() { // from class: jea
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
                                        ls2.u(null, 2131754270, e31.b0(sessionsActivity2), R.raw.contact_check, 36);
                                    } else {
                                        ls2.u(null, 2131743526, e31.b0(sessionsActivity2), R.raw.error, 36);
                                    }
                                    sessionsActivity2.o0(false);
                                    break;
                                }
                                break;
                            case 1:
                                if (sessionsActivity2.getParentActivity() != null && tL_error2 == null && (tLObject2 instanceof TLRPC.TL_boolTrue)) {
                                    ls2.u(null, 2131754275, e31.b0(sessionsActivity2), R.raw.contact_check, 36);
                                    sessionsActivity2.o0(false);
                                    break;
                                }
                                break;
                            default:
                                if (sessionsActivity2.getParentActivity() != null && tL_error2 == null && (tLObject2 instanceof TLRPC.TL_boolTrue)) {
                                    ls2.u(null, 2131754275, e31.b0(sessionsActivity2), R.raw.contact_check, 36);
                                    sessionsActivity2.o0(false);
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
