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

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public abstract class av7 {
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
        op7.e().k(op7.K3, new Object[0]);
    }

    public static SpannableStringBuilder d(TLRPC.TL_messageActionStarGiftOnchainOffer tL_messageActionStarGiftOnchainOffer) {
        TL_stars.StarGift starGift = tL_messageActionStarGiftOnchainOffer.gift;
        String replace = (starGift != null ? nv7.i(starGift) : "").replace(' ', (char) 160);
        String replace2 = nv7.l(tL_messageActionStarGiftOnchainOffer.amount).replace(' ', (char) 160);
        if (tL_messageActionStarGiftOnchainOffer.buyer) {
            return hm.S2(nd6.a0(null, null, 2131749509, replace2, replace));
        }
        String x = nv7.x(tL_messageActionStarGiftOnchainOffer.amount);
        String replace3 = x == null ? null : x.replace(' ', (char) 160);
        return hm.S2(replace3 != null ? nd6.a0(null, null, 2131749520, replace2, replace3, replace) : nd6.a0(null, null, 2131749519, replace2, replace));
    }

    public static void e(final int i, final int i2, final d41 d41Var, final nu7 nu7Var, final wqb wqbVar, final Context context, final TLRPC.TL_messageActionStarGiftOnchainOffer tL_messageActionStarGiftOnchainOffer) {
        if (k(i, tL_messageActionStarGiftOnchainOffer.offer_id)) {
            r(d41Var);
            return;
        }
        if (m(i, tL_messageActionStarGiftOnchainOffer.offer_id)) {
            return;
        }
        TL_stars.StarGift starGift = tL_messageActionStarGiftOnchainOffer.gift;
        String i3 = starGift != null ? nv7.i(starGift) : "";
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, wqbVar, context);
        String M0 = nd6.M0(2131749532, null);
        ie ieVar = alertDialog$Builder.a;
        ieVar.S = M0;
        ieVar.U = hm.S2(nd6.a0(null, null, 2131749533, nv7.l(tL_messageActionStarGiftOnchainOffer.amount), i3));
        alertDialog$Builder.g(nd6.M0(2131752538, null), null);
        alertDialog$Builder.j(nd6.M0(2131749534, null), new fe() { // from class: zu7
            @Override // fe
            public final void v(ie ieVar2, int i4) {
                TLRPC.TL_messageActionStarGiftOnchainOffer tL_messageActionStarGiftOnchainOffer2 = tL_messageActionStarGiftOnchainOffer;
                long j = tL_messageActionStarGiftOnchainOffer2.offer_id;
                int i5 = i;
                boolean k = av7.k(i5, j);
                d41 d41Var2 = d41Var;
                if (k) {
                    av7.r(d41Var2);
                    return;
                }
                if (av7.m(i5, tL_messageActionStarGiftOnchainOffer2.offer_id)) {
                    return;
                }
                String a2 = av7.a(i5, tL_messageActionStarGiftOnchainOffer2.offer_id);
                av7.c.put(a2, Long.valueOf(SystemClock.elapsedRealtime() + 30000));
                av7.c();
                TL_stars.declineStarGiftOnchainOffer declinestargiftonchainoffer = new TL_stars.declineStarGiftOnchainOffer();
                declinestargiftonchainoffer.offer_msg_id = i2;
                ConnectionsManager.getInstance(i5).sendRequestTyped(declinestargiftonchainoffer, new lc((byte) 0), new t65(a2, i5, nu7Var, context, wqbVar, d41Var2));
            }
        });
        alertDialog$Builder.c(-1);
        alertDialog$Builder.o();
    }

    public static void f(Activity activity, int i, int i2, TLRPC.TL_messageActionStarGiftOnchainOffer tL_messageActionStarGiftOnchainOffer, wqb wqbVar, d41 d41Var) {
        e(i, i2, d41Var, null, wqbVar, activity, tL_messageActionStarGiftOnchainOffer);
    }

    public static void g(long j) {
        a.remove(Long.valueOf(j));
        b.remove(Long.valueOf(j));
        c();
    }

    public static d41 h() {
        e S = LaunchActivity.S();
        return S != null ? d41.b0(S) : d41.Y();
    }

    public static boolean i(int i, TLRPC.TL_messageActionStarGiftOnchainOffer tL_messageActionStarGiftOnchainOffer) {
        boolean z = tL_messageActionStarGiftOnchainOffer.buyer;
        return z ? (!z || tL_messageActionStarGiftOnchainOffer.accepted || tL_messageActionStarGiftOnchainOffer.declined || tL_messageActionStarGiftOnchainOffer.cancelled || tL_messageActionStarGiftOnchainOffer.expired || tL_messageActionStarGiftOnchainOffer.settled || tL_messageActionStarGiftOnchainOffer.cancelling) ? false : true : n(i, tL_messageActionStarGiftOnchainOffer);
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

    public static boolean n(int i, TLRPC.TL_messageActionStarGiftOnchainOffer tL_messageActionStarGiftOnchainOffer) {
        return (tL_messageActionStarGiftOnchainOffer.accepted || tL_messageActionStarGiftOnchainOffer.declined || tL_messageActionStarGiftOnchainOffer.cancelled || tL_messageActionStarGiftOnchainOffer.expired || tL_messageActionStarGiftOnchainOffer.settled || tL_messageActionStarGiftOnchainOffer.cancelling || tL_messageActionStarGiftOnchainOffer.expires_at <= ConnectionsManager.getInstance(i).getCurrentTime()) ? false : true;
    }

    public static boolean o(TLRPC.Message message) {
        TLRPC.MessageReplyHeader messageReplyHeader;
        return (message == null || !(message.action instanceof TLRPC.TL_messageActionStarGiftOnchainOffer) || (messageReplyHeader = message.reply_to) == null || messageReplyHeader.reply_to_msg_id == 0) ? false : true;
    }

    public static t45 p(Context context, wqb wqbVar, d41 d41Var, int i, TL_stars.TL_payments_starGiftOnchainOfferTx tL_payments_starGiftOnchainOfferTx) {
        try {
            return t45.b(tL_payments_starGiftOnchainOfferTx.message);
        } catch (Exception e) {
            fd4.g(e, true);
            nv7.t(context, i, wqbVar, d41Var, "WALLET_UNSUPPORTED_SEND_MODE", null);
            return null;
        }
    }

    public static SpannableStringBuilder q(TLRPC.TL_messageActionStarGiftOnchainOffer tL_messageActionStarGiftOnchainOffer) {
        ArrayList arrayList = new ArrayList();
        TL_stars.StarGift starGift = tL_messageActionStarGiftOnchainOffer.gift;
        String replace = (starGift != null ? nv7.i(starGift) : "").replace(' ', (char) 160);
        String replace2 = nv7.l(tL_messageActionStarGiftOnchainOffer.amount).replace(' ', (char) 160);
        boolean z = tL_messageActionStarGiftOnchainOffer.accepted || tL_messageActionStarGiftOnchainOffer.settled;
        if (tL_messageActionStarGiftOnchainOffer.buyer) {
            if (z) {
                arrayList.add(hm.S2(nd6.a0(null, null, 2131749517, replace2, replace)));
            } else if (tL_messageActionStarGiftOnchainOffer.declined) {
                arrayList.add(hm.S2(nd6.a0(null, null, 2131749516, replace2, replace)));
            } else if (tL_messageActionStarGiftOnchainOffer.cancelled) {
                arrayList.add(hm.S2(nd6.a0(null, null, 2131749513, replace2, replace)));
            }
            if (!z && (tL_messageActionStarGiftOnchainOffer.flags & 16) != 0) {
                arrayList.add(hm.S2(nd6.a0(null, null, 2131749514, nv7.l(tL_messageActionStarGiftOnchainOffer.buyer_refund).replace(' ', (char) 160))));
            }
            if (tL_messageActionStarGiftOnchainOffer.cancelled && (tL_messageActionStarGiftOnchainOffer.flags & 32) != 0) {
                long j = tL_messageActionStarGiftOnchainOffer.fine;
                if (j > 0) {
                    arrayList.add(hm.S2(nd6.a0(null, null, 2131749515, nv7.l(j).replace(' ', (char) 160))));
                }
            }
        } else if (z) {
            arrayList.add(nd6.M0(2131749512, null));
            arrayList.add(hm.S2(nd6.a0(null, null, 2131749510, replace, replace2)));
        } else if (tL_messageActionStarGiftOnchainOffer.declined) {
            arrayList.add(nd6.M0(2131749511, null));
        }
        if (arrayList.isEmpty()) {
            return t(tL_messageActionStarGiftOnchainOffer);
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
        ht2.v(null, 2131749541, d41Var, R.raw.error, 36);
    }

    public static void s(int i, TL_stars.StarGift starGift) {
        hm.c3(new tu7(i, starGift != null ? nv7.i(starGift) : ""));
    }

    public static SpannableStringBuilder t(TLRPC.TL_messageActionStarGiftOnchainOffer tL_messageActionStarGiftOnchainOffer) {
        TL_stars.StarGift starGift = tL_messageActionStarGiftOnchainOffer.gift;
        String replace = (starGift != null ? nv7.i(starGift) : "").replace(' ', (char) 160);
        String replace2 = nv7.l(tL_messageActionStarGiftOnchainOffer.amount).replace(' ', (char) 160);
        boolean z = tL_messageActionStarGiftOnchainOffer.accepted || tL_messageActionStarGiftOnchainOffer.settled;
        boolean z2 = tL_messageActionStarGiftOnchainOffer.buyer;
        if (z2) {
            if (z) {
                return hm.S2(nd6.a0(null, null, 2131749517, replace2, replace));
            }
            if (tL_messageActionStarGiftOnchainOffer.declined) {
                return hm.S2(nd6.a0(null, null, 2131749516, replace2, replace));
            }
            if (tL_messageActionStarGiftOnchainOffer.cancelled) {
                return hm.S2(nd6.a0(null, null, 2131749513, replace2, replace));
            }
        } else if (z) {
            return hm.S2(nd6.a0(null, null, 2131749510, replace, replace2));
        }
        int i = tL_messageActionStarGiftOnchainOffer.declined ? 2131749484 : tL_messageActionStarGiftOnchainOffer.cancelled ? 2131749485 : tL_messageActionStarGiftOnchainOffer.expired ? z2 ? 2131749483 : 2131749486 : 0;
        return i == 0 ? d(tL_messageActionStarGiftOnchainOffer) : hm.S2(nd6.a0(null, null, i, replace2, replace));
    }
}
