// default package

import android.text.TextUtils;
import java.util.ArrayList;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public abstract class gj3 {
    public static boolean A(TLRPC.EmojiStatus emojiStatus) {
        if (!(emojiStatus instanceof TLRPC.TL_emojiStatusCollectible)) {
            return false;
        }
        TLRPC.TL_emojiStatusCollectible tL_emojiStatusCollectible = (TLRPC.TL_emojiStatusCollectible) emojiStatus;
        return (tL_emojiStatusCollectible.flags & 1) == 0 || tL_emojiStatusCollectible.until > ((int) (System.currentTimeMillis() / 1000));
    }

    public static boolean B(long j) {
        return (4611686018427387904L & j) != 0 && (j & Long.MIN_VALUE) == 0;
    }

    public static boolean C(long j) {
        return (2305843009213693952L & j) != 0 && (j & Long.MIN_VALUE) == 0;
    }

    public static boolean D(long j) {
        return (B(j) || C(j) || j <= 0) ? false : true;
    }

    public static long E(long j) {
        return (j & 4294967295L) | 4611686018427387904L;
    }

    public static long F(int i) {
        return i | 2305843009213693952L;
    }

    public static String G(ImageReceiver imageReceiver, sd0 sd0Var, TLObject tLObject) {
        if (!(tLObject instanceof k2d)) {
            if (!(tLObject instanceof bxb)) {
                return "";
            }
            bxb bxbVar = (bxb) tLObject;
            String str = bxbVar.title;
            if (sd0Var != null) {
                sd0Var.o(bxbVar);
            }
            if (imageReceiver != null) {
                imageReceiver.S(tLObject, sd0Var, null);
            }
            return str;
        }
        k2d k2dVar = (k2d) tLObject;
        if (faf.B(k2dVar)) {
            String M0 = fj6.M0(2131745795, null);
            if (sd0Var != null) {
                sd0Var.f(12);
            }
            if (imageReceiver != null) {
                imageReceiver.S(null, sd0Var, null);
            }
            return M0;
        }
        if (faf.D(k2dVar)) {
            String M02 = fj6.M0(2131745430, null);
            if (sd0Var != null) {
                sd0Var.f(1);
            }
            if (imageReceiver != null) {
                imageReceiver.S(null, sd0Var, null);
            }
            return M02;
        }
        String r = faf.r(k2dVar);
        if (sd0Var != null) {
            sd0Var.p(k2dVar);
        }
        if (imageReceiver != null) {
            imageReceiver.S(tLObject, sd0Var, null);
        }
        return r;
    }

    public static double H(String str, String str2) {
        if (str.length() < str2.length()) {
            str2 = str;
            str = str2;
        }
        int length = str.length();
        if (length == 0) {
            return 1.0d;
        }
        String lowerCase = str.toLowerCase();
        String lowerCase2 = str2.toLowerCase();
        int[] iArr = new int[lowerCase2.length() + 1];
        for (int i = 0; i <= lowerCase.length(); i++) {
            int i2 = i;
            for (int i3 = 0; i3 <= lowerCase2.length(); i3++) {
                if (i == 0) {
                    iArr[i3] = i3;
                } else if (i3 > 0) {
                    int i4 = i3 - 1;
                    int i5 = iArr[i4];
                    if (lowerCase.charAt(i - 1) != lowerCase2.charAt(i4)) {
                        i5 = Math.min(Math.min(i5, i2), iArr[i3]) + 1;
                    }
                    iArr[i4] = i2;
                    i2 = i5;
                }
            }
            if (i > 0) {
                iArr[lowerCase2.length()] = i2;
            }
        }
        return (length - iArr[lowerCase2.length()]) / length;
    }

    public static boolean a(TLRPC.EmojiStatus emojiStatus, TLRPC.EmojiStatus emojiStatus2) {
        return f(emojiStatus) == f(emojiStatus2) && e(emojiStatus) == e(emojiStatus2) && g(emojiStatus) == g(emojiStatus2);
    }

    public static a4d b(String str, ArrayList arrayList) {
        if (arrayList == null) {
            return null;
        }
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            a4d a4dVar = (a4d) obj;
            if (a4dVar != null && TextUtils.equals(a4dVar.username, str)) {
                return a4dVar;
            }
        }
        return null;
    }

    public static long c(TLObject tLObject) {
        if (tLObject instanceof k2d) {
            return ((k2d) tLObject).bot_verification_icon;
        }
        if (tLObject instanceof bxb) {
            return ((bxb) tLObject).bot_verification_icon;
        }
        return 0L;
    }

    public static long d(TLObject tLObject) {
        if (tLObject instanceof k2d) {
            return ((k2d) tLObject).id;
        }
        if (tLObject instanceof bxb) {
            return -((bxb) tLObject).id;
        }
        return 0L;
    }

    public static long e(TLRPC.EmojiStatus emojiStatus) {
        if (!(emojiStatus instanceof TLRPC.TL_emojiStatusCollectible)) {
            return 0L;
        }
        TLRPC.TL_emojiStatusCollectible tL_emojiStatusCollectible = (TLRPC.TL_emojiStatusCollectible) emojiStatus;
        if ((tL_emojiStatusCollectible.flags & 1) == 0 || tL_emojiStatusCollectible.until > ((int) (System.currentTimeMillis() / 1000))) {
            return tL_emojiStatusCollectible.collectible_id;
        }
        return 0L;
    }

    public static long f(TLRPC.EmojiStatus emojiStatus) {
        if (emojiStatus instanceof TLRPC.TL_emojiStatus) {
            TLRPC.TL_emojiStatus tL_emojiStatus = (TLRPC.TL_emojiStatus) emojiStatus;
            if ((tL_emojiStatus.flags & 1) == 0 || tL_emojiStatus.until > ((int) (System.currentTimeMillis() / 1000))) {
                return tL_emojiStatus.document_id;
            }
            return 0L;
        }
        if (!(emojiStatus instanceof TLRPC.TL_emojiStatusCollectible)) {
            return 0L;
        }
        TLRPC.TL_emojiStatusCollectible tL_emojiStatusCollectible = (TLRPC.TL_emojiStatusCollectible) emojiStatus;
        if ((tL_emojiStatusCollectible.flags & 1) == 0 || tL_emojiStatusCollectible.until > ((int) (System.currentTimeMillis() / 1000))) {
            return tL_emojiStatusCollectible.document_id;
        }
        return 0L;
    }

    public static int g(TLRPC.EmojiStatus emojiStatus) {
        if (emojiStatus instanceof TLRPC.TL_emojiStatus) {
            TLRPC.TL_emojiStatus tL_emojiStatus = (TLRPC.TL_emojiStatus) emojiStatus;
            if ((tL_emojiStatus.flags & 1) != 0) {
                return tL_emojiStatus.until;
            }
            return 0;
        }
        if (!(emojiStatus instanceof TLRPC.TL_emojiStatusCollectible)) {
            return 0;
        }
        TLRPC.TL_emojiStatusCollectible tL_emojiStatusCollectible = (TLRPC.TL_emojiStatusCollectible) emojiStatus;
        if ((tL_emojiStatusCollectible.flags & 1) != 0) {
            return tL_emojiStatusCollectible.until;
        }
        return 0;
    }

    public static int h(long j) {
        return (int) (j & 4294967295L);
    }

    public static long i(g0c g0cVar, d1c d1cVar) {
        int i;
        return (d1cVar == null || (i = d1cVar.date) < g0cVar.last_message_date) ? g0cVar.last_message_date : i;
    }

    public static long j(koc kocVar) {
        if (kocVar instanceof moc) {
            return ((moc) kocVar).stars_amount;
        }
        return 0L;
    }

    public static String k(int i, long j) {
        return l(mk7.w1(i).f2(j));
    }

    public static String l(TLObject tLObject) {
        return tLObject instanceof k2d ? nm.G2(nm.E2(faf.r((k2d) tLObject))) : tLObject instanceof bxb ? ((bxb) tLObject).title : "";
    }

    public static long m(g8c g8cVar) {
        if (g8cVar == null) {
            return 0L;
        }
        long j = g8cVar.user_id;
        if (j != 0) {
            return j;
        }
        long j2 = g8cVar.chat_id;
        return j2 != 0 ? -j2 : -g8cVar.channel_id;
    }

    public static long n(ukc ukcVar) {
        if (ukcVar == null) {
            return 0L;
        }
        long j = ukcVar.user_id;
        if (j != 0) {
            return j;
        }
        long j2 = ukcVar.chat_id;
        return j2 != 0 ? -j2 : -ukcVar.channel_id;
    }

    public static String o(String str, ArrayList arrayList) {
        if (!TextUtils.isEmpty(str)) {
            return str;
        }
        if (arrayList != null) {
            for (int i = 0; i < arrayList.size(); i++) {
                a4d a4dVar = (a4d) arrayList.get(i);
                if (a4dVar != null && ((a4dVar.active || a4dVar.editable) && !TextUtils.isEmpty(a4dVar.username))) {
                    return a4dVar.username;
                }
            }
        }
        TextUtils.isEmpty(str);
        return null;
    }

    public static String p(String str, TLObject tLObject) {
        if (tLObject instanceof bxb) {
            bxb bxbVar = (bxb) tLObject;
            String str2 = bxbVar.username;
            ArrayList<a4d> arrayList = bxbVar.usernames;
            return str == null ? o(str2, arrayList) : u(str2, arrayList, str);
        }
        if (!(tLObject instanceof k2d)) {
            return null;
        }
        k2d k2dVar = (k2d) tLObject;
        String str3 = k2dVar.username;
        ArrayList<a4d> arrayList2 = k2dVar.usernames;
        return str == null ? o(str3, arrayList2) : u(str3, arrayList2, str);
    }

    public static String q(TLObject tLObject) {
        if (tLObject instanceof bxb) {
            bxb bxbVar = (bxb) tLObject;
            return o(bxbVar.username, bxbVar.usernames);
        }
        if (!(tLObject instanceof k2d)) {
            return null;
        }
        k2d k2dVar = (k2d) tLObject;
        return o(k2dVar.username, k2dVar.usernames);
    }

    public static String r(int i, long j) {
        return t(mk7.w1(i).f2(j));
    }

    public static String s(long j) {
        return t(mk7.w1(t9f.w0).f2(j));
    }

    public static String t(TLObject tLObject) {
        return tLObject instanceof k2d ? nm.G2(nm.E2(faf.l((k2d) tLObject))) : tLObject instanceof bxb ? nm.G2(nm.E2(((bxb) tLObject).title)) : "";
    }

    public static String u(String str, ArrayList arrayList, String str2) {
        double d = -1.0d;
        String str3 = null;
        if (arrayList != null) {
            for (int i = 0; i < arrayList.size(); i++) {
                a4d a4dVar = (a4d) arrayList.get(i);
                if (a4dVar != null && a4dVar.active && !TextUtils.isEmpty(a4dVar.username)) {
                    double H = d < 0.0d ? 0.0d : H(a4dVar.username, str2);
                    if (H > d) {
                        str3 = a4dVar.username;
                        d = H;
                    }
                }
            }
        }
        if (!TextUtils.isEmpty(str)) {
            if ((d >= 0.0d ? H(str, str2) : 0.0d) > d) {
                return str;
            }
        }
        return str3;
    }

    public static String v(long j) {
        int i = t9f.w0;
        TLObject f2 = mk7.w1(i).f2(j);
        if (f2 instanceof k2d) {
            return fj6.d0(i, (k2d) f2, null, null);
        }
        if (!(f2 instanceof bxb)) {
            return "";
        }
        bxb bxbVar = (bxb) f2;
        if (bxbVar.participants_count <= 1) {
            return qe2.V(bxbVar) ? fj6.M0(2131751313, null) : fj6.M0(2131754872, null);
        }
        boolean V = qe2.V(bxbVar);
        int i2 = bxbVar.participants_count;
        return V ? fj6.H(',', "Subscribers", i2) : fj6.H(',', "Members", i2);
    }

    public static void w(g0c g0cVar) {
        if (g0cVar == null || g0cVar.id != 0) {
            return;
        }
        if (!(g0cVar instanceof q0c)) {
            if (g0cVar instanceof s0c) {
                g0cVar.id = ((s0c) g0cVar).folder.id | 2305843009213693952L;
                return;
            } else {
                if (g0cVar instanceof r0c) {
                    g0cVar.id = -g0cVar.community_id;
                    return;
                }
                return;
            }
        }
        ukc ukcVar = g0cVar.peer;
        if (ukcVar != null) {
            long j = ukcVar.user_id;
            if (j != 0) {
                g0cVar.id = j;
                return;
            }
            long j2 = ukcVar.chat_id;
            if (j2 != 0) {
                g0cVar.id = -j2;
            } else {
                g0cVar.id = -ukcVar.channel_id;
            }
        }
    }

    public static boolean x(g0c g0cVar) {
        return (g0cVar == null || (g0cVar.flags & 1) == 0) ? false : true;
    }

    public static boolean y(long j) {
        return (B(j) || C(j) || j >= 0) ? false : true;
    }

    public static boolean z() {
        k2d b2 = mk7.w1(t9f.w0).b2(0L);
        if (b2 == null) {
            return false;
        }
        return A(b2.emoji_status);
    }
}
