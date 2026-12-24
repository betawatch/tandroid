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
import org.telegram.tlgen.TLMethod_payments_declineStarGiftOnchainOffer;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public abstract class g98 {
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
        j38.e().k(j38.P3, new Object[0]);
    }

    public static SpannableStringBuilder d(TLRPC.TL_messageActionStarGiftOnchainOffer tL_messageActionStarGiftOnchainOffer) {
        TL_stars.StarGift starGift = tL_messageActionStarGiftOnchainOffer.gift;
        String replace = (starGift != null ? z98.j(starGift) : "").replace(' ', (char) 160);
        String replace2 = z98.n(tL_messageActionStarGiftOnchainOffer.amount).replace(' ', (char) 160);
        if (tL_messageActionStarGiftOnchainOffer.buyer) {
            return cn.W2(xo6.a0(null, null, 2131749438, replace2, replace));
        }
        String A = z98.A(tL_messageActionStarGiftOnchainOffer.amount);
        String replace3 = A == null ? null : A.replace(' ', (char) 160);
        return cn.W2(replace3 != null ? xo6.a0(null, null, 2131749449, replace2, replace3, replace) : xo6.a0(null, null, 2131749448, replace2, replace));
    }

    public static void e(final int i, final int i2, final d61 d61Var, final t88 t88Var, final h8c h8cVar, final Context context, final TLRPC.TL_messageActionStarGiftOnchainOffer tL_messageActionStarGiftOnchainOffer) {
        if (k(i, tL_messageActionStarGiftOnchainOffer.offer_id)) {
            r(d61Var);
            return;
        }
        if (m(i, tL_messageActionStarGiftOnchainOffer.offer_id)) {
            return;
        }
        TL_stars.StarGift starGift = tL_messageActionStarGiftOnchainOffer.gift;
        String j = starGift != null ? z98.j(starGift) : "";
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, h8cVar, context);
        String M0 = xo6.M0(2131749461, null);
        ef efVar = alertDialog$Builder.a;
        efVar.V = M0;
        efVar.X = cn.W2(xo6.a0(null, null, 2131749462, z98.n(tL_messageActionStarGiftOnchainOffer.amount), j));
        alertDialog$Builder.g(xo6.M0(2131752532, null), null);
        alertDialog$Builder.j(xo6.M0(2131749463, null), new we() { // from class: f98
            @Override // we
            public final void y(ef efVar2, int i3) {
                TLRPC.TL_messageActionStarGiftOnchainOffer tL_messageActionStarGiftOnchainOffer2 = tL_messageActionStarGiftOnchainOffer;
                long j2 = tL_messageActionStarGiftOnchainOffer2.offer_id;
                int i4 = i;
                boolean k = g98.k(i4, j2);
                d61 d61Var2 = d61Var;
                if (k) {
                    g98.r(d61Var2);
                    return;
                }
                if (g98.m(i4, tL_messageActionStarGiftOnchainOffer2.offer_id)) {
                    return;
                }
                String a2 = g98.a(i4, tL_messageActionStarGiftOnchainOffer2.offer_id);
                g98.c.put(a2, Long.valueOf(SystemClock.elapsedRealtime() + 30000));
                g98.c();
                TLMethod_payments_declineStarGiftOnchainOffer tLMethod_payments_declineStarGiftOnchainOffer = new TLMethod_payments_declineStarGiftOnchainOffer();
                tLMethod_payments_declineStarGiftOnchainOffer.offer_msg_id = i2;
                ConnectionsManager.getInstance(i4).sendRequestTyped(tLMethod_payments_declineStarGiftOnchainOffer, new oc((byte) 0), new gh5(a2, i4, t88Var, context, h8cVar, d61Var2));
            }
        });
        alertDialog$Builder.c(-1);
        alertDialog$Builder.o();
    }

    public static void f(Activity activity, int i, int i2, TLRPC.TL_messageActionStarGiftOnchainOffer tL_messageActionStarGiftOnchainOffer, h8c h8cVar, d61 d61Var) {
        e(i, i2, d61Var, null, h8cVar, activity, tL_messageActionStarGiftOnchainOffer);
    }

    public static void g(long j) {
        a.remove(Long.valueOf(j));
        b.remove(Long.valueOf(j));
        c();
    }

    public static d61 h() {
        e T = LaunchActivity.T();
        return T != null ? d61.b0(T) : d61.Y();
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

    public static we5 p(Context context, h8c h8cVar, d61 d61Var, int i, TL_stars.TL_payments_starGiftOnchainOfferTx tL_payments_starGiftOnchainOfferTx) {
        try {
            return we5.b(tL_payments_starGiftOnchainOfferTx.message);
        } catch (Exception e) {
            tk4.g(e, true);
            z98.v(context, i, h8cVar, d61Var, "WALLET_UNSUPPORTED_SEND_MODE", null);
            return null;
        }
    }

    public static SpannableStringBuilder q(TLRPC.TL_messageActionStarGiftOnchainOffer tL_messageActionStarGiftOnchainOffer) {
        ArrayList arrayList = new ArrayList();
        TL_stars.StarGift starGift = tL_messageActionStarGiftOnchainOffer.gift;
        String replace = (starGift != null ? z98.j(starGift) : "").replace(' ', (char) 160);
        String replace2 = z98.n(tL_messageActionStarGiftOnchainOffer.amount).replace(' ', (char) 160);
        boolean z = tL_messageActionStarGiftOnchainOffer.accepted || tL_messageActionStarGiftOnchainOffer.settled;
        if (tL_messageActionStarGiftOnchainOffer.buyer) {
            if (z) {
                arrayList.add(cn.W2(xo6.a0(null, null, 2131749446, replace2, replace)));
            } else if (tL_messageActionStarGiftOnchainOffer.declined) {
                arrayList.add(cn.W2(xo6.a0(null, null, 2131749445, replace2, replace)));
            } else if (tL_messageActionStarGiftOnchainOffer.cancelled) {
                arrayList.add(cn.W2(xo6.a0(null, null, 2131749442, replace2, replace)));
            }
            if (!z && (tL_messageActionStarGiftOnchainOffer.flags & 16) != 0) {
                arrayList.add(cn.W2(xo6.a0(null, null, 2131749443, z98.n(tL_messageActionStarGiftOnchainOffer.buyer_refund).replace(' ', (char) 160))));
            }
            if (tL_messageActionStarGiftOnchainOffer.cancelled && (tL_messageActionStarGiftOnchainOffer.flags & 32) != 0) {
                long j = tL_messageActionStarGiftOnchainOffer.fine;
                if (j > 0) {
                    arrayList.add(cn.W2(xo6.a0(null, null, 2131749444, z98.n(j).replace(' ', (char) 160))));
                }
            }
        } else if (z) {
            arrayList.add(xo6.M0(2131749441, null));
            arrayList.add(cn.W2(xo6.a0(null, null, 2131749439, replace, replace2)));
        } else if (tL_messageActionStarGiftOnchainOffer.declined) {
            arrayList.add(xo6.M0(2131749440, null));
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

    public static void r(d61 d61Var) {
        if (d61Var == null) {
            d61Var = h();
        }
        ax2.v(null, 2131749470, d61Var, R.raw.error, 36);
    }

    public static void s(int i, TL_stars.StarGift starGift) {
        cn.g3(new z88(i, starGift != null ? z98.j(starGift) : ""));
    }

    public static SpannableStringBuilder t(TLRPC.TL_messageActionStarGiftOnchainOffer tL_messageActionStarGiftOnchainOffer) {
        TL_stars.StarGift starGift = tL_messageActionStarGiftOnchainOffer.gift;
        String replace = (starGift != null ? z98.j(starGift) : "").replace(' ', (char) 160);
        String replace2 = z98.n(tL_messageActionStarGiftOnchainOffer.amount).replace(' ', (char) 160);
        boolean z = tL_messageActionStarGiftOnchainOffer.accepted || tL_messageActionStarGiftOnchainOffer.settled;
        boolean z2 = tL_messageActionStarGiftOnchainOffer.buyer;
        if (z2) {
            if (z) {
                return cn.W2(xo6.a0(null, null, 2131749446, replace2, replace));
            }
            if (tL_messageActionStarGiftOnchainOffer.declined) {
                return cn.W2(xo6.a0(null, null, 2131749445, replace2, replace));
            }
            if (tL_messageActionStarGiftOnchainOffer.cancelled) {
                return cn.W2(xo6.a0(null, null, 2131749442, replace2, replace));
            }
        } else if (z) {
            return cn.W2(xo6.a0(null, null, 2131749439, replace, replace2));
        }
        int i = tL_messageActionStarGiftOnchainOffer.declined ? 2131749413 : tL_messageActionStarGiftOnchainOffer.cancelled ? 2131749414 : tL_messageActionStarGiftOnchainOffer.expired ? z2 ? 2131749412 : 2131749415 : 0;
        return i == 0 ? d(tL_messageActionStarGiftOnchainOffer) : cn.W2(xo6.a0(null, null, i, replace2, replace));
    }
}
