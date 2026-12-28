// default package

import android.text.TextUtils;
import java.util.Locale;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public abstract class n6f {
    public static boolean A(long j) {
        return j == 708513 || j == 1271266957;
    }

    public static boolean B(qzc qzcVar) {
        if (qzcVar == null) {
            return false;
        }
        long j = qzcVar.id;
        return j == 708513 || j == 1271266957;
    }

    public static boolean C(long j) {
        return j == 333000 || j == 777000 || j == 42777;
    }

    public static boolean D(qzc qzcVar) {
        if (qzcVar != null) {
            return (qzcVar instanceof TLRPC.TL_userSelf_old3) || qzcVar.self;
        }
        return false;
    }

    public static boolean a(rzc rzcVar, slc slcVar) {
        if (slcVar instanceof tlc) {
            if (rzcVar.contact_require_premium || rzcVar.send_paid_messages_stars != 0) {
                rzcVar.contact_require_premium = false;
                rzcVar.flags2 &= -16385;
                rzcVar.send_paid_messages_stars = 0L;
                return true;
            }
        } else if (slcVar instanceof vlc) {
            if (!rzcVar.contact_require_premium || rzcVar.send_paid_messages_stars != 0) {
                rzcVar.contact_require_premium = true;
                rzcVar.flags2 &= -16385;
                rzcVar.send_paid_messages_stars = 0L;
                return true;
            }
        } else if (slcVar instanceof ulc) {
            long j = ((ulc) slcVar).stars_amount;
            if (rzcVar.contact_require_premium || rzcVar.send_paid_messages_stars != j) {
                rzcVar.contact_require_premium = false;
                rzcVar.flags2 |= TLObject.FLAG_14;
                rzcVar.send_paid_messages_stars = j;
                return true;
            }
        }
        return false;
    }

    public static boolean b(long j) {
        return c(gj7.w1(b6f.w0).c2(j));
    }

    public static boolean c(rzc rzcVar) {
        lyb lybVar;
        return rzcVar != null && rzcVar.id != b6f.h(b6f.w0).e() && (lybVar = rzcVar.disallowed_stargifts) != null && lybVar.disallow_limited_stargifts && lybVar.disallow_unlimited_stargifts && lybVar.disallow_unique_stargifts && lybVar.disallow_premium_gifts;
    }

    public static boolean d(slc slcVar, slc slcVar2) {
        if (slcVar instanceof tlc) {
            slcVar = null;
        }
        if (slcVar2 instanceof tlc) {
            slcVar2 = null;
        }
        if (slcVar == null) {
            if (slcVar2 == null) {
                return true;
            }
        } else if (slcVar2 != null) {
            if ((slcVar instanceof vlc) && (slcVar2 instanceof vlc)) {
                return true;
            }
            return (slcVar instanceof ulc) && (slcVar2 instanceof ulc) && ((ulc) slcVar).stars_amount == ((ulc) slcVar2).stars_amount;
        }
        return false;
    }

    public static String e(qzc qzcVar) {
        String p = p(qzcVar);
        if (p != null) {
            String lowerCase = p.toLowerCase(Locale.ROOT);
            if (lowerCase.endsWith("agent")) {
                return ki6.M0(2131752887, null);
            }
            if (lowerCase.endsWith("game")) {
                return ki6.M0(2131752885, null);
            }
            if (lowerCase.endsWith("app")) {
                return ki6.M0(2131752886, null);
            }
            if (lowerCase.endsWith("ai")) {
                return ki6.M0(2131752888, null);
            }
            if (lowerCase.endsWith("gay")) {
                return ki6.M0(2131752884, null);
            }
        }
        return ki6.M0(2131753111, null);
    }

    public static int f(qzc qzcVar) {
        if (qzcVar == null) {
            return 0;
        }
        TLRPC.PeerColor peerColor = qzcVar.color;
        return (!(peerColor instanceof TLRPC.TL_peerColor) || (peerColor.flags & 1) == 0) ? (int) (qzcVar.id % 7) : peerColor.color;
    }

    public static long g(qzc qzcVar) {
        if (qzcVar == null) {
            return 0L;
        }
        TLRPC.PeerColor peerColor = qzcVar.color;
        if (!(peerColor instanceof TLRPC.TL_peerColor) || (peerColor.flags & 2) == 0) {
            return 0L;
        }
        return peerColor.background_emoji_id;
    }

    public static Long h(qzc qzcVar) {
        if (qzcVar == null) {
            return null;
        }
        return i(qzcVar.emoji_status);
    }

    public static Long i(TLRPC.EmojiStatus emojiStatus) {
        if (emojiStatus == null) {
            return null;
        }
        if (emojiStatus instanceof TLRPC.TL_emojiStatus) {
            TLRPC.TL_emojiStatus tL_emojiStatus = (TLRPC.TL_emojiStatus) emojiStatus;
            if ((tL_emojiStatus.flags & 1) == 0 || tL_emojiStatus.until > ((int) (System.currentTimeMillis() / 1000))) {
                return Long.valueOf(tL_emojiStatus.document_id);
            }
            return null;
        }
        if (!(emojiStatus instanceof TLRPC.TL_emojiStatusCollectible)) {
            return null;
        }
        TLRPC.TL_emojiStatusCollectible tL_emojiStatusCollectible = (TLRPC.TL_emojiStatusCollectible) emojiStatus;
        if ((tL_emojiStatusCollectible.flags & 1) == 0 || tL_emojiStatusCollectible.until > ((int) (System.currentTimeMillis() / 1000))) {
            return Long.valueOf(tL_emojiStatusCollectible.document_id);
        }
        return null;
    }

    public static String j(qzc qzcVar) {
        return k(qzcVar, true);
    }

    public static String k(qzc qzcVar, boolean z) {
        if (qzcVar == null || z(qzcVar)) {
            return "DELETED";
        }
        String str = qzcVar.first_name;
        if (TextUtils.isEmpty(str)) {
            str = qzcVar.last_name;
        } else if (!z && str.length() <= 2) {
            return hx2.m(0, qzcVar.first_name, qzcVar.last_name);
        }
        return !TextUtils.isEmpty(str) ? str : ki6.M0(2131748970, null);
    }

    public static String l(qzc qzcVar) {
        if (qzcVar == null || z(qzcVar)) {
            return ki6.M0(2131748970, null);
        }
        String str = qzcVar.first_name;
        if (TextUtils.isEmpty(str)) {
            str = qzcVar.last_name;
        }
        if (str == null) {
            return ki6.M0(2131748970, null);
        }
        int indexOf = str.indexOf(" ", 2);
        return indexOf >= 0 ? str.substring(0, indexOf) : str;
    }

    public static long m(qzc qzcVar) {
        TLRPC.PeerColor peerColor = qzcVar.profile_color;
        if (!(peerColor instanceof TLRPC.TL_peerColor) || (peerColor.flags & 2) == 0) {
            return 0L;
        }
        return peerColor.background_emoji_id;
    }

    public static int n(qzc qzcVar) {
        if (qzcVar == null) {
            return 0;
        }
        TLRPC.PeerColor peerColor = qzcVar.profile_color;
        if (!(peerColor instanceof TLRPC.TL_peerColor) || (peerColor.flags & 1) == 0) {
            return -1;
        }
        return peerColor.color;
    }

    public static long o(qzc qzcVar) {
        if (qzcVar == null) {
            return 0L;
        }
        TLRPC.EmojiStatus emojiStatus = qzcVar.emoji_status;
        if (emojiStatus instanceof TLRPC.TL_emojiStatusCollectible) {
            return ((TLRPC.TL_emojiStatusCollectible) emojiStatus).pattern_document_id;
        }
        TLRPC.PeerColor peerColor = qzcVar.profile_color;
        if (peerColor == null || (peerColor.flags & 2) == 0) {
            return 0L;
        }
        return peerColor.background_emoji_id;
    }

    public static String p(qzc qzcVar) {
        if (qzcVar == null) {
            return null;
        }
        if (!TextUtils.isEmpty(qzcVar.username)) {
            return qzcVar.username;
        }
        if (qzcVar.usernames == null) {
            return null;
        }
        for (int i = 0; i < qzcVar.usernames.size(); i++) {
            g1d g1dVar = qzcVar.usernames.get(i);
            if (g1dVar != null && ((g1dVar.active || g1dVar.editable) && !TextUtils.isEmpty(g1dVar.username))) {
                return g1dVar.username;
            }
        }
        return null;
    }

    public static slc q(rzc rzcVar) {
        if (rzcVar.send_paid_messages_stars != 0) {
            ulc ulcVar = new ulc();
            ulcVar.stars_amount = rzcVar.send_paid_messages_stars;
            return ulcVar;
        }
        if (rzcVar.contact_require_premium) {
            return new vlc();
        }
        return null;
    }

    public static String r(qzc qzcVar) {
        if (qzcVar == null || z(qzcVar)) {
            return ki6.M0(2131748970, null);
        }
        String G2 = nm.G2(nm.E2(hx2.m(0, qzcVar.first_name, qzcVar.last_name)));
        if (G2.length() != 0 || TextUtils.isEmpty(qzcVar.phone)) {
            return G2;
        }
        return emb.l(new StringBuilder("+"), qzcVar.phone, sf8.g());
    }

    public static boolean s(rzc rzcVar) {
        TLRPC.Photo photo;
        return (rzcVar == null || (photo = rzcVar.fallback_photo) == null || (photo instanceof TLRPC.TL_photoEmpty)) ? false : true;
    }

    public static boolean t(qzc qzcVar, String str) {
        if (qzcVar != null && str != null) {
            if (str.equalsIgnoreCase(qzcVar.username)) {
                return true;
            }
            if (qzcVar.usernames != null) {
                for (int i = 0; i < qzcVar.usernames.size(); i++) {
                    g1d g1dVar = qzcVar.usernames.get(i);
                    if (g1dVar != null && g1dVar.active && str.equalsIgnoreCase(g1dVar.username)) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public static boolean u(qzc qzcVar) {
        return qzcVar != null && qzcVar.id == 2666000;
    }

    public static boolean v(qzc qzcVar) {
        return qzcVar != null && qzcVar.bot;
    }

    public static boolean w(qzc qzcVar) {
        return qzcVar != null && qzcVar.bot_forum_view;
    }

    public static boolean x(qzc qzcVar) {
        return qzcVar != null && qzcVar.bot_forum_view && qzcVar.bot_forum_can_manage_topics;
    }

    public static boolean y(qzc qzcVar) {
        return (qzcVar instanceof TLRPC.TL_userContact_old2) || qzcVar.contact || qzcVar.mutual_contact;
    }

    public static boolean z(qzc qzcVar) {
        return qzcVar == null || (qzcVar instanceof TLRPC.TL_userDeleted_old2) || (qzcVar instanceof z0d) || qzcVar.deleted;
    }
}
