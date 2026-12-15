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

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public abstract class d18 {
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
        rv7.e().k(rv7.M3, new Object[0]);
    }

    public static SpannableStringBuilder d(TLRPC.TL_messageActionStarGiftOnchainOffer tL_messageActionStarGiftOnchainOffer) {
        TL_stars.StarGift starGift = tL_messageActionStarGiftOnchainOffer.gift;
        String replace = (starGift != null ? v18.j(starGift) : "").replace(' ', (char) 160);
        String replace2 = v18.n(tL_messageActionStarGiftOnchainOffer.amount).replace(' ', (char) 160);
        if (tL_messageActionStarGiftOnchainOffer.buyer) {
            return bm.V2(hi6.a0(null, null, 2131749508, replace2, replace));
        }
        String z = v18.z(tL_messageActionStarGiftOnchainOffer.amount);
        String replace3 = z == null ? null : z.replace(' ', (char) 160);
        return bm.V2(replace3 != null ? hi6.a0(null, null, 2131749519, replace2, replace3, replace) : hi6.a0(null, null, 2131749518, replace2, replace));
    }

    public static void e(final int i, final int i2, final m41 m41Var, final q08 q08Var, final yxb yxbVar, final Context context, final TLRPC.TL_messageActionStarGiftOnchainOffer tL_messageActionStarGiftOnchainOffer) {
        if (k(i, tL_messageActionStarGiftOnchainOffer.offer_id)) {
            r(m41Var);
            return;
        }
        if (m(i, tL_messageActionStarGiftOnchainOffer.offer_id)) {
            return;
        }
        TL_stars.StarGift starGift = tL_messageActionStarGiftOnchainOffer.gift;
        String j = starGift != null ? v18.j(starGift) : "";
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, yxbVar, context);
        String M0 = hi6.M0(2131749531, null);
        de deVar = alertDialog$Builder.a;
        deVar.S = M0;
        deVar.U = bm.V2(hi6.a0(null, null, 2131749532, v18.n(tL_messageActionStarGiftOnchainOffer.amount), j));
        alertDialog$Builder.g(hi6.M0(2131752564, null), null);
        alertDialog$Builder.j(hi6.M0(2131749533, null), new vd() { // from class: c18
            @Override // vd
            public final void o(de deVar2, int i3) {
                TLRPC.TL_messageActionStarGiftOnchainOffer tL_messageActionStarGiftOnchainOffer2 = tL_messageActionStarGiftOnchainOffer;
                long j2 = tL_messageActionStarGiftOnchainOffer2.offer_id;
                int i4 = i;
                boolean k = d18.k(i4, j2);
                m41 m41Var2 = m41Var;
                if (k) {
                    d18.r(m41Var2);
                    return;
                }
                if (d18.m(i4, tL_messageActionStarGiftOnchainOffer2.offer_id)) {
                    return;
                }
                String a2 = d18.a(i4, tL_messageActionStarGiftOnchainOffer2.offer_id);
                d18.c.put(a2, Long.valueOf(SystemClock.elapsedRealtime() + 30000));
                d18.c();
                TL_stars.declineStarGiftOnchainOffer declinestargiftonchainoffer = new TL_stars.declineStarGiftOnchainOffer();
                declinestargiftonchainoffer.offer_msg_id = i2;
                ConnectionsManager.getInstance(i4).sendRequestTyped(declinestargiftonchainoffer, new tc((byte) 0), new fb5(a2, i4, q08Var, context, yxbVar, m41Var2));
            }
        });
        alertDialog$Builder.c(-1);
        alertDialog$Builder.o();
    }

    public static void f(Activity activity, int i, int i2, TLRPC.TL_messageActionStarGiftOnchainOffer tL_messageActionStarGiftOnchainOffer, yxb yxbVar, m41 m41Var) {
        e(i, i2, m41Var, null, yxbVar, activity, tL_messageActionStarGiftOnchainOffer);
    }

    public static void g(long j) {
        a.remove(Long.valueOf(j));
        b.remove(Long.valueOf(j));
        c();
    }

    public static m41 h() {
        e S = LaunchActivity.S();
        return S != null ? m41.b0(S) : m41.Y();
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

    public static w85 p(Context context, yxb yxbVar, m41 m41Var, int i, TL_stars.TL_payments_starGiftOnchainOfferTx tL_payments_starGiftOnchainOfferTx) {
        try {
            return w85.b(tL_payments_starGiftOnchainOfferTx.message);
        } catch (Exception e) {
            bg4.g(e, true);
            v18.v(context, i, yxbVar, m41Var, "WALLET_UNSUPPORTED_SEND_MODE", null);
            return null;
        }
    }

    public static SpannableStringBuilder q(TLRPC.TL_messageActionStarGiftOnchainOffer tL_messageActionStarGiftOnchainOffer) {
        ArrayList arrayList = new ArrayList();
        TL_stars.StarGift starGift = tL_messageActionStarGiftOnchainOffer.gift;
        String replace = (starGift != null ? v18.j(starGift) : "").replace(' ', (char) 160);
        String replace2 = v18.n(tL_messageActionStarGiftOnchainOffer.amount).replace(' ', (char) 160);
        boolean z = tL_messageActionStarGiftOnchainOffer.accepted || tL_messageActionStarGiftOnchainOffer.settled;
        if (tL_messageActionStarGiftOnchainOffer.buyer) {
            if (z) {
                arrayList.add(bm.V2(hi6.a0(null, null, 2131749516, replace2, replace)));
            } else if (tL_messageActionStarGiftOnchainOffer.declined) {
                arrayList.add(bm.V2(hi6.a0(null, null, 2131749515, replace2, replace)));
            } else if (tL_messageActionStarGiftOnchainOffer.cancelled) {
                arrayList.add(bm.V2(hi6.a0(null, null, 2131749512, replace2, replace)));
            }
            if (!z && (tL_messageActionStarGiftOnchainOffer.flags & 16) != 0) {
                arrayList.add(bm.V2(hi6.a0(null, null, 2131749513, v18.n(tL_messageActionStarGiftOnchainOffer.buyer_refund).replace(' ', (char) 160))));
            }
            if (tL_messageActionStarGiftOnchainOffer.cancelled && (tL_messageActionStarGiftOnchainOffer.flags & 32) != 0) {
                long j = tL_messageActionStarGiftOnchainOffer.fine;
                if (j > 0) {
                    arrayList.add(bm.V2(hi6.a0(null, null, 2131749514, v18.n(j).replace(' ', (char) 160))));
                }
            }
        } else if (z) {
            arrayList.add(hi6.M0(2131749511, null));
            arrayList.add(bm.V2(hi6.a0(null, null, 2131749509, replace, replace2)));
        } else if (tL_messageActionStarGiftOnchainOffer.declined) {
            arrayList.add(hi6.M0(2131749510, null));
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

    public static void r(m41 m41Var) {
        if (m41Var == null) {
            m41Var = h();
        }
        zu2.u(null, 2131749540, m41Var, R.raw.error, 36);
    }

    public static void s(int i, TL_stars.StarGift starGift) {
        bm.f3(new w08(i, starGift != null ? v18.j(starGift) : ""));
    }

    public static SpannableStringBuilder t(TLRPC.TL_messageActionStarGiftOnchainOffer tL_messageActionStarGiftOnchainOffer) {
        TL_stars.StarGift starGift = tL_messageActionStarGiftOnchainOffer.gift;
        String replace = (starGift != null ? v18.j(starGift) : "").replace(' ', (char) 160);
        String replace2 = v18.n(tL_messageActionStarGiftOnchainOffer.amount).replace(' ', (char) 160);
        boolean z = tL_messageActionStarGiftOnchainOffer.accepted || tL_messageActionStarGiftOnchainOffer.settled;
        boolean z2 = tL_messageActionStarGiftOnchainOffer.buyer;
        if (z2) {
            if (z) {
                return bm.V2(hi6.a0(null, null, 2131749516, replace2, replace));
            }
            if (tL_messageActionStarGiftOnchainOffer.declined) {
                return bm.V2(hi6.a0(null, null, 2131749515, replace2, replace));
            }
            if (tL_messageActionStarGiftOnchainOffer.cancelled) {
                return bm.V2(hi6.a0(null, null, 2131749512, replace2, replace));
            }
        } else if (z) {
            return bm.V2(hi6.a0(null, null, 2131749509, replace, replace2));
        }
        int i = tL_messageActionStarGiftOnchainOffer.declined ? 2131749483 : tL_messageActionStarGiftOnchainOffer.cancelled ? 2131749484 : tL_messageActionStarGiftOnchainOffer.expired ? z2 ? 2131749482 : 2131749485 : 0;
        return i == 0 ? d(tL_messageActionStarGiftOnchainOffer) : bm.V2(hi6.a0(null, null, i, replace2, replace));
    }
}
