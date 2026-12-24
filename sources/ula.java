// default package

import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.SessionsActivity;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ula implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ SessionsActivity b;

    public /* synthetic */ ula(SessionsActivity sessionsActivity, byte b) {
        this.a = b;
        this.b = sessionsActivity;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(final TLObject tLObject, final TLRPC.TL_error tL_error) {
        byte b = this.a;
        final byte b2 = 2;
        final byte b3 = 0;
        final SessionsActivity sessionsActivity = this.b;
        switch (b) {
            case 0:
                bm.g3(new jha(sessionsActivity, b2));
                break;
            case 1:
                final byte b4 = 1;
                bm.g3(new Runnable() { // from class: wla
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b5 = b4;
                        TLObject tLObject2 = tLObject;
                        TLRPC.TL_error tL_error2 = tL_error;
                        SessionsActivity sessionsActivity2 = sessionsActivity;
                        switch (b5) {
                            case 0:
                                if (sessionsActivity2.getParentActivity() != null) {
                                    if (tL_error2 == null && (tLObject2 instanceof TLRPC.TL_boolTrue)) {
                                        xu2.u(null, 2131754270, j41.b0(sessionsActivity2), R.raw.contact_check, 36);
                                    } else {
                                        xu2.u(null, 2131743356, j41.b0(sessionsActivity2), R.raw.error, 36);
                                    }
                                    sessionsActivity2.q0(false);
                                    break;
                                }
                                break;
                            case 1:
                                if (sessionsActivity2.getParentActivity() != null && tL_error2 == null && (tLObject2 instanceof TLRPC.TL_boolTrue)) {
                                    xu2.u(null, 2131754275, j41.b0(sessionsActivity2), R.raw.contact_check, 36);
                                    sessionsActivity2.q0(false);
                                    break;
                                }
                                break;
                            default:
                                if (sessionsActivity2.getParentActivity() != null && tL_error2 == null && (tLObject2 instanceof TLRPC.TL_boolTrue)) {
                                    xu2.u(null, 2131754275, j41.b0(sessionsActivity2), R.raw.contact_check, 36);
                                    sessionsActivity2.q0(false);
                                    break;
                                }
                                break;
                        }
                    }
                });
                for (int i = 0; i < 4; i++) {
                    znc h = znc.h(i);
                    if (h.o()) {
                        h.d = false;
                        h.u(false);
                        pk7.u1(i).n4(hqa.e, hqa.f);
                        ConnectionsManager.getInstance(i).setUserId(h.e());
                    }
                }
                break;
            case 2:
                bm.g3(new Runnable() { // from class: wla
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b5 = b2;
                        TLObject tLObject2 = tLObject;
                        TLRPC.TL_error tL_error2 = tL_error;
                        SessionsActivity sessionsActivity2 = sessionsActivity;
                        switch (b5) {
                            case 0:
                                if (sessionsActivity2.getParentActivity() != null) {
                                    if (tL_error2 == null && (tLObject2 instanceof TLRPC.TL_boolTrue)) {
                                        xu2.u(null, 2131754270, j41.b0(sessionsActivity2), R.raw.contact_check, 36);
                                    } else {
                                        xu2.u(null, 2131743356, j41.b0(sessionsActivity2), R.raw.error, 36);
                                    }
                                    sessionsActivity2.q0(false);
                                    break;
                                }
                                break;
                            case 1:
                                if (sessionsActivity2.getParentActivity() != null && tL_error2 == null && (tLObject2 instanceof TLRPC.TL_boolTrue)) {
                                    xu2.u(null, 2131754275, j41.b0(sessionsActivity2), R.raw.contact_check, 36);
                                    sessionsActivity2.q0(false);
                                    break;
                                }
                                break;
                            default:
                                if (sessionsActivity2.getParentActivity() != null && tL_error2 == null && (tLObject2 instanceof TLRPC.TL_boolTrue)) {
                                    xu2.u(null, 2131754275, j41.b0(sessionsActivity2), R.raw.contact_check, 36);
                                    sessionsActivity2.q0(false);
                                    break;
                                }
                                break;
                        }
                    }
                });
                for (int i2 = 0; i2 < 4; i2++) {
                    znc h2 = znc.h(i2);
                    if (h2.o()) {
                        h2.d = false;
                        h2.u(false);
                        pk7.u1(i2).n4(hqa.e, hqa.f);
                        ConnectionsManager.getInstance(i2).setUserId(h2.e());
                    }
                }
                break;
            default:
                bm.g3(new Runnable() { // from class: wla
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b5 = b3;
                        TLObject tLObject2 = tLObject;
                        TLRPC.TL_error tL_error2 = tL_error;
                        SessionsActivity sessionsActivity2 = sessionsActivity;
                        switch (b5) {
                            case 0:
                                if (sessionsActivity2.getParentActivity() != null) {
                                    if (tL_error2 == null && (tLObject2 instanceof TLRPC.TL_boolTrue)) {
                                        xu2.u(null, 2131754270, j41.b0(sessionsActivity2), R.raw.contact_check, 36);
                                    } else {
                                        xu2.u(null, 2131743356, j41.b0(sessionsActivity2), R.raw.error, 36);
                                    }
                                    sessionsActivity2.q0(false);
                                    break;
                                }
                                break;
                            case 1:
                                if (sessionsActivity2.getParentActivity() != null && tL_error2 == null && (tLObject2 instanceof TLRPC.TL_boolTrue)) {
                                    xu2.u(null, 2131754275, j41.b0(sessionsActivity2), R.raw.contact_check, 36);
                                    sessionsActivity2.q0(false);
                                    break;
                                }
                                break;
                            default:
                                if (sessionsActivity2.getParentActivity() != null && tL_error2 == null && (tLObject2 instanceof TLRPC.TL_boolTrue)) {
                                    xu2.u(null, 2131754275, j41.b0(sessionsActivity2), R.raw.contact_check, 36);
                                    sessionsActivity2.q0(false);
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
