// default package

import android.app.Activity;
import android.content.Context;
import android.os.SystemClock;
import android.text.SpannableStringBuilder;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public abstract class ew7 {
    public static final HashMap a = new HashMap();
    public static final HashSet b = new HashSet();
    public static final HashMap c = new HashMap();
    public static final HashMap d = new HashMap();

    public static String a(int i, long j) {
        return i + ":" + j;
    }

    public static boolean b(long j) {
        long elapsedRealtime = SystemClock.elapsedRealtime();
        Long valueOf = Long.valueOf(j);
        HashMap hashMap = a;
        Long l = (Long) hashMap.get(valueOf);
        if (l != null && l.longValue() > elapsedRealtime) {
            return false;
        }
        hashMap.put(Long.valueOf(j), Long.valueOf(elapsedRealtime + 30000));
        c();
        return true;
    }

    public static void c() {
        jq7.e().k(jq7.P3, new Object[0]);
    }

    public static SpannableStringBuilder d(dcc dccVar) {
        cwc cwcVar = dccVar.gift;
        String replace = (cwcVar != null ? ww7.j(cwcVar) : "").replace(' ', (char) 160);
        String replace2 = ww7.n(dccVar.amount).replace(' ', (char) 160);
        if (dccVar.buyer) {
            return pm.X2(md6.a0(null, null, 2131749441, replace2, replace));
        }
        String A = ww7.A(dccVar.amount);
        String replace3 = A == null ? null : A.replace(' ', (char) 160);
        return pm.X2(replace3 != null ? md6.a0(null, null, 2131749452, replace2, replace3, replace) : md6.a0(null, null, 2131749451, replace2, replace));
    }

    public static void e(final int i, final int i2, final d41 d41Var, final rv7 rv7Var, final dcc dccVar, final ave aveVar, final Context context) {
        if (k(i, dccVar.offer_id)) {
            r(d41Var);
            return;
        }
        if (m(i, dccVar.offer_id)) {
            return;
        }
        cwc cwcVar = dccVar.gift;
        String j = cwcVar != null ? ww7.j(cwcVar) : "";
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, aveVar, context);
        String M0 = md6.M0(2131749464, null);
        bf bfVar = alertDialog$Builder.a;
        bfVar.V = M0;
        bfVar.X = pm.X2(md6.a0(null, null, 2131749465, ww7.n(dccVar.amount), j));
        alertDialog$Builder.g(md6.M0(2131752532, null), null);
        alertDialog$Builder.j(md6.M0(2131749466, null), new te() { // from class: xv7
            @Override // te
            public final void r(bf bfVar2, int i3) {
                dcc dccVar2 = dccVar;
                long j2 = dccVar2.offer_id;
                int i4 = i;
                boolean k = ew7.k(i4, j2);
                d41 d41Var2 = d41Var;
                if (k) {
                    ew7.r(d41Var2);
                    return;
                }
                if (ew7.m(i4, dccVar2.offer_id)) {
                    return;
                }
                String a2 = ew7.a(i4, dccVar2.offer_id);
                ew7.c.put(a2, Long.valueOf(SystemClock.elapsedRealtime() + 30000));
                ew7.c();
                jhe jheVar = new jhe();
                jheVar.offer_msg_id = i2;
                ConnectionsManager.getInstance(i4).sendRequestTyped(jheVar, new mc((byte) 0), new f85(a2, i4, rv7Var, context, aveVar, d41Var2));
            }
        });
        alertDialog$Builder.c(-1);
        alertDialog$Builder.o();
    }

    public static void f(Activity activity, int i, int i2, dcc dccVar, ave aveVar, d41 d41Var) {
        e(i, i2, d41Var, null, dccVar, aveVar, activity);
    }

    public static void g(long j) {
        a.remove(Long.valueOf(j));
        b.remove(Long.valueOf(j));
        c();
    }

    public static d41 h() {
        e T = LaunchActivity.T();
        return T != null ? d41.b0(T) : d41.Y();
    }

    public static boolean i(int i, dcc dccVar) {
        boolean z = dccVar.buyer;
        return z ? (!z || dccVar.accepted || dccVar.declined || dccVar.cancelled || dccVar.expired || dccVar.settled || dccVar.cancelling) ? false : true : n(i, dccVar);
    }

    public static void j(long j, long j2) {
        a.put(Long.valueOf(j), Long.valueOf(j2 != Long.MAX_VALUE ? SystemClock.elapsedRealtime() + j2 : Long.MAX_VALUE));
        c();
    }

    public static boolean k(int i, long j) {
        String a2 = a(i, j);
        HashMap hashMap = d;
        Long l = (Long) hashMap.get(a2);
        if (l == null) {
            return false;
        }
        if (l.longValue() > SystemClock.elapsedRealtime()) {
            return true;
        }
        hashMap.remove(a(i, j));
        return false;
    }

    public static boolean l(int i, long j) {
        Long l = (Long) a.get(Long.valueOf(j));
        return (l != null && l.longValue() > SystemClock.elapsedRealtime()) || k(i, j) || m(i, j);
    }

    public static boolean m(int i, long j) {
        String a2 = a(i, j);
        HashMap hashMap = c;
        Long l = (Long) hashMap.get(a2);
        if (l == null) {
            return false;
        }
        if (l.longValue() > SystemClock.elapsedRealtime()) {
            return true;
        }
        hashMap.remove(a(i, j));
        return false;
    }

    public static boolean n(int i, dcc dccVar) {
        return (dccVar.accepted || dccVar.declined || dccVar.cancelled || dccVar.expired || dccVar.settled || dccVar.cancelling || dccVar.expires_at <= ConnectionsManager.getInstance(i).getCurrentTime()) ? false : true;
    }

    public static boolean o(a9c a9cVar) {
        agc agcVar;
        return (a9cVar == null || !(a9cVar.action instanceof dcc) || (agcVar = a9cVar.reply_to) == null || agcVar.reply_to_msg_id == 0) ? false : true;
    }

    public static x55 p(Context context, ave aveVar, d41 d41Var, int i, jrd jrdVar) {
        try {
            return x55.a(jrdVar.message);
        } catch (Exception e) {
            xc4.g(e, true);
            ww7.w(context, i, aveVar, d41Var, "WALLET_UNSUPPORTED_SEND_MODE", null);
            return null;
        }
    }

    public static SpannableStringBuilder q(dcc dccVar) {
        ArrayList arrayList = new ArrayList();
        cwc cwcVar = dccVar.gift;
        String replace = (cwcVar != null ? ww7.j(cwcVar) : "").replace(' ', (char) 160);
        String replace2 = ww7.n(dccVar.amount).replace(' ', (char) 160);
        boolean z = dccVar.accepted || dccVar.settled;
        if (dccVar.buyer) {
            if (z) {
                arrayList.add(pm.X2(md6.a0(null, null, 2131749449, replace2, replace)));
            } else if (dccVar.declined) {
                arrayList.add(pm.X2(md6.a0(null, null, 2131749448, replace2, replace)));
            } else if (dccVar.cancelled) {
                arrayList.add(pm.X2(md6.a0(null, null, 2131749445, replace2, replace)));
            }
            if (!z && (dccVar.flags & 16) != 0) {
                arrayList.add(pm.X2(md6.a0(null, null, 2131749446, ww7.n(dccVar.buyer_refund).replace(' ', (char) 160))));
            }
            if (dccVar.cancelled && (dccVar.flags & 32) != 0) {
                long j = dccVar.fine;
                if (j > 0) {
                    arrayList.add(pm.X2(md6.a0(null, null, 2131749447, ww7.n(j).replace(' ', (char) 160))));
                }
            }
        } else if (z) {
            arrayList.add(md6.M0(2131749444, null));
            arrayList.add(pm.X2(md6.a0(null, null, 2131749442, replace, replace2)));
        } else if (dccVar.declined) {
            arrayList.add(md6.M0(2131749443, null));
        }
        if (arrayList.isEmpty()) {
            return t(dccVar);
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        for (int i = 0; i < arrayList.size(); i++) {
            if (i > 0) {
                spannableStringBuilder.append('\n');
            }
            spannableStringBuilder.append((CharSequence) arrayList.get(i));
        }
        return spannableStringBuilder;
    }

    public static void r(d41 d41Var) {
        if (d41Var == null) {
            d41Var = h();
        }
        sr2.u(null, 2131749473, d41Var, R.raw.error, 36);
    }

    public static void s(int i, cwc cwcVar) {
        pm.h3(new yv7(i, cwcVar != null ? ww7.j(cwcVar) : ""));
    }

    public static SpannableStringBuilder t(dcc dccVar) {
        cwc cwcVar = dccVar.gift;
        String replace = (cwcVar != null ? ww7.j(cwcVar) : "").replace(' ', (char) 160);
        String replace2 = ww7.n(dccVar.amount).replace(' ', (char) 160);
        boolean z = dccVar.accepted || dccVar.settled;
        boolean z2 = dccVar.buyer;
        if (z2) {
            if (z) {
                return pm.X2(md6.a0(null, null, 2131749449, replace2, replace));
            }
            if (dccVar.declined) {
                return pm.X2(md6.a0(null, null, 2131749448, replace2, replace));
            }
            if (dccVar.cancelled) {
                return pm.X2(md6.a0(null, null, 2131749445, replace2, replace));
            }
        } else if (z) {
            return pm.X2(md6.a0(null, null, 2131749442, replace, replace2));
        }
        int i = dccVar.declined ? 2131749416 : dccVar.cancelled ? 2131749417 : dccVar.expired ? z2 ? 2131749415 : 2131749418 : 0;
        return i == 0 ? d(dccVar) : pm.X2(md6.a0(null, null, i, replace2, replace));
    }
}
