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

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public abstract class j88 {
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
        v28.e().k(v28.P3, new Object[0]);
    }

    public static SpannableStringBuilder d(TLRPC.TL_messageActionStarGiftOnchainOffer tL_messageActionStarGiftOnchainOffer) {
        TL_stars.StarGift starGift = tL_messageActionStarGiftOnchainOffer.gift;
        String replace = (starGift != null ? b98.j(starGift) : "").replace(' ', (char) 160);
        String replace2 = b98.n(tL_messageActionStarGiftOnchainOffer.amount).replace(' ', (char) 160);
        if (tL_messageActionStarGiftOnchainOffer.buyer) {
            return cn.W2(uo6.a0(null, null, 2131749441, replace2, replace));
        }
        String A = b98.A(tL_messageActionStarGiftOnchainOffer.amount);
        String replace3 = A == null ? null : A.replace(' ', (char) 160);
        return cn.W2(replace3 != null ? uo6.a0(null, null, 2131749452, replace2, replace3, replace) : uo6.a0(null, null, 2131749451, replace2, replace));
    }

    public static void e(final int i, final int i2, final b61 b61Var, final w78 w78Var, final z6c z6cVar, final Context context, final TLRPC.TL_messageActionStarGiftOnchainOffer tL_messageActionStarGiftOnchainOffer) {
        if (k(i, tL_messageActionStarGiftOnchainOffer.offer_id)) {
            r(b61Var);
            return;
        }
        if (m(i, tL_messageActionStarGiftOnchainOffer.offer_id)) {
            return;
        }
        TL_stars.StarGift starGift = tL_messageActionStarGiftOnchainOffer.gift;
        String j = starGift != null ? b98.j(starGift) : "";
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, z6cVar, context);
        String M0 = uo6.M0(2131749464, null);
        ef efVar = alertDialog$Builder.a;
        efVar.V = M0;
        efVar.X = cn.W2(uo6.a0(null, null, 2131749465, b98.n(tL_messageActionStarGiftOnchainOffer.amount), j));
        alertDialog$Builder.g(uo6.M0(2131752532, null), null);
        alertDialog$Builder.j(uo6.M0(2131749466, null), new we() { // from class: i88
            @Override // we
            public final void y(ef efVar2, int i3) {
                TLRPC.TL_messageActionStarGiftOnchainOffer tL_messageActionStarGiftOnchainOffer2 = tL_messageActionStarGiftOnchainOffer;
                long j2 = tL_messageActionStarGiftOnchainOffer2.offer_id;
                int i4 = i;
                boolean k = j88.k(i4, j2);
                b61 b61Var2 = b61Var;
                if (k) {
                    j88.r(b61Var2);
                    return;
                }
                if (j88.m(i4, tL_messageActionStarGiftOnchainOffer2.offer_id)) {
                    return;
                }
                String a2 = j88.a(i4, tL_messageActionStarGiftOnchainOffer2.offer_id);
                j88.c.put(a2, Long.valueOf(SystemClock.elapsedRealtime() + 30000));
                j88.c();
                TLMethod_payments_declineStarGiftOnchainOffer tLMethod_payments_declineStarGiftOnchainOffer = new TLMethod_payments_declineStarGiftOnchainOffer();
                tLMethod_payments_declineStarGiftOnchainOffer.offer_msg_id = i2;
                ConnectionsManager.getInstance(i4).sendRequestTyped(tLMethod_payments_declineStarGiftOnchainOffer, new oc((byte) 0), new ch5(a2, i4, w78Var, context, z6cVar, b61Var2));
            }
        });
        alertDialog$Builder.c(-1);
        alertDialog$Builder.o();
    }

    public static void f(Activity activity, int i, int i2, TLRPC.TL_messageActionStarGiftOnchainOffer tL_messageActionStarGiftOnchainOffer, z6c z6cVar, b61 b61Var) {
        e(i, i2, b61Var, null, z6cVar, activity, tL_messageActionStarGiftOnchainOffer);
    }

    public static void g(long j) {
        a.remove(Long.valueOf(j));
        b.remove(Long.valueOf(j));
        c();
    }

    public static b61 h() {
        e T = LaunchActivity.T();
        return T != null ? b61.b0(T) : b61.Y();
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

    public static se5 p(Context context, z6c z6cVar, b61 b61Var, int i, TL_stars.TL_payments_starGiftOnchainOfferTx tL_payments_starGiftOnchainOfferTx) {
        try {
            return se5.b(tL_payments_starGiftOnchainOfferTx.message);
        } catch (Exception e) {
            rk4.g(e, true);
            b98.v(context, i, z6cVar, b61Var, "WALLET_UNSUPPORTED_SEND_MODE", null);
            return null;
        }
    }

    public static SpannableStringBuilder q(TLRPC.TL_messageActionStarGiftOnchainOffer tL_messageActionStarGiftOnchainOffer) {
        ArrayList arrayList = new ArrayList();
        TL_stars.StarGift starGift = tL_messageActionStarGiftOnchainOffer.gift;
        String replace = (starGift != null ? b98.j(starGift) : "").replace(' ', (char) 160);
        String replace2 = b98.n(tL_messageActionStarGiftOnchainOffer.amount).replace(' ', (char) 160);
        boolean z = tL_messageActionStarGiftOnchainOffer.accepted || tL_messageActionStarGiftOnchainOffer.settled;
        if (tL_messageActionStarGiftOnchainOffer.buyer) {
            if (z) {
                arrayList.add(cn.W2(uo6.a0(null, null, 2131749449, replace2, replace)));
            } else if (tL_messageActionStarGiftOnchainOffer.declined) {
                arrayList.add(cn.W2(uo6.a0(null, null, 2131749448, replace2, replace)));
            } else if (tL_messageActionStarGiftOnchainOffer.cancelled) {
                arrayList.add(cn.W2(uo6.a0(null, null, 2131749445, replace2, replace)));
            }
            if (!z && (tL_messageActionStarGiftOnchainOffer.flags & 16) != 0) {
                arrayList.add(cn.W2(uo6.a0(null, null, 2131749446, b98.n(tL_messageActionStarGiftOnchainOffer.buyer_refund).replace(' ', (char) 160))));
            }
            if (tL_messageActionStarGiftOnchainOffer.cancelled && (tL_messageActionStarGiftOnchainOffer.flags & 32) != 0) {
                long j = tL_messageActionStarGiftOnchainOffer.fine;
                if (j > 0) {
                    arrayList.add(cn.W2(uo6.a0(null, null, 2131749447, b98.n(j).replace(' ', (char) 160))));
                }
            }
        } else if (z) {
            arrayList.add(uo6.M0(2131749444, null));
            arrayList.add(cn.W2(uo6.a0(null, null, 2131749442, replace, replace2)));
        } else if (tL_messageActionStarGiftOnchainOffer.declined) {
            arrayList.add(uo6.M0(2131749443, null));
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

    public static void r(b61 b61Var) {
        if (b61Var == null) {
            b61Var = h();
        }
        yw2.v(null, 2131749473, b61Var, R.raw.error, 36);
    }

    public static void s(int i, TL_stars.StarGift starGift) {
        cn.g3(new c88(i, starGift != null ? b98.j(starGift) : ""));
    }

    public static SpannableStringBuilder t(TLRPC.TL_messageActionStarGiftOnchainOffer tL_messageActionStarGiftOnchainOffer) {
        TL_stars.StarGift starGift = tL_messageActionStarGiftOnchainOffer.gift;
        String replace = (starGift != null ? b98.j(starGift) : "").replace(' ', (char) 160);
        String replace2 = b98.n(tL_messageActionStarGiftOnchainOffer.amount).replace(' ', (char) 160);
        boolean z = tL_messageActionStarGiftOnchainOffer.accepted || tL_messageActionStarGiftOnchainOffer.settled;
        boolean z2 = tL_messageActionStarGiftOnchainOffer.buyer;
        if (z2) {
            if (z) {
                return cn.W2(uo6.a0(null, null, 2131749449, replace2, replace));
            }
            if (tL_messageActionStarGiftOnchainOffer.declined) {
                return cn.W2(uo6.a0(null, null, 2131749448, replace2, replace));
            }
            if (tL_messageActionStarGiftOnchainOffer.cancelled) {
                return cn.W2(uo6.a0(null, null, 2131749445, replace2, replace));
            }
        } else if (z) {
            return cn.W2(uo6.a0(null, null, 2131749442, replace, replace2));
        }
        int i = tL_messageActionStarGiftOnchainOffer.declined ? 2131749416 : tL_messageActionStarGiftOnchainOffer.cancelled ? 2131749417 : tL_messageActionStarGiftOnchainOffer.expired ? z2 ? 2131749415 : 2131749418 : 0;
        return i == 0 ? d(tL_messageActionStarGiftOnchainOffer) : cn.W2(uo6.a0(null, null, i, replace2, replace));
    }
}
