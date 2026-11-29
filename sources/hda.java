// default package

import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.SessionsActivity;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class hda implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ SessionsActivity b;

    public /* synthetic */ hda(SessionsActivity sessionsActivity, byte b) {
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
                hm.c3(new xy9(sessionsActivity, (byte) 19));
                break;
            case 1:
                final byte b3 = 1;
                hm.c3(new Runnable() { // from class: jda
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
                                        ht2.v(null, 2131754246, d41.b0(sessionsActivity2), R.raw.contact_check, 36);
                                    } else {
                                        ht2.v(null, 2131743502, d41.b0(sessionsActivity2), R.raw.error, 36);
                                    }
                                    sessionsActivity2.p0(false);
                                    break;
                                }
                                break;
                            case 1:
                                if (sessionsActivity2.getParentActivity() != null && tL_error2 == null && (tLObject2 instanceof TLRPC.TL_boolTrue)) {
                                    ht2.v(null, 2131754251, d41.b0(sessionsActivity2), R.raw.contact_check, 36);
                                    sessionsActivity2.p0(false);
                                    break;
                                }
                                break;
                            default:
                                if (sessionsActivity2.getParentActivity() != null && tL_error2 == null && (tLObject2 instanceof TLRPC.TL_boolTrue)) {
                                    ht2.v(null, 2131754251, d41.b0(sessionsActivity2), R.raw.contact_check, 36);
                                    sessionsActivity2.p0(false);
                                    break;
                                }
                                break;
                        }
                    }
                });
                for (int i = 0; i < 4; i++) {
                    aec h = aec.h(i);
                    if (h.o()) {
                        h.d = false;
                        h.u(false);
                        ye7.t1(i).l4(rha.e, rha.f);
                        ConnectionsManager.getInstance(i).setUserId(h.e());
                    }
                }
                break;
            case 2:
                final byte b4 = 2;
                hm.c3(new Runnable() { // from class: jda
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
                                        ht2.v(null, 2131754246, d41.b0(sessionsActivity2), R.raw.contact_check, 36);
                                    } else {
                                        ht2.v(null, 2131743502, d41.b0(sessionsActivity2), R.raw.error, 36);
                                    }
                                    sessionsActivity2.p0(false);
                                    break;
                                }
                                break;
                            case 1:
                                if (sessionsActivity2.getParentActivity() != null && tL_error2 == null && (tLObject2 instanceof TLRPC.TL_boolTrue)) {
                                    ht2.v(null, 2131754251, d41.b0(sessionsActivity2), R.raw.contact_check, 36);
                                    sessionsActivity2.p0(false);
                                    break;
                                }
                                break;
                            default:
                                if (sessionsActivity2.getParentActivity() != null && tL_error2 == null && (tLObject2 instanceof TLRPC.TL_boolTrue)) {
                                    ht2.v(null, 2131754251, d41.b0(sessionsActivity2), R.raw.contact_check, 36);
                                    sessionsActivity2.p0(false);
                                    break;
                                }
                                break;
                        }
                    }
                });
                for (int i2 = 0; i2 < 4; i2++) {
                    aec h2 = aec.h(i2);
                    if (h2.o()) {
                        h2.d = false;
                        h2.u(false);
                        ye7.t1(i2).l4(rha.e, rha.f);
                        ConnectionsManager.getInstance(i2).setUserId(h2.e());
                    }
                }
                break;
            default:
                hm.c3(new Runnable() { // from class: jda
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
                                        ht2.v(null, 2131754246, d41.b0(sessionsActivity2), R.raw.contact_check, 36);
                                    } else {
                                        ht2.v(null, 2131743502, d41.b0(sessionsActivity2), R.raw.error, 36);
                                    }
                                    sessionsActivity2.p0(false);
                                    break;
                                }
                                break;
                            case 1:
                                if (sessionsActivity2.getParentActivity() != null && tL_error2 == null && (tLObject2 instanceof TLRPC.TL_boolTrue)) {
                                    ht2.v(null, 2131754251, d41.b0(sessionsActivity2), R.raw.contact_check, 36);
                                    sessionsActivity2.p0(false);
                                    break;
                                }
                                break;
                            default:
                                if (sessionsActivity2.getParentActivity() != null && tL_error2 == null && (tLObject2 instanceof TLRPC.TL_boolTrue)) {
                                    ht2.v(null, 2131754251, d41.b0(sessionsActivity2), R.raw.contact_check, 36);
                                    sessionsActivity2.p0(false);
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
