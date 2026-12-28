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
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public abstract class l18 {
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
        yv7.e().k(yv7.P3, new Object[0]);
    }

    public static SpannableStringBuilder d(dec decVar) {
        TL_stars.StarGift starGift = decVar.gift;
        String replace = (starGift != null ? d28.j(starGift) : "").replace(' ', (char) 160);
        String replace2 = d28.n(decVar.amount).replace(' ', (char) 160);
        if (decVar.buyer) {
            return nm.X2(ki6.a0(null, null, 2131749441, replace2, replace));
        }
        String A = d28.A(decVar.amount);
        String replace3 = A == null ? null : A.replace(' ', (char) 160);
        return nm.X2(replace3 != null ? ki6.a0(null, null, 2131749452, replace2, replace3, replace) : ki6.a0(null, null, 2131749451, replace2, replace));
    }

    public static void e(final int i, final int i2, final u41 u41Var, final y08 y08Var, final dec decVar, final wie wieVar, final Context context) {
        if (k(i, decVar.offer_id)) {
            r(u41Var);
            return;
        }
        if (m(i, decVar.offer_id)) {
            return;
        }
        TL_stars.StarGift starGift = decVar.gift;
        String j = starGift != null ? d28.j(starGift) : "";
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, wieVar, context);
        String M0 = ki6.M0(2131749464, null);
        ze zeVar = alertDialog$Builder.a;
        zeVar.V = M0;
        zeVar.X = nm.X2(ki6.a0(null, null, 2131749465, d28.n(decVar.amount), j));
        alertDialog$Builder.g(ki6.M0(2131752532, null), null);
        alertDialog$Builder.j(ki6.M0(2131749466, null), new re() { // from class: e18
            @Override // re
            public final void u(ze zeVar2, int i3) {
                dec decVar2 = decVar;
                long j2 = decVar2.offer_id;
                int i4 = i;
                boolean k = l18.k(i4, j2);
                u41 u41Var2 = u41Var;
                if (k) {
                    l18.r(u41Var2);
                    return;
                }
                if (l18.m(i4, decVar2.offer_id)) {
                    return;
                }
                String a2 = l18.a(i4, decVar2.offer_id);
                l18.c.put(a2, Long.valueOf(SystemClock.elapsedRealtime() + 30000));
                l18.c();
                d5e d5eVar = new d5e();
                d5eVar.offer_msg_id = i2;
                ConnectionsManager.getInstance(i4).sendRequestTyped(d5eVar, new lc((byte) 0), new tc5(a2, i4, y08Var, context, wieVar, u41Var2));
            }
        });
        alertDialog$Builder.c(-1);
        alertDialog$Builder.o();
    }

    public static void f(Activity activity, int i, int i2, dec decVar, wie wieVar, u41 u41Var) {
        e(i, i2, u41Var, null, decVar, wieVar, activity);
    }

    public static void g(long j) {
        a.remove(Long.valueOf(j));
        b.remove(Long.valueOf(j));
        c();
    }

    public static u41 h() {
        e T = LaunchActivity.T();
        return T != null ? u41.b0(T) : u41.Y();
    }

    public static boolean i(int i, dec decVar) {
        boolean z = decVar.buyer;
        return z ? (!z || decVar.accepted || decVar.declined || decVar.cancelled || decVar.expired || decVar.settled || decVar.cancelling) ? false : true : n(i, decVar);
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

    public static boolean n(int i, dec decVar) {
        return (decVar.accepted || decVar.declined || decVar.cancelled || decVar.expired || decVar.settled || decVar.cancelling || decVar.expires_at <= ConnectionsManager.getInstance(i).getCurrentTime()) ? false : true;
    }

    public static boolean o(TLRPC.Message message) {
        TLRPC.MessageReplyHeader messageReplyHeader;
        return (message == null || !(message.action instanceof dec) || (messageReplyHeader = message.reply_to) == null || messageReplyHeader.reply_to_msg_id == 0) ? false : true;
    }

    public static ma5 p(Context context, wie wieVar, u41 u41Var, int i, sfd sfdVar) {
        try {
            return ma5.a(sfdVar.message);
        } catch (Exception e) {
            tg4.g(e, true);
            d28.v(context, i, wieVar, u41Var, "WALLET_UNSUPPORTED_SEND_MODE", null);
            return null;
        }
    }

    public static SpannableStringBuilder q(dec decVar) {
        ArrayList arrayList = new ArrayList();
        TL_stars.StarGift starGift = decVar.gift;
        String replace = (starGift != null ? d28.j(starGift) : "").replace(' ', (char) 160);
        String replace2 = d28.n(decVar.amount).replace(' ', (char) 160);
        boolean z = decVar.accepted || decVar.settled;
        if (decVar.buyer) {
            if (z) {
                arrayList.add(nm.X2(ki6.a0(null, null, 2131749449, replace2, replace)));
            } else if (decVar.declined) {
                arrayList.add(nm.X2(ki6.a0(null, null, 2131749448, replace2, replace)));
            } else if (decVar.cancelled) {
                arrayList.add(nm.X2(ki6.a0(null, null, 2131749445, replace2, replace)));
            }
            if (!z && (decVar.flags & 16) != 0) {
                arrayList.add(nm.X2(ki6.a0(null, null, 2131749446, d28.n(decVar.buyer_refund).replace(' ', (char) 160))));
            }
            if (decVar.cancelled && (decVar.flags & 32) != 0) {
                long j = decVar.fine;
                if (j > 0) {
                    arrayList.add(nm.X2(ki6.a0(null, null, 2131749447, d28.n(j).replace(' ', (char) 160))));
                }
            }
        } else if (z) {
            arrayList.add(ki6.M0(2131749444, null));
            arrayList.add(nm.X2(ki6.a0(null, null, 2131749442, replace, replace2)));
        } else if (decVar.declined) {
            arrayList.add(ki6.M0(2131749443, null));
        }
        if (arrayList.isEmpty()) {
            return t(decVar);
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

    public static void r(u41 u41Var) {
        if (u41Var == null) {
            u41Var = h();
        }
        du2.v(null, 2131749473, u41Var, R.raw.error, 36);
    }

    public static void s(int i, TL_stars.StarGift starGift) {
        nm.h3(new f18(i, starGift != null ? d28.j(starGift) : ""));
    }

    public static SpannableStringBuilder t(dec decVar) {
        TL_stars.StarGift starGift = decVar.gift;
        String replace = (starGift != null ? d28.j(starGift) : "").replace(' ', (char) 160);
        String replace2 = d28.n(decVar.amount).replace(' ', (char) 160);
        boolean z = decVar.accepted || decVar.settled;
        boolean z2 = decVar.buyer;
        if (z2) {
            if (z) {
                return nm.X2(ki6.a0(null, null, 2131749449, replace2, replace));
            }
            if (decVar.declined) {
                return nm.X2(ki6.a0(null, null, 2131749448, replace2, replace));
            }
            if (decVar.cancelled) {
                return nm.X2(ki6.a0(null, null, 2131749445, replace2, replace));
            }
        } else if (z) {
            return nm.X2(ki6.a0(null, null, 2131749442, replace, replace2));
        }
        int i = decVar.declined ? 2131749416 : decVar.cancelled ? 2131749417 : decVar.expired ? z2 ? 2131749415 : 2131749418 : 0;
        return i == 0 ? d(decVar) : nm.X2(ki6.a0(null, null, i, replace2, replace));
    }
}
