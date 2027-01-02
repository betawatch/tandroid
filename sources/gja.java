// default package

import java.util.Locale;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final /* synthetic */ class gja implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ lja b;

    public /* synthetic */ gja(lja ljaVar, byte b) {
        this.a = b;
        this.b = ljaVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        byte b2 = 1;
        byte b3 = 0;
        lja ljaVar = this.b;
        switch (b) {
            case 0:
                if (ljaVar.a) {
                    ConnectionsManager.native_setSimBindFrozen(ljaVar.currentAccount, false);
                }
                ljaVar.a = false;
                ljaVar.c = null;
                ljaVar.Q = -1;
                ljaVar.d = -1;
                synchronized (ljaVar) {
                    ljaVar.e = 0L;
                }
                ljaVar.f.clear();
                ljaVar.w = 0;
                ljaVar.s = 0;
                ljaVar.r = 0;
                ljaVar.h = 0;
                ljaVar.n = null;
                ljaVar.b = false;
                ljaVar.M = false;
                ljaVar.V = false;
                ljaVar.H = false;
                ljaVar.y = false;
                ljaVar.x = false;
                ljaVar.K = 0L;
                ljaVar.L = null;
                ljaVar.U = null;
                ljaVar.S = null;
                ljaVar.T = 0;
                if (ljaVar.W != null) {
                    Utilities.d.a(ljaVar.W);
                    ljaVar.W = null;
                }
                if (ljaVar.J != null) {
                    Utilities.d.a(ljaVar.J);
                    ljaVar.J = null;
                }
                nja njaVar = ljaVar.R;
                njaVar.i = null;
                njaVar.e = 0;
                njaVar.d = 0;
                if (!njaVar.g) {
                    njaVar.b();
                }
                tm6.l(ljaVar.z().edit().remove("simb_frozen").remove("simb_state").remove("simb_anchor").remove("simb_seq"), "simb_outbox", "simb_last_report", "simb_next_check_done", "simb_prompted").remove("simb_outcome").remove("simb_state_time").remove("simb_corr").apply();
                pm.h3(new gja(ljaVar, (byte) 4));
                return;
            case 1:
                ljaVar.v("frozen by server");
                ljaVar.F(true);
                return;
            case 2:
                nja njaVar2 = ljaVar.R;
                if (!njaVar2.g) {
                    if (njaVar2.f()) {
                        q4c q4cVar = (q4c) njaVar2.i;
                        if (q4cVar != null) {
                            njaVar2.d(q4cVar);
                            njaVar2.i = null;
                        }
                        njaVar2.l();
                    } else {
                        njaVar2.i = null;
                        njaVar2.e();
                        if (!njaVar2.c.isEmpty()) {
                            njaVar2.b();
                        }
                    }
                }
                if (ljaVar.getMessagesController().r4.C.f) {
                    pm.h3(new hja(b3));
                    if (ljaVar.x && ljaVar.c == null && !ljaVar.H) {
                        ljaVar.u(null);
                        return;
                    } else {
                        ljaVar.y();
                        return;
                    }
                }
                return;
            case 3:
                ljaVar.getMessagesController().Z0();
                jq7.f(ljaVar.currentAccount).k(jq7.i3, new Object[0]);
                return;
            case 4:
                jq7.f(ljaVar.currentAccount).k(jq7.h3, new Object[0]);
                return;
            case 5:
                jq7.f(ljaVar.currentAccount).k(jq7.j3, new Object[0]);
                return;
            case 6:
                ljaVar.W = null;
                ljaVar.h("subscription_changed", null, null);
                return;
            case 7:
                ljaVar.y();
                return;
            case 8:
                if (ljaVar.a || ljaVar.b) {
                    return;
                }
                ljaVar.b = true;
                ljaVar.v("401 while unfrozen, reading the state");
                ljaVar.u(new gja(ljaVar, b2));
                return;
            case 9:
                ljaVar.h("background", null, null);
                return;
            case 10:
                ljaVar.u(null);
                return;
            case 11:
                if (ljaVar.getUserConfig().o()) {
                    if (ljaVar.r()) {
                        ljaVar.d("push", true);
                        return;
                    } else {
                        ljaVar.u(null);
                        return;
                    }
                }
                return;
            default:
                if (ljaVar.U == null) {
                    String format = String.format(Locale.US, "%016x", Long.valueOf(Utilities.b.nextLong()));
                    ljaVar.U = format;
                    ljaVar.h("recovery", "verify_shown", format);
                    ljaVar.D();
                    return;
                }
                return;
        }
    }
}
