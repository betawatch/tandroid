// default package

import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.SessionsActivity;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class oka implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ SessionsActivity b;

    public /* synthetic */ oka(SessionsActivity sessionsActivity, byte b) {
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
                nm.h3(new l8a(sessionsActivity, (byte) 17));
                break;
            case 1:
                final byte b3 = 1;
                nm.h3(new Runnable() { // from class: qka
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b4 = b3;
                        psb psbVar = psb.b;
                        TLObject tLObject2 = tLObject;
                        TLRPC.TL_error tL_error2 = tL_error;
                        SessionsActivity sessionsActivity2 = sessionsActivity;
                        switch (b4) {
                            case 0:
                                if (sessionsActivity2.getParentActivity() != null) {
                                    if (tL_error2 == null && mob.d(psbVar, tLObject2)) {
                                        eu2.v(null, 2131754238, v41.b0(sessionsActivity2), R.raw.contact_check, 36);
                                    } else {
                                        eu2.v(null, 2131743294, v41.b0(sessionsActivity2), R.raw.error, 36);
                                    }
                                    sessionsActivity2.x0(false);
                                    break;
                                }
                                break;
                            case 1:
                                if (sessionsActivity2.getParentActivity() != null && tL_error2 == null && mob.d(psbVar, tLObject2)) {
                                    eu2.v(null, 2131754243, v41.b0(sessionsActivity2), R.raw.contact_check, 36);
                                    sessionsActivity2.x0(false);
                                    break;
                                }
                                break;
                            default:
                                if (sessionsActivity2.getParentActivity() != null && tL_error2 == null && mob.d(psbVar, tLObject2)) {
                                    eu2.v(null, 2131754243, v41.b0(sessionsActivity2), R.raw.contact_check, 36);
                                    sessionsActivity2.x0(false);
                                    break;
                                }
                                break;
                        }
                    }
                });
                for (int i = 0; i < 4; i++) {
                    t9f h = t9f.h(i);
                    if (h.o()) {
                        h.d = false;
                        h.u(false);
                        mk7.w1(i).p4(apa.e, apa.f);
                        ConnectionsManager.getInstance(i).setUserId(h.e());
                    }
                }
                break;
            case 2:
                final byte b4 = 2;
                nm.h3(new Runnable() { // from class: qka
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b42 = b4;
                        psb psbVar = psb.b;
                        TLObject tLObject2 = tLObject;
                        TLRPC.TL_error tL_error2 = tL_error;
                        SessionsActivity sessionsActivity2 = sessionsActivity;
                        switch (b42) {
                            case 0:
                                if (sessionsActivity2.getParentActivity() != null) {
                                    if (tL_error2 == null && mob.d(psbVar, tLObject2)) {
                                        eu2.v(null, 2131754238, v41.b0(sessionsActivity2), R.raw.contact_check, 36);
                                    } else {
                                        eu2.v(null, 2131743294, v41.b0(sessionsActivity2), R.raw.error, 36);
                                    }
                                    sessionsActivity2.x0(false);
                                    break;
                                }
                                break;
                            case 1:
                                if (sessionsActivity2.getParentActivity() != null && tL_error2 == null && mob.d(psbVar, tLObject2)) {
                                    eu2.v(null, 2131754243, v41.b0(sessionsActivity2), R.raw.contact_check, 36);
                                    sessionsActivity2.x0(false);
                                    break;
                                }
                                break;
                            default:
                                if (sessionsActivity2.getParentActivity() != null && tL_error2 == null && mob.d(psbVar, tLObject2)) {
                                    eu2.v(null, 2131754243, v41.b0(sessionsActivity2), R.raw.contact_check, 36);
                                    sessionsActivity2.x0(false);
                                    break;
                                }
                                break;
                        }
                    }
                });
                for (int i2 = 0; i2 < 4; i2++) {
                    t9f h2 = t9f.h(i2);
                    if (h2.o()) {
                        h2.d = false;
                        h2.u(false);
                        mk7.w1(i2).p4(apa.e, apa.f);
                        ConnectionsManager.getInstance(i2).setUserId(h2.e());
                    }
                }
                break;
            default:
                nm.h3(new Runnable() { // from class: qka
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b42 = b2;
                        psb psbVar = psb.b;
                        TLObject tLObject2 = tLObject;
                        TLRPC.TL_error tL_error2 = tL_error;
                        SessionsActivity sessionsActivity2 = sessionsActivity;
                        switch (b42) {
                            case 0:
                                if (sessionsActivity2.getParentActivity() != null) {
                                    if (tL_error2 == null && mob.d(psbVar, tLObject2)) {
                                        eu2.v(null, 2131754238, v41.b0(sessionsActivity2), R.raw.contact_check, 36);
                                    } else {
                                        eu2.v(null, 2131743294, v41.b0(sessionsActivity2), R.raw.error, 36);
                                    }
                                    sessionsActivity2.x0(false);
                                    break;
                                }
                                break;
                            case 1:
                                if (sessionsActivity2.getParentActivity() != null && tL_error2 == null && mob.d(psbVar, tLObject2)) {
                                    eu2.v(null, 2131754243, v41.b0(sessionsActivity2), R.raw.contact_check, 36);
                                    sessionsActivity2.x0(false);
                                    break;
                                }
                                break;
                            default:
                                if (sessionsActivity2.getParentActivity() != null && tL_error2 == null && mob.d(psbVar, tLObject2)) {
                                    eu2.v(null, 2131754243, v41.b0(sessionsActivity2), R.raw.contact_check, 36);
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
