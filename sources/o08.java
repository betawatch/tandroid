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

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public abstract class o08 {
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
        dv7.e().k(dv7.M3, new Object[0]);
    }

    public static SpannableStringBuilder d(TLRPC.TL_messageActionStarGiftOnchainOffer tL_messageActionStarGiftOnchainOffer) {
        TL_stars.StarGift starGift = tL_messageActionStarGiftOnchainOffer.gift;
        String replace = (starGift != null ? b18.j(starGift) : "").replace(' ', (char) 160);
        String replace2 = b18.m(tL_messageActionStarGiftOnchainOffer.amount).replace(' ', (char) 160);
        if (tL_messageActionStarGiftOnchainOffer.buyer) {
            return bm.V2(kh6.a0(null, null, 2131749525, replace2, replace));
        }
        String y = b18.y(tL_messageActionStarGiftOnchainOffer.amount);
        String replace3 = y == null ? null : y.replace(' ', (char) 160);
        return bm.V2(replace3 != null ? kh6.a0(null, null, 2131749536, replace2, replace3, replace) : kh6.a0(null, null, 2131749535, replace2, replace));
    }

    public static void e(final int i, final int i2, final m41 m41Var, final b08 b08Var, final iwb iwbVar, final Context context, final TLRPC.TL_messageActionStarGiftOnchainOffer tL_messageActionStarGiftOnchainOffer) {
        if (k(i, tL_messageActionStarGiftOnchainOffer.offer_id)) {
            r(m41Var);
            return;
        }
        if (m(i, tL_messageActionStarGiftOnchainOffer.offer_id)) {
            return;
        }
        TL_stars.StarGift starGift = tL_messageActionStarGiftOnchainOffer.gift;
        String j = starGift != null ? b18.j(starGift) : "";
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, iwbVar, context);
        String M0 = kh6.M0(2131749548, null);
        de deVar = alertDialog$Builder.a;
        deVar.S = M0;
        deVar.U = bm.V2(kh6.a0(null, null, 2131749549, b18.m(tL_messageActionStarGiftOnchainOffer.amount), j));
        alertDialog$Builder.g(kh6.M0(2131752563, null), null);
        alertDialog$Builder.j(kh6.M0(2131749550, null), new vd() { // from class: n08
            @Override // vd
            public final void m(de deVar2, int i3) {
                TLRPC.TL_messageActionStarGiftOnchainOffer tL_messageActionStarGiftOnchainOffer2 = tL_messageActionStarGiftOnchainOffer;
                long j2 = tL_messageActionStarGiftOnchainOffer2.offer_id;
                int i4 = i;
                boolean k = o08.k(i4, j2);
                m41 m41Var2 = m41Var;
                if (k) {
                    o08.r(m41Var2);
                    return;
                }
                if (o08.m(i4, tL_messageActionStarGiftOnchainOffer2.offer_id)) {
                    return;
                }
                String a2 = o08.a(i4, tL_messageActionStarGiftOnchainOffer2.offer_id);
                o08.c.put(a2, Long.valueOf(SystemClock.elapsedRealtime() + 30000));
                o08.c();
                TL_stars.declineStarGiftOnchainOffer declinestargiftonchainoffer = new TL_stars.declineStarGiftOnchainOffer();
                declinestargiftonchainoffer.offer_msg_id = i2;
                ConnectionsManager.getInstance(i4).sendRequestTyped(declinestargiftonchainoffer, new tc((byte) 0), new na5(a2, i4, b08Var, context, iwbVar, m41Var2));
            }
        });
        alertDialog$Builder.c(-1);
        alertDialog$Builder.o();
    }

    public static void f(Activity activity, int i, int i2, TLRPC.TL_messageActionStarGiftOnchainOffer tL_messageActionStarGiftOnchainOffer, iwb iwbVar, m41 m41Var) {
        e(i, i2, m41Var, null, iwbVar, activity, tL_messageActionStarGiftOnchainOffer);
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

    public static f85 p(Context context, iwb iwbVar, m41 m41Var, int i, TL_stars.TL_payments_starGiftOnchainOfferTx tL_payments_starGiftOnchainOfferTx) {
        try {
            return f85.b(tL_payments_starGiftOnchainOfferTx.message);
        } catch (Exception e) {
            mf4.g(e, true);
            b18.u(context, i, iwbVar, m41Var, "WALLET_UNSUPPORTED_SEND_MODE", null);
            return null;
        }
    }

    public static SpannableStringBuilder q(TLRPC.TL_messageActionStarGiftOnchainOffer tL_messageActionStarGiftOnchainOffer) {
        ArrayList arrayList = new ArrayList();
        TL_stars.StarGift starGift = tL_messageActionStarGiftOnchainOffer.gift;
        String replace = (starGift != null ? b18.j(starGift) : "").replace(' ', (char) 160);
        String replace2 = b18.m(tL_messageActionStarGiftOnchainOffer.amount).replace(' ', (char) 160);
        boolean z = tL_messageActionStarGiftOnchainOffer.accepted || tL_messageActionStarGiftOnchainOffer.settled;
        if (tL_messageActionStarGiftOnchainOffer.buyer) {
            if (z) {
                arrayList.add(bm.V2(kh6.a0(null, null, 2131749533, replace2, replace)));
            } else if (tL_messageActionStarGiftOnchainOffer.declined) {
                arrayList.add(bm.V2(kh6.a0(null, null, 2131749532, replace2, replace)));
            } else if (tL_messageActionStarGiftOnchainOffer.cancelled) {
                arrayList.add(bm.V2(kh6.a0(null, null, 2131749529, replace2, replace)));
            }
            if (!z && (tL_messageActionStarGiftOnchainOffer.flags & 16) != 0) {
                arrayList.add(bm.V2(kh6.a0(null, null, 2131749530, b18.m(tL_messageActionStarGiftOnchainOffer.buyer_refund).replace(' ', (char) 160))));
            }
            if (tL_messageActionStarGiftOnchainOffer.cancelled && (tL_messageActionStarGiftOnchainOffer.flags & 32) != 0) {
                long j = tL_messageActionStarGiftOnchainOffer.fine;
                if (j > 0) {
                    arrayList.add(bm.V2(kh6.a0(null, null, 2131749531, b18.m(j).replace(' ', (char) 160))));
                }
            }
        } else if (z) {
            arrayList.add(kh6.M0(2131749528, null));
            arrayList.add(bm.V2(kh6.a0(null, null, 2131749526, replace, replace2)));
        } else if (tL_messageActionStarGiftOnchainOffer.declined) {
            arrayList.add(kh6.M0(2131749527, null));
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
        lu2.u(null, 2131749557, m41Var, R.raw.error, 36);
    }

    public static void s(int i, TL_stars.StarGift starGift) {
        bm.f3(new h08(i, starGift != null ? b18.j(starGift) : ""));
    }

    public static SpannableStringBuilder t(TLRPC.TL_messageActionStarGiftOnchainOffer tL_messageActionStarGiftOnchainOffer) {
        TL_stars.StarGift starGift = tL_messageActionStarGiftOnchainOffer.gift;
        String replace = (starGift != null ? b18.j(starGift) : "").replace(' ', (char) 160);
        String replace2 = b18.m(tL_messageActionStarGiftOnchainOffer.amount).replace(' ', (char) 160);
        boolean z = tL_messageActionStarGiftOnchainOffer.accepted || tL_messageActionStarGiftOnchainOffer.settled;
        boolean z2 = tL_messageActionStarGiftOnchainOffer.buyer;
        if (z2) {
            if (z) {
                return bm.V2(kh6.a0(null, null, 2131749533, replace2, replace));
            }
            if (tL_messageActionStarGiftOnchainOffer.declined) {
                return bm.V2(kh6.a0(null, null, 2131749532, replace2, replace));
            }
            if (tL_messageActionStarGiftOnchainOffer.cancelled) {
                return bm.V2(kh6.a0(null, null, 2131749529, replace2, replace));
            }
        } else if (z) {
            return bm.V2(kh6.a0(null, null, 2131749526, replace, replace2));
        }
        int i = tL_messageActionStarGiftOnchainOffer.declined ? 2131749500 : tL_messageActionStarGiftOnchainOffer.cancelled ? 2131749501 : tL_messageActionStarGiftOnchainOffer.expired ? z2 ? 2131749499 : 2131749502 : 0;
        return i == 0 ? d(tL_messageActionStarGiftOnchainOffer) : bm.V2(kh6.a0(null, null, i, replace2, replace));
    }
}
