// default package

import android.text.TextUtils;
import java.util.Locale;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public abstract class hif {
    public static boolean A(long j) {
        return j == 708513 || j == 1271266957;
    }

    public static boolean B(w8d w8dVar) {
        if (w8dVar == null) {
            return false;
        }
        long j = w8dVar.id;
        return j == 708513 || j == 1271266957;
    }

    public static boolean C(long j) {
        return j == 333000 || j == 777000 || j == 42777;
    }

    public static boolean D(w8d w8dVar) {
        if (w8dVar != null) {
            return (w8dVar instanceof TLRPC.TL_userSelf_old3) || w8dVar.self;
        }
        return false;
    }

    public static boolean a(x8d x8dVar, jrc jrcVar) {
        if (jrcVar instanceof krc) {
            if (x8dVar.contact_require_premium || x8dVar.send_paid_messages_stars != 0) {
                x8dVar.contact_require_premium = false;
                x8dVar.flags2 &= -16385;
                x8dVar.send_paid_messages_stars = 0L;
                return true;
            }
        } else if (jrcVar instanceof mrc) {
            if (!x8dVar.contact_require_premium || x8dVar.send_paid_messages_stars != 0) {
                x8dVar.contact_require_premium = true;
                x8dVar.flags2 &= -16385;
                x8dVar.send_paid_messages_stars = 0L;
                return true;
            }
        } else if (jrcVar instanceof lrc) {
            long j = ((lrc) jrcVar).stars_amount;
            if (x8dVar.contact_require_premium || x8dVar.send_paid_messages_stars != j) {
                x8dVar.contact_require_premium = false;
                x8dVar.flags2 |= TLObject.FLAG_14;
                x8dVar.send_paid_messages_stars = j;
                return true;
            }
        }
        return false;
    }

    public static boolean b(long j) {
        return c(rd7.w1(yhf.w0).c2(j));
    }

    public static boolean c(x8d x8dVar) {
        csb csbVar;
        return x8dVar != null && x8dVar.id != yhf.h(yhf.w0).e() && (csbVar = x8dVar.disallowed_stargifts) != null && csbVar.disallow_limited_stargifts && csbVar.disallow_unlimited_stargifts && csbVar.disallow_unique_stargifts && csbVar.disallow_premium_gifts;
    }

    public static boolean d(jrc jrcVar, jrc jrcVar2) {
        if (jrcVar instanceof krc) {
            jrcVar = null;
        }
        if (jrcVar2 instanceof krc) {
            jrcVar2 = null;
        }
        if (jrcVar == null) {
            if (jrcVar2 == null) {
                return true;
            }
        } else if (jrcVar2 != null) {
            if ((jrcVar instanceof mrc) && (jrcVar2 instanceof mrc)) {
                return true;
            }
            return (jrcVar instanceof lrc) && (jrcVar2 instanceof lrc) && ((lrc) jrcVar).stars_amount == ((lrc) jrcVar2).stars_amount;
        }
        return false;
    }

    public static String e(w8d w8dVar) {
        String p = p(w8dVar);
        if (p != null) {
            String lowerCase = p.toLowerCase(Locale.ROOT);
            if (lowerCase.endsWith("agent")) {
                return md6.M0(2131752887, null);
            }
            if (lowerCase.endsWith("game")) {
                return md6.M0(2131752885, null);
            }
            if (lowerCase.endsWith("app")) {
                return md6.M0(2131752886, null);
            }
            if (lowerCase.endsWith("ai")) {
                return md6.M0(2131752888, null);
            }
            if (lowerCase.endsWith("gay")) {
                return md6.M0(2131752884, null);
            }
        }
        return md6.M0(2131753111, null);
    }

    public static int f(w8d w8dVar) {
        if (w8dVar == null) {
            return 0;
        }
        amc amcVar = w8dVar.color;
        return (!(amcVar instanceof cmc) || (amcVar.flags & 1) == 0) ? (int) (w8dVar.id % 7) : amcVar.color;
    }

    public static long g(w8d w8dVar) {
        if (w8dVar == null) {
            return 0L;
        }
        amc amcVar = w8dVar.color;
        if (!(amcVar instanceof cmc) || (amcVar.flags & 2) == 0) {
            return 0L;
        }
        return amcVar.background_emoji_id;
    }

    public static Long h(xtb xtbVar) {
        if (xtbVar == null) {
            return null;
        }
        if (xtbVar instanceof ytb) {
            ytb ytbVar = (ytb) xtbVar;
            if ((ytbVar.flags & 1) == 0 || ytbVar.until > ((int) (System.currentTimeMillis() / 1000))) {
                return Long.valueOf(ytbVar.document_id);
            }
            return null;
        }
        if (!(xtbVar instanceof ztb)) {
            return null;
        }
        ztb ztbVar = (ztb) xtbVar;
        if ((ztbVar.flags & 1) == 0 || ztbVar.until > ((int) (System.currentTimeMillis() / 1000))) {
            return Long.valueOf(ztbVar.document_id);
        }
        return null;
    }

    public static Long i(w8d w8dVar) {
        if (w8dVar == null) {
            return null;
        }
        return h(w8dVar.emoji_status);
    }

    public static String j(w8d w8dVar) {
        return k(w8dVar, true);
    }

    public static String k(w8d w8dVar, boolean z) {
        if (w8dVar == null || z(w8dVar)) {
            return "DELETED";
        }
        String str = w8dVar.first_name;
        if (TextUtils.isEmpty(str)) {
            str = w8dVar.last_name;
        } else if (!z && str.length() <= 2) {
            return wu2.m(0, w8dVar.first_name, w8dVar.last_name);
        }
        return !TextUtils.isEmpty(str) ? str : md6.M0(2131748970, null);
    }

    public static String l(w8d w8dVar) {
        if (w8dVar == null || z(w8dVar)) {
            return md6.M0(2131748970, null);
        }
        String str = w8dVar.first_name;
        if (TextUtils.isEmpty(str)) {
            str = w8dVar.last_name;
        }
        if (str == null) {
            return md6.M0(2131748970, null);
        }
        int indexOf = str.indexOf(" ", 2);
        return indexOf >= 0 ? str.substring(0, indexOf) : str;
    }

    public static long m(w8d w8dVar) {
        amc amcVar = w8dVar.profile_color;
        if (!(amcVar instanceof cmc) || (amcVar.flags & 2) == 0) {
            return 0L;
        }
        return amcVar.background_emoji_id;
    }

    public static int n(w8d w8dVar) {
        if (w8dVar == null) {
            return 0;
        }
        amc amcVar = w8dVar.profile_color;
        if (!(amcVar instanceof cmc) || (amcVar.flags & 1) == 0) {
            return -1;
        }
        return amcVar.color;
    }

    public static long o(w8d w8dVar) {
        if (w8dVar == null) {
            return 0L;
        }
        xtb xtbVar = w8dVar.emoji_status;
        if (xtbVar instanceof ztb) {
            return ((ztb) xtbVar).pattern_document_id;
        }
        amc amcVar = w8dVar.profile_color;
        if (amcVar == null || (amcVar.flags & 2) == 0) {
            return 0L;
        }
        return amcVar.background_emoji_id;
    }

    public static String p(w8d w8dVar) {
        if (w8dVar == null) {
            return null;
        }
        if (!TextUtils.isEmpty(w8dVar.username)) {
            return w8dVar.username;
        }
        if (w8dVar.usernames == null) {
            return null;
        }
        for (int i = 0; i < w8dVar.usernames.size(); i++) {
            wad wadVar = w8dVar.usernames.get(i);
            if (wadVar != null && ((wadVar.active || wadVar.editable) && !TextUtils.isEmpty(wadVar.username))) {
                return wadVar.username;
            }
        }
        return null;
    }

    public static jrc q(x8d x8dVar) {
        if (x8dVar.send_paid_messages_stars != 0) {
            lrc lrcVar = new lrc();
            lrcVar.stars_amount = x8dVar.send_paid_messages_stars;
            return lrcVar;
        }
        if (x8dVar.contact_require_premium) {
            return new mrc();
        }
        return null;
    }

    public static String r(w8d w8dVar) {
        if (w8dVar == null || z(w8dVar)) {
            return md6.M0(2131748970, null);
        }
        String G2 = pm.G2(pm.E2(wu2.m(0, w8dVar.first_name, w8dVar.last_name)));
        if (G2.length() != 0 || TextUtils.isEmpty(w8dVar.phone)) {
            return G2;
        }
        return dja.l(new StringBuilder("+"), w8dVar.phone, x98.g());
    }

    public static boolean s(x8d x8dVar) {
        TLRPC.Photo photo;
        return (x8dVar == null || (photo = x8dVar.fallback_photo) == null || (photo instanceof TLRPC.TL_photoEmpty)) ? false : true;
    }

    public static boolean t(w8d w8dVar, String str) {
        if (w8dVar != null && str != null) {
            if (str.equalsIgnoreCase(w8dVar.username)) {
                return true;
            }
            if (w8dVar.usernames != null) {
                for (int i = 0; i < w8dVar.usernames.size(); i++) {
                    wad wadVar = w8dVar.usernames.get(i);
                    if (wadVar != null && wadVar.active && str.equalsIgnoreCase(wadVar.username)) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public static boolean u(w8d w8dVar) {
        return w8dVar != null && w8dVar.id == 2666000;
    }

    public static boolean v(w8d w8dVar) {
        return w8dVar != null && w8dVar.bot;
    }

    public static boolean w(w8d w8dVar) {
        return w8dVar != null && w8dVar.bot_forum_view;
    }

    public static boolean x(w8d w8dVar) {
        return w8dVar != null && w8dVar.bot_forum_view && w8dVar.bot_forum_can_manage_topics;
    }

    public static boolean y(w8d w8dVar) {
        return (w8dVar instanceof TLRPC.TL_userContact_old2) || w8dVar.contact || w8dVar.mutual_contact;
    }

    public static boolean z(w8d w8dVar) {
        return w8dVar == null || (w8dVar instanceof TLRPC.TL_userDeleted_old2) || (w8dVar instanceof jad) || w8dVar.deleted;
    }
}
