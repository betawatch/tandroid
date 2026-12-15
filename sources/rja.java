// default package

import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.SessionsActivity;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final /* synthetic */ class rja implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ SessionsActivity b;

    public /* synthetic */ rja(SessionsActivity sessionsActivity, byte b) {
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
                bm.f3(new wea(sessionsActivity, (byte) 3));
                break;
            case 1:
                final byte b3 = 1;
                bm.f3(new Runnable() { // from class: tja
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
                                        zu2.u(null, 2131754270, m41.b0(sessionsActivity2), R.raw.contact_check, 36);
                                    } else {
                                        zu2.u(null, 2131743437, m41.b0(sessionsActivity2), R.raw.error, 36);
                                    }
                                    sessionsActivity2.q0(false);
                                    break;
                                }
                                break;
                            case 1:
                                if (sessionsActivity2.getParentActivity() != null && tL_error2 == null && (tLObject2 instanceof TLRPC.TL_boolTrue)) {
                                    zu2.u(null, 2131754275, m41.b0(sessionsActivity2), R.raw.contact_check, 36);
                                    sessionsActivity2.q0(false);
                                    break;
                                }
                                break;
                            default:
                                if (sessionsActivity2.getParentActivity() != null && tL_error2 == null && (tLObject2 instanceof TLRPC.TL_boolTrue)) {
                                    zu2.u(null, 2131754275, m41.b0(sessionsActivity2), R.raw.contact_check, 36);
                                    sessionsActivity2.q0(false);
                                    break;
                                }
                                break;
                        }
                    }
                });
                for (int i = 0; i < 4; i++) {
                    wkc h = wkc.h(i);
                    if (h.o()) {
                        h.d = false;
                        h.u(false);
                        ij7.s1(i).l4(doa.e, doa.f);
                        ConnectionsManager.getInstance(i).setUserId(h.e());
                    }
                }
                break;
            case 2:
                final byte b4 = 2;
                bm.f3(new Runnable() { // from class: tja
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
                                        zu2.u(null, 2131754270, m41.b0(sessionsActivity2), R.raw.contact_check, 36);
                                    } else {
                                        zu2.u(null, 2131743437, m41.b0(sessionsActivity2), R.raw.error, 36);
                                    }
                                    sessionsActivity2.q0(false);
                                    break;
                                }
                                break;
                            case 1:
                                if (sessionsActivity2.getParentActivity() != null && tL_error2 == null && (tLObject2 instanceof TLRPC.TL_boolTrue)) {
                                    zu2.u(null, 2131754275, m41.b0(sessionsActivity2), R.raw.contact_check, 36);
                                    sessionsActivity2.q0(false);
                                    break;
                                }
                                break;
                            default:
                                if (sessionsActivity2.getParentActivity() != null && tL_error2 == null && (tLObject2 instanceof TLRPC.TL_boolTrue)) {
                                    zu2.u(null, 2131754275, m41.b0(sessionsActivity2), R.raw.contact_check, 36);
                                    sessionsActivity2.q0(false);
                                    break;
                                }
                                break;
                        }
                    }
                });
                for (int i2 = 0; i2 < 4; i2++) {
                    wkc h2 = wkc.h(i2);
                    if (h2.o()) {
                        h2.d = false;
                        h2.u(false);
                        ij7.s1(i2).l4(doa.e, doa.f);
                        ConnectionsManager.getInstance(i2).setUserId(h2.e());
                    }
                }
                break;
            default:
                bm.f3(new Runnable() { // from class: tja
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
                                        zu2.u(null, 2131754270, m41.b0(sessionsActivity2), R.raw.contact_check, 36);
                                    } else {
                                        zu2.u(null, 2131743437, m41.b0(sessionsActivity2), R.raw.error, 36);
                                    }
                                    sessionsActivity2.q0(false);
                                    break;
                                }
                                break;
                            case 1:
                                if (sessionsActivity2.getParentActivity() != null && tL_error2 == null && (tLObject2 instanceof TLRPC.TL_boolTrue)) {
                                    zu2.u(null, 2131754275, m41.b0(sessionsActivity2), R.raw.contact_check, 36);
                                    sessionsActivity2.q0(false);
                                    break;
                                }
                                break;
                            default:
                                if (sessionsActivity2.getParentActivity() != null && tL_error2 == null && (tLObject2 instanceof TLRPC.TL_boolTrue)) {
                                    zu2.u(null, 2131754275, m41.b0(sessionsActivity2), R.raw.contact_check, 36);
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
