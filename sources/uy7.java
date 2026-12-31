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

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public abstract class uy7 {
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
        ws7.e().k(ws7.P3, new Object[0]);
    }

    public static SpannableStringBuilder d(idc idcVar) {
        fwc fwcVar = idcVar.gift;
        String replace = (fwcVar != null ? mz7.j(fwcVar) : "").replace(' ', (char) 160);
        String replace2 = mz7.n(idcVar.amount).replace(' ', (char) 160);
        if (idcVar.buyer) {
            return pm.X2(rf6.a0(null, null, 2131749441, replace2, replace));
        }
        String A = mz7.A(idcVar.amount);
        String replace3 = A == null ? null : A.replace(' ', (char) 160);
        return pm.X2(replace3 != null ? rf6.a0(null, null, 2131749452, replace2, replace3, replace) : rf6.a0(null, null, 2131749451, replace2, replace));
    }

    public static void e(final int i, final int i2, final j41 j41Var, final hy7 hy7Var, final idc idcVar, final wue wueVar, final Context context) {
        if (k(i, idcVar.offer_id)) {
            r(j41Var);
            return;
        }
        if (m(i, idcVar.offer_id)) {
            return;
        }
        fwc fwcVar = idcVar.gift;
        String j = fwcVar != null ? mz7.j(fwcVar) : "";
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, wueVar, context);
        String M0 = rf6.M0(2131749464, null);
        bf bfVar = alertDialog$Builder.a;
        bfVar.V = M0;
        bfVar.X = pm.X2(rf6.a0(null, null, 2131749465, mz7.n(idcVar.amount), j));
        alertDialog$Builder.g(rf6.M0(2131752532, null), null);
        alertDialog$Builder.j(rf6.M0(2131749466, null), new te() { // from class: ny7
            @Override // te
            public final void q(bf bfVar2, int i3) {
                idc idcVar2 = idcVar;
                long j2 = idcVar2.offer_id;
                int i4 = i;
                boolean k = uy7.k(i4, j2);
                j41 j41Var2 = j41Var;
                if (k) {
                    uy7.r(j41Var2);
                    return;
                }
                if (uy7.m(i4, idcVar2.offer_id)) {
                    return;
                }
                String a2 = uy7.a(i4, idcVar2.offer_id);
                uy7.c.put(a2, Long.valueOf(SystemClock.elapsedRealtime() + 30000));
                uy7.c();
                bhe bheVar = new bhe();
                bheVar.offer_msg_id = i2;
                ConnectionsManager.getInstance(i4).sendRequestTyped(bheVar, new mc((byte) 0), new ba5(a2, i4, hy7Var, context, wueVar, j41Var2));
            }
        });
        alertDialog$Builder.c(-1);
        alertDialog$Builder.o();
    }

    public static void f(Activity activity, int i, int i2, idc idcVar, wue wueVar, j41 j41Var) {
        e(i, i2, j41Var, null, idcVar, wueVar, activity);
    }

    public static void g(long j) {
        a.remove(Long.valueOf(j));
        b.remove(Long.valueOf(j));
        c();
    }

    public static j41 h() {
        e T = LaunchActivity.T();
        return T != null ? j41.b0(T) : j41.Y();
    }

    public static boolean i(int i, idc idcVar) {
        boolean z = idcVar.buyer;
        return z ? (!z || idcVar.accepted || idcVar.declined || idcVar.cancelled || idcVar.expired || idcVar.settled || idcVar.cancelling) ? false : true : n(i, idcVar);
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

    public static boolean n(int i, idc idcVar) {
        return (idcVar.accepted || idcVar.declined || idcVar.cancelled || idcVar.expired || idcVar.settled || idcVar.cancelling || idcVar.expires_at <= ConnectionsManager.getInstance(i).getCurrentTime()) ? false : true;
    }

    public static boolean o(fac facVar) {
        ihc ihcVar;
        return (facVar == null || !(facVar.action instanceof idc) || (ihcVar = facVar.reply_to) == null || ihcVar.reply_to_msg_id == 0) ? false : true;
    }

    public static t75 p(Context context, wue wueVar, j41 j41Var, int i, erd erdVar) {
        try {
            return t75.a(erdVar.message);
        } catch (Exception e) {
            qe4.g(e, true);
            mz7.w(context, i, wueVar, j41Var, "WALLET_UNSUPPORTED_SEND_MODE", null);
            return null;
        }
    }

    public static SpannableStringBuilder q(idc idcVar) {
        ArrayList arrayList = new ArrayList();
        fwc fwcVar = idcVar.gift;
        String replace = (fwcVar != null ? mz7.j(fwcVar) : "").replace(' ', (char) 160);
        String replace2 = mz7.n(idcVar.amount).replace(' ', (char) 160);
        boolean z = idcVar.accepted || idcVar.settled;
        if (idcVar.buyer) {
            if (z) {
                arrayList.add(pm.X2(rf6.a0(null, null, 2131749449, replace2, replace)));
            } else if (idcVar.declined) {
                arrayList.add(pm.X2(rf6.a0(null, null, 2131749448, replace2, replace)));
            } else if (idcVar.cancelled) {
                arrayList.add(pm.X2(rf6.a0(null, null, 2131749445, replace2, replace)));
            }
            if (!z && (idcVar.flags & 16) != 0) {
                arrayList.add(pm.X2(rf6.a0(null, null, 2131749446, mz7.n(idcVar.buyer_refund).replace(' ', (char) 160))));
            }
            if (idcVar.cancelled && (idcVar.flags & 32) != 0) {
                long j = idcVar.fine;
                if (j > 0) {
                    arrayList.add(pm.X2(rf6.a0(null, null, 2131749447, mz7.n(j).replace(' ', (char) 160))));
                }
            }
        } else if (z) {
            arrayList.add(rf6.M0(2131749444, null));
            arrayList.add(pm.X2(rf6.a0(null, null, 2131749442, replace, replace2)));
        } else if (idcVar.declined) {
            arrayList.add(rf6.M0(2131749443, null));
        }
        if (arrayList.isEmpty()) {
            return t(idcVar);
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

    public static void r(j41 j41Var) {
        if (j41Var == null) {
            j41Var = h();
        }
        os2.v(null, 2131749473, j41Var, R.raw.error, 36);
    }

    public static void s(int i, fwc fwcVar) {
        pm.h3(new oy7(i, fwcVar != null ? mz7.j(fwcVar) : ""));
    }

    public static SpannableStringBuilder t(idc idcVar) {
        fwc fwcVar = idcVar.gift;
        String replace = (fwcVar != null ? mz7.j(fwcVar) : "").replace(' ', (char) 160);
        String replace2 = mz7.n(idcVar.amount).replace(' ', (char) 160);
        boolean z = idcVar.accepted || idcVar.settled;
        boolean z2 = idcVar.buyer;
        if (z2) {
            if (z) {
                return pm.X2(rf6.a0(null, null, 2131749449, replace2, replace));
            }
            if (idcVar.declined) {
                return pm.X2(rf6.a0(null, null, 2131749448, replace2, replace));
            }
            if (idcVar.cancelled) {
                return pm.X2(rf6.a0(null, null, 2131749445, replace2, replace));
            }
        } else if (z) {
            return pm.X2(rf6.a0(null, null, 2131749442, replace, replace2));
        }
        int i = idcVar.declined ? 2131749416 : idcVar.cancelled ? 2131749417 : idcVar.expired ? z2 ? 2131749415 : 2131749418 : 0;
        return i == 0 ? d(idcVar) : pm.X2(rf6.a0(null, null, i, replace2, replace));
    }
}
