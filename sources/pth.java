// default package

import android.text.TextUtils;
import java.util.ArrayList;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public abstract class pth {
    public static boolean A(xtb xtbVar) {
        if (!(xtbVar instanceof ztb)) {
            return false;
        }
        ztb ztbVar = (ztb) xtbVar;
        return (ztbVar.flags & 1) == 0 || ztbVar.until > ((int) (System.currentTimeMillis() / 1000));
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

    public static String G(ImageReceiver imageReceiver, md0 md0Var, TLObject tLObject) {
        if (!(tLObject instanceof w8d)) {
            if (!(tLObject instanceof jlb)) {
                return "";
            }
            jlb jlbVar = (jlb) tLObject;
            String str = jlbVar.title;
            if (md0Var != null) {
                md0Var.o(jlbVar);
            }
            if (imageReceiver != null) {
                imageReceiver.S(tLObject, md0Var, null);
            }
            return str;
        }
        w8d w8dVar = (w8d) tLObject;
        if (hif.B(w8dVar)) {
            String M0 = md6.M0(2131745795, null);
            if (md0Var != null) {
                md0Var.f(12);
            }
            if (imageReceiver != null) {
                imageReceiver.S(null, md0Var, null);
            }
            return M0;
        }
        if (hif.D(w8dVar)) {
            String M02 = md6.M0(2131745430, null);
            if (md0Var != null) {
                md0Var.f(1);
            }
            if (imageReceiver != null) {
                imageReceiver.S(null, md0Var, null);
            }
            return M02;
        }
        String r = hif.r(w8dVar);
        if (md0Var != null) {
            md0Var.p(w8dVar);
        }
        if (imageReceiver != null) {
            imageReceiver.S(tLObject, md0Var, null);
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

    public static boolean a(xtb xtbVar, xtb xtbVar2) {
        return f(xtbVar) == f(xtbVar2) && e(xtbVar) == e(xtbVar2) && g(xtbVar) == g(xtbVar2);
    }

    public static wad b(String str, ArrayList arrayList) {
        if (arrayList == null) {
            return null;
        }
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            wad wadVar = (wad) obj;
            if (wadVar != null && TextUtils.equals(wadVar.username, str)) {
                return wadVar;
            }
        }
        return null;
    }

    public static long c(TLObject tLObject) {
        if (tLObject instanceof w8d) {
            return ((w8d) tLObject).bot_verification_icon;
        }
        if (tLObject instanceof jlb) {
            return ((jlb) tLObject).bot_verification_icon;
        }
        return 0L;
    }

    public static long d(TLObject tLObject) {
        if (tLObject instanceof w8d) {
            return ((w8d) tLObject).id;
        }
        if (tLObject instanceof jlb) {
            return -((jlb) tLObject).id;
        }
        return 0L;
    }

    public static long e(xtb xtbVar) {
        if (!(xtbVar instanceof ztb)) {
            return 0L;
        }
        ztb ztbVar = (ztb) xtbVar;
        if ((ztbVar.flags & 1) == 0 || ztbVar.until > ((int) (System.currentTimeMillis() / 1000))) {
            return ztbVar.collectible_id;
        }
        return 0L;
    }

    public static long f(xtb xtbVar) {
        if (xtbVar instanceof ytb) {
            ytb ytbVar = (ytb) xtbVar;
            if ((ytbVar.flags & 1) == 0 || ytbVar.until > ((int) (System.currentTimeMillis() / 1000))) {
                return ytbVar.document_id;
            }
            return 0L;
        }
        if (!(xtbVar instanceof ztb)) {
            return 0L;
        }
        ztb ztbVar = (ztb) xtbVar;
        if ((ztbVar.flags & 1) == 0 || ztbVar.until > ((int) (System.currentTimeMillis() / 1000))) {
            return ztbVar.document_id;
        }
        return 0L;
    }

    public static int g(xtb xtbVar) {
        if (xtbVar instanceof ytb) {
            ytb ytbVar = (ytb) xtbVar;
            if ((ytbVar.flags & 1) != 0) {
                return ytbVar.until;
            }
            return 0;
        }
        if (!(xtbVar instanceof ztb)) {
            return 0;
        }
        ztb ztbVar = (ztb) xtbVar;
        if ((ztbVar.flags & 1) != 0) {
            return ztbVar.until;
        }
        return 0;
    }

    public static int h(long j) {
        return (int) (j & 4294967295L);
    }

    public static long i(krb krbVar, ysb ysbVar) {
        int i;
        return (ysbVar == null || (i = ysbVar.date) < krbVar.last_message_date) ? krbVar.last_message_date : i;
    }

    public static long j(jrc jrcVar) {
        if (jrcVar instanceof lrc) {
            return ((lrc) jrcVar).stars_amount;
        }
        return 0L;
    }

    public static String k(int i, long j) {
        return l(rd7.w1(i).f2(j));
    }

    public static String l(TLObject tLObject) {
        return tLObject instanceof w8d ? pm.G2(pm.E2(hif.r((w8d) tLObject))) : tLObject instanceof jlb ? ((jlb) tLObject).title : "";
    }

    public static long m(r2c r2cVar) {
        if (r2cVar == null) {
            return 0L;
        }
        long j = r2cVar.user_id;
        if (j != 0) {
            return j;
        }
        long j2 = r2cVar.chat_id;
        return j2 != 0 ? -j2 : -r2cVar.channel_id;
    }

    public static long n(ylc ylcVar) {
        if (ylcVar == null) {
            return 0L;
        }
        long j = ylcVar.user_id;
        if (j != 0) {
            return j;
        }
        long j2 = ylcVar.chat_id;
        return j2 != 0 ? -j2 : -ylcVar.channel_id;
    }

    public static String o(String str, ArrayList arrayList) {
        if (!TextUtils.isEmpty(str)) {
            return str;
        }
        if (arrayList != null) {
            for (int i = 0; i < arrayList.size(); i++) {
                wad wadVar = (wad) arrayList.get(i);
                if (wadVar != null && ((wadVar.active || wadVar.editable) && !TextUtils.isEmpty(wadVar.username))) {
                    return wadVar.username;
                }
            }
        }
        TextUtils.isEmpty(str);
        return null;
    }

    public static String p(String str, TLObject tLObject) {
        if (tLObject instanceof jlb) {
            jlb jlbVar = (jlb) tLObject;
            String str2 = jlbVar.username;
            ArrayList<wad> arrayList = jlbVar.usernames;
            return str == null ? o(str2, arrayList) : u(str2, arrayList, str);
        }
        if (!(tLObject instanceof w8d)) {
            return null;
        }
        w8d w8dVar = (w8d) tLObject;
        String str3 = w8dVar.username;
        ArrayList<wad> arrayList2 = w8dVar.usernames;
        return str == null ? o(str3, arrayList2) : u(str3, arrayList2, str);
    }

    public static String q(TLObject tLObject) {
        if (tLObject instanceof jlb) {
            jlb jlbVar = (jlb) tLObject;
            return o(jlbVar.username, jlbVar.usernames);
        }
        if (!(tLObject instanceof w8d)) {
            return null;
        }
        w8d w8dVar = (w8d) tLObject;
        return o(w8dVar.username, w8dVar.usernames);
    }

    public static String r(int i, long j) {
        return t(rd7.w1(i).f2(j));
    }

    public static String s(long j) {
        return t(rd7.w1(yhf.w0).f2(j));
    }

    public static String t(TLObject tLObject) {
        return tLObject instanceof w8d ? pm.G2(pm.E2(hif.l((w8d) tLObject))) : tLObject instanceof jlb ? pm.G2(pm.E2(((jlb) tLObject).title)) : "";
    }

    public static String u(String str, ArrayList arrayList, String str2) {
        double d = -1.0d;
        String str3 = null;
        if (arrayList != null) {
            for (int i = 0; i < arrayList.size(); i++) {
                wad wadVar = (wad) arrayList.get(i);
                if (wadVar != null && wadVar.active && !TextUtils.isEmpty(wadVar.username)) {
                    double H = d < 0.0d ? 0.0d : H(wadVar.username, str2);
                    if (H > d) {
                        str3 = wadVar.username;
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
        int i = yhf.w0;
        TLObject f2 = rd7.w1(i).f2(j);
        if (f2 instanceof w8d) {
            return md6.d0(i, (w8d) f2, null, null);
        }
        if (!(f2 instanceof jlb)) {
            return "";
        }
        jlb jlbVar = (jlb) f2;
        if (jlbVar.participants_count <= 1) {
            return lc2.V(jlbVar) ? md6.M0(2131751313, null) : md6.M0(2131754872, null);
        }
        boolean V = lc2.V(jlbVar);
        int i2 = jlbVar.participants_count;
        return V ? md6.H(',', "Subscribers", i2) : md6.H(',', "Members", i2);
    }

    public static void w(krb krbVar) {
        if (krbVar == null || krbVar.id != 0) {
            return;
        }
        if (!(krbVar instanceof yrb)) {
            if (krbVar instanceof asb) {
                krbVar.id = ((asb) krbVar).folder.id | 2305843009213693952L;
                return;
            } else {
                if (krbVar instanceof zrb) {
                    krbVar.id = -krbVar.community_id;
                    return;
                }
                return;
            }
        }
        ylc ylcVar = krbVar.peer;
        if (ylcVar != null) {
            long j = ylcVar.user_id;
            if (j != 0) {
                krbVar.id = j;
                return;
            }
            long j2 = ylcVar.chat_id;
            if (j2 != 0) {
                krbVar.id = -j2;
            } else {
                krbVar.id = -ylcVar.channel_id;
            }
        }
    }

    public static boolean x(krb krbVar) {
        return (krbVar == null || (krbVar.flags & 1) == 0) ? false : true;
    }

    public static boolean y(long j) {
        return (B(j) || C(j) || j >= 0) ? false : true;
    }

    public static boolean z() {
        w8d b2 = rd7.w1(yhf.w0).b2(0L);
        if (b2 == null) {
            return false;
        }
        return A(b2.emoji_status);
    }
}
