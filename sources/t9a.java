// default package

import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.SessionsActivity;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class t9a implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ SessionsActivity b;

    public /* synthetic */ t9a(SessionsActivity sessionsActivity, byte b) {
        this.a = b;
        this.b = sessionsActivity;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(final TLObject tLObject, final bvb bvbVar) {
        byte b = this.a;
        final byte b2 = 0;
        final SessionsActivity sessionsActivity = this.b;
        switch (b) {
            case 0:
                pm.h3(new j1a(sessionsActivity, (byte) 13));
                break;
            case 1:
                final byte b3 = 2;
                pm.h3(new Runnable() { // from class: v9a
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b4 = b3;
                        xfb xfbVar = xfb.b;
                        TLObject tLObject2 = tLObject;
                        bvb bvbVar2 = bvbVar;
                        SessionsActivity sessionsActivity2 = sessionsActivity;
                        switch (b4) {
                            case 0:
                                if (sessionsActivity2.getParentActivity() != null) {
                                    if (bvbVar2 == null && dja.b(xfbVar, tLObject2)) {
                                        sr2.u(null, 2131754238, d41.b0(sessionsActivity2), R.raw.contact_check, 36);
                                    } else {
                                        sr2.u(null, 2131743230, d41.b0(sessionsActivity2), R.raw.error, 36);
                                    }
                                    sessionsActivity2.x0(false);
                                    break;
                                }
                                break;
                            case 1:
                                if (sessionsActivity2.getParentActivity() != null && bvbVar2 == null && dja.b(xfbVar, tLObject2)) {
                                    sr2.u(null, 2131754243, d41.b0(sessionsActivity2), R.raw.contact_check, 36);
                                    sessionsActivity2.x0(false);
                                    break;
                                }
                                break;
                            default:
                                if (sessionsActivity2.getParentActivity() != null && bvbVar2 == null && dja.b(xfbVar, tLObject2)) {
                                    sr2.u(null, 2131754243, d41.b0(sessionsActivity2), R.raw.contact_check, 36);
                                    sessionsActivity2.x0(false);
                                    break;
                                }
                                break;
                        }
                    }
                });
                for (int i = 0; i < 4; i++) {
                    yhf h = yhf.h(i);
                    if (h.o()) {
                        h.d = false;
                        h.u(false);
                        rd7.w1(i).p4(yda.e, yda.f);
                        ConnectionsManager.getInstance(i).setUserId(h.e());
                    }
                }
                break;
            case 2:
                final byte b4 = 1;
                pm.h3(new Runnable() { // from class: v9a
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b42 = b4;
                        xfb xfbVar = xfb.b;
                        TLObject tLObject2 = tLObject;
                        bvb bvbVar2 = bvbVar;
                        SessionsActivity sessionsActivity2 = sessionsActivity;
                        switch (b42) {
                            case 0:
                                if (sessionsActivity2.getParentActivity() != null) {
                                    if (bvbVar2 == null && dja.b(xfbVar, tLObject2)) {
                                        sr2.u(null, 2131754238, d41.b0(sessionsActivity2), R.raw.contact_check, 36);
                                    } else {
                                        sr2.u(null, 2131743230, d41.b0(sessionsActivity2), R.raw.error, 36);
                                    }
                                    sessionsActivity2.x0(false);
                                    break;
                                }
                                break;
                            case 1:
                                if (sessionsActivity2.getParentActivity() != null && bvbVar2 == null && dja.b(xfbVar, tLObject2)) {
                                    sr2.u(null, 2131754243, d41.b0(sessionsActivity2), R.raw.contact_check, 36);
                                    sessionsActivity2.x0(false);
                                    break;
                                }
                                break;
                            default:
                                if (sessionsActivity2.getParentActivity() != null && bvbVar2 == null && dja.b(xfbVar, tLObject2)) {
                                    sr2.u(null, 2131754243, d41.b0(sessionsActivity2), R.raw.contact_check, 36);
                                    sessionsActivity2.x0(false);
                                    break;
                                }
                                break;
                        }
                    }
                });
                for (int i2 = 0; i2 < 4; i2++) {
                    yhf h2 = yhf.h(i2);
                    if (h2.o()) {
                        h2.d = false;
                        h2.u(false);
                        rd7.w1(i2).p4(yda.e, yda.f);
                        ConnectionsManager.getInstance(i2).setUserId(h2.e());
                    }
                }
                break;
            default:
                pm.h3(new Runnable() { // from class: v9a
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b42 = b2;
                        xfb xfbVar = xfb.b;
                        TLObject tLObject2 = tLObject;
                        bvb bvbVar2 = bvbVar;
                        SessionsActivity sessionsActivity2 = sessionsActivity;
                        switch (b42) {
                            case 0:
                                if (sessionsActivity2.getParentActivity() != null) {
                                    if (bvbVar2 == null && dja.b(xfbVar, tLObject2)) {
                                        sr2.u(null, 2131754238, d41.b0(sessionsActivity2), R.raw.contact_check, 36);
                                    } else {
                                        sr2.u(null, 2131743230, d41.b0(sessionsActivity2), R.raw.error, 36);
                                    }
                                    sessionsActivity2.x0(false);
                                    break;
                                }
                                break;
                            case 1:
                                if (sessionsActivity2.getParentActivity() != null && bvbVar2 == null && dja.b(xfbVar, tLObject2)) {
                                    sr2.u(null, 2131754243, d41.b0(sessionsActivity2), R.raw.contact_check, 36);
                                    sessionsActivity2.x0(false);
                                    break;
                                }
                                break;
                            default:
                                if (sessionsActivity2.getParentActivity() != null && bvbVar2 == null && dja.b(xfbVar, tLObject2)) {
                                    sr2.u(null, 2131754243, d41.b0(sessionsActivity2), R.raw.contact_check, 36);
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
