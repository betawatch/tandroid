// default package

import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.SessionsActivity;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class gea implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ SessionsActivity b;

    public /* synthetic */ gea(SessionsActivity sessionsActivity, byte b) {
        this.a = b;
        this.b = sessionsActivity;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(final TLObject tLObject, final jxb jxbVar) {
        byte b = this.a;
        final byte b2 = 0;
        final SessionsActivity sessionsActivity = this.b;
        switch (b) {
            case 0:
                pm.h3(new d5a(sessionsActivity, (byte) 14));
                break;
            case 1:
                final byte b3 = 2;
                pm.h3(new Runnable() { // from class: iea
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b4 = b3;
                        flb flbVar = flb.b;
                        TLObject tLObject2 = tLObject;
                        jxb jxbVar2 = jxbVar;
                        SessionsActivity sessionsActivity2 = sessionsActivity;
                        switch (b4) {
                            case 0:
                                if (sessionsActivity2.getParentActivity() != null) {
                                    if (jxbVar2 == null && loa.d(flbVar, tLObject2)) {
                                        os2.v(null, 2131754238, j41.b0(sessionsActivity2), R.raw.contact_check, 36);
                                    } else {
                                        os2.v(null, 2131743292, j41.b0(sessionsActivity2), R.raw.error, 36);
                                    }
                                    sessionsActivity2.w0(false);
                                    break;
                                }
                                break;
                            case 1:
                                if (sessionsActivity2.getParentActivity() != null && jxbVar2 == null && loa.d(flbVar, tLObject2)) {
                                    os2.v(null, 2131754243, j41.b0(sessionsActivity2), R.raw.contact_check, 36);
                                    sessionsActivity2.w0(false);
                                    break;
                                }
                                break;
                            default:
                                if (sessionsActivity2.getParentActivity() != null && jxbVar2 == null && loa.d(flbVar, tLObject2)) {
                                    os2.v(null, 2131754243, j41.b0(sessionsActivity2), R.raw.contact_check, 36);
                                    sessionsActivity2.w0(false);
                                    break;
                                }
                                break;
                        }
                    }
                });
                for (int i = 0; i < 4; i++) {
                    zhf h = zhf.h(i);
                    if (h.o()) {
                        h.d = false;
                        h.u(false);
                        gg7.w1(i).p4(oia.e, oia.f);
                        ConnectionsManager.getInstance(i).setUserId(h.e());
                    }
                }
                break;
            case 2:
                final byte b4 = 1;
                pm.h3(new Runnable() { // from class: iea
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b42 = b4;
                        flb flbVar = flb.b;
                        TLObject tLObject2 = tLObject;
                        jxb jxbVar2 = jxbVar;
                        SessionsActivity sessionsActivity2 = sessionsActivity;
                        switch (b42) {
                            case 0:
                                if (sessionsActivity2.getParentActivity() != null) {
                                    if (jxbVar2 == null && loa.d(flbVar, tLObject2)) {
                                        os2.v(null, 2131754238, j41.b0(sessionsActivity2), R.raw.contact_check, 36);
                                    } else {
                                        os2.v(null, 2131743292, j41.b0(sessionsActivity2), R.raw.error, 36);
                                    }
                                    sessionsActivity2.w0(false);
                                    break;
                                }
                                break;
                            case 1:
                                if (sessionsActivity2.getParentActivity() != null && jxbVar2 == null && loa.d(flbVar, tLObject2)) {
                                    os2.v(null, 2131754243, j41.b0(sessionsActivity2), R.raw.contact_check, 36);
                                    sessionsActivity2.w0(false);
                                    break;
                                }
                                break;
                            default:
                                if (sessionsActivity2.getParentActivity() != null && jxbVar2 == null && loa.d(flbVar, tLObject2)) {
                                    os2.v(null, 2131754243, j41.b0(sessionsActivity2), R.raw.contact_check, 36);
                                    sessionsActivity2.w0(false);
                                    break;
                                }
                                break;
                        }
                    }
                });
                for (int i2 = 0; i2 < 4; i2++) {
                    zhf h2 = zhf.h(i2);
                    if (h2.o()) {
                        h2.d = false;
                        h2.u(false);
                        gg7.w1(i2).p4(oia.e, oia.f);
                        ConnectionsManager.getInstance(i2).setUserId(h2.e());
                    }
                }
                break;
            default:
                pm.h3(new Runnable() { // from class: iea
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b42 = b2;
                        flb flbVar = flb.b;
                        TLObject tLObject2 = tLObject;
                        jxb jxbVar2 = jxbVar;
                        SessionsActivity sessionsActivity2 = sessionsActivity;
                        switch (b42) {
                            case 0:
                                if (sessionsActivity2.getParentActivity() != null) {
                                    if (jxbVar2 == null && loa.d(flbVar, tLObject2)) {
                                        os2.v(null, 2131754238, j41.b0(sessionsActivity2), R.raw.contact_check, 36);
                                    } else {
                                        os2.v(null, 2131743292, j41.b0(sessionsActivity2), R.raw.error, 36);
                                    }
                                    sessionsActivity2.w0(false);
                                    break;
                                }
                                break;
                            case 1:
                                if (sessionsActivity2.getParentActivity() != null && jxbVar2 == null && loa.d(flbVar, tLObject2)) {
                                    os2.v(null, 2131754243, j41.b0(sessionsActivity2), R.raw.contact_check, 36);
                                    sessionsActivity2.w0(false);
                                    break;
                                }
                                break;
                            default:
                                if (sessionsActivity2.getParentActivity() != null && jxbVar2 == null && loa.d(flbVar, tLObject2)) {
                                    os2.v(null, 2131754243, j41.b0(sessionsActivity2), R.raw.contact_check, 36);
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
