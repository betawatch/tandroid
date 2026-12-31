// default package

import android.text.TextUtils;
import java.util.ArrayList;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public abstract class nth {
    public static boolean A(rwb rwbVar) {
        if (!(rwbVar instanceof twb)) {
            return false;
        }
        twb twbVar = (twb) rwbVar;
        return (twbVar.flags & 1) == 0 || twbVar.until > ((int) (System.currentTimeMillis() / 1000));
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

    public static String G(ImageReceiver imageReceiver, nd0 nd0Var, TLObject tLObject) {
        if (!(tLObject instanceof s8d)) {
            if (!(tLObject instanceof iqb)) {
                return "";
            }
            iqb iqbVar = (iqb) tLObject;
            String str = iqbVar.title;
            if (nd0Var != null) {
                nd0Var.o(iqbVar);
            }
            if (imageReceiver != null) {
                imageReceiver.S(tLObject, nd0Var, null);
            }
            return str;
        }
        s8d s8dVar = (s8d) tLObject;
        if (iif.B(s8dVar)) {
            String M0 = rf6.M0(2131745795, null);
            if (nd0Var != null) {
                nd0Var.f(12);
            }
            if (imageReceiver != null) {
                imageReceiver.S(null, nd0Var, null);
            }
            return M0;
        }
        if (iif.D(s8dVar)) {
            String M02 = rf6.M0(2131745430, null);
            if (nd0Var != null) {
                nd0Var.f(1);
            }
            if (imageReceiver != null) {
                imageReceiver.S(null, nd0Var, null);
            }
            return M02;
        }
        String r = iif.r(s8dVar);
        if (nd0Var != null) {
            nd0Var.p(s8dVar);
        }
        if (imageReceiver != null) {
            imageReceiver.S(tLObject, nd0Var, null);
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

    public static boolean a(rwb rwbVar, rwb rwbVar2) {
        return f(rwbVar) == f(rwbVar2) && e(rwbVar) == e(rwbVar2) && g(rwbVar) == g(rwbVar2);
    }

    public static sad b(String str, ArrayList arrayList) {
        if (arrayList == null) {
            return null;
        }
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            sad sadVar = (sad) obj;
            if (sadVar != null && TextUtils.equals(sadVar.username, str)) {
                return sadVar;
            }
        }
        return null;
    }

    public static long c(TLObject tLObject) {
        if (tLObject instanceof s8d) {
            return ((s8d) tLObject).bot_verification_icon;
        }
        if (tLObject instanceof iqb) {
            return ((iqb) tLObject).bot_verification_icon;
        }
        return 0L;
    }

    public static long d(TLObject tLObject) {
        if (tLObject instanceof s8d) {
            return ((s8d) tLObject).id;
        }
        if (tLObject instanceof iqb) {
            return -((iqb) tLObject).id;
        }
        return 0L;
    }

    public static long e(rwb rwbVar) {
        if (!(rwbVar instanceof twb)) {
            return 0L;
        }
        twb twbVar = (twb) rwbVar;
        if ((twbVar.flags & 1) == 0 || twbVar.until > ((int) (System.currentTimeMillis() / 1000))) {
            return twbVar.collectible_id;
        }
        return 0L;
    }

    public static long f(rwb rwbVar) {
        if (rwbVar instanceof swb) {
            swb swbVar = (swb) rwbVar;
            if ((swbVar.flags & 1) == 0 || swbVar.until > ((int) (System.currentTimeMillis() / 1000))) {
                return swbVar.document_id;
            }
            return 0L;
        }
        if (!(rwbVar instanceof twb)) {
            return 0L;
        }
        twb twbVar = (twb) rwbVar;
        if ((twbVar.flags & 1) == 0 || twbVar.until > ((int) (System.currentTimeMillis() / 1000))) {
            return twbVar.document_id;
        }
        return 0L;
    }

    public static int g(rwb rwbVar) {
        if (rwbVar instanceof swb) {
            swb swbVar = (swb) rwbVar;
            if ((swbVar.flags & 1) != 0) {
                return swbVar.until;
            }
            return 0;
        }
        if (!(rwbVar instanceof twb)) {
            return 0;
        }
        twb twbVar = (twb) rwbVar;
        if ((twbVar.flags & 1) != 0) {
            return twbVar.until;
        }
        return 0;
    }

    public static int h(long j) {
        return (int) (j & 4294967295L);
    }

    public static long i(qub qubVar, svb svbVar) {
        int i;
        return (svbVar == null || (i = svbVar.date) < qubVar.last_message_date) ? qubVar.last_message_date : i;
    }

    public static long j(nrc nrcVar) {
        if (nrcVar instanceof prc) {
            return ((prc) nrcVar).stars_amount;
        }
        return 0L;
    }

    public static String k(int i, long j) {
        return l(gg7.w1(i).f2(j));
    }

    public static String l(TLObject tLObject) {
        return tLObject instanceof s8d ? pm.G2(pm.E2(iif.r((s8d) tLObject))) : tLObject instanceof iqb ? ((iqb) tLObject).title : "";
    }

    public static long m(h4c h4cVar) {
        if (h4cVar == null) {
            return 0L;
        }
        long j = h4cVar.user_id;
        if (j != 0) {
            return j;
        }
        long j2 = h4cVar.chat_id;
        return j2 != 0 ? -j2 : -h4cVar.channel_id;
    }

    public static long n(bnc bncVar) {
        if (bncVar == null) {
            return 0L;
        }
        long j = bncVar.user_id;
        if (j != 0) {
            return j;
        }
        long j2 = bncVar.chat_id;
        return j2 != 0 ? -j2 : -bncVar.channel_id;
    }

    public static String o(String str, ArrayList arrayList) {
        if (!TextUtils.isEmpty(str)) {
            return str;
        }
        if (arrayList != null) {
            for (int i = 0; i < arrayList.size(); i++) {
                sad sadVar = (sad) arrayList.get(i);
                if (sadVar != null && ((sadVar.active || sadVar.editable) && !TextUtils.isEmpty(sadVar.username))) {
                    return sadVar.username;
                }
            }
        }
        TextUtils.isEmpty(str);
        return null;
    }

    public static String p(String str, TLObject tLObject) {
        if (tLObject instanceof iqb) {
            iqb iqbVar = (iqb) tLObject;
            String str2 = iqbVar.username;
            ArrayList<sad> arrayList = iqbVar.usernames;
            return str == null ? o(str2, arrayList) : u(str2, arrayList, str);
        }
        if (!(tLObject instanceof s8d)) {
            return null;
        }
        s8d s8dVar = (s8d) tLObject;
        String str3 = s8dVar.username;
        ArrayList<sad> arrayList2 = s8dVar.usernames;
        return str == null ? o(str3, arrayList2) : u(str3, arrayList2, str);
    }

    public static String q(TLObject tLObject) {
        if (tLObject instanceof iqb) {
            iqb iqbVar = (iqb) tLObject;
            return o(iqbVar.username, iqbVar.usernames);
        }
        if (!(tLObject instanceof s8d)) {
            return null;
        }
        s8d s8dVar = (s8d) tLObject;
        return o(s8dVar.username, s8dVar.usernames);
    }

    public static String r(int i, long j) {
        return t(gg7.w1(i).f2(j));
    }

    public static String s(long j) {
        return t(gg7.w1(zhf.w0).f2(j));
    }

    public static String t(TLObject tLObject) {
        return tLObject instanceof s8d ? pm.G2(pm.E2(iif.l((s8d) tLObject))) : tLObject instanceof iqb ? pm.G2(pm.E2(((iqb) tLObject).title)) : "";
    }

    public static String u(String str, ArrayList arrayList, String str2) {
        double d = -1.0d;
        String str3 = null;
        if (arrayList != null) {
            for (int i = 0; i < arrayList.size(); i++) {
                sad sadVar = (sad) arrayList.get(i);
                if (sadVar != null && sadVar.active && !TextUtils.isEmpty(sadVar.username)) {
                    double H = d < 0.0d ? 0.0d : H(sadVar.username, str2);
                    if (H > d) {
                        str3 = sadVar.username;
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
        int i = zhf.w0;
        TLObject f2 = gg7.w1(i).f2(j);
        if (f2 instanceof s8d) {
            return rf6.d0(i, (s8d) f2, null, null);
        }
        if (!(f2 instanceof iqb)) {
            return "";
        }
        iqb iqbVar = (iqb) f2;
        if (iqbVar.participants_count <= 1) {
            return gd2.V(iqbVar) ? rf6.M0(2131751313, null) : rf6.M0(2131754872, null);
        }
        boolean V = gd2.V(iqbVar);
        int i2 = iqbVar.participants_count;
        return V ? rf6.H(',', "Subscribers", i2) : rf6.H(',', "Members", i2);
    }

    public static void w(qub qubVar) {
        if (qubVar == null || qubVar.id != 0) {
            return;
        }
        if (!(qubVar instanceof evb)) {
            if (qubVar instanceof gvb) {
                qubVar.id = ((gvb) qubVar).folder.id | 2305843009213693952L;
                return;
            } else {
                if (qubVar instanceof fvb) {
                    qubVar.id = -qubVar.community_id;
                    return;
                }
                return;
            }
        }
        bnc bncVar = qubVar.peer;
        if (bncVar != null) {
            long j = bncVar.user_id;
            if (j != 0) {
                qubVar.id = j;
                return;
            }
            long j2 = bncVar.chat_id;
            if (j2 != 0) {
                qubVar.id = -j2;
            } else {
                qubVar.id = -bncVar.channel_id;
            }
        }
    }

    public static boolean x(qub qubVar) {
        return (qubVar == null || (qubVar.flags & 1) == 0) ? false : true;
    }

    public static boolean y(long j) {
        return (B(j) || C(j) || j >= 0) ? false : true;
    }

    public static boolean z() {
        s8d b2 = gg7.w1(zhf.w0).b2(0L);
        if (b2 == null) {
            return false;
        }
        return A(b2.emoji_status);
    }
}
