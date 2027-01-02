// default package

import android.text.TextUtils;
import java.lang.Character;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class jp7 {
    public final int a;
    public final fn7 b;
    public final HashMap c = new HashMap();
    public final HashMap d = new HashMap();
    public final HashSet e = new HashSet();
    public final HashSet f = new HashSet();
    public final ArrayList g = new ArrayList();
    public final HashSet h = new HashSet();
    public final ArrayList i = new ArrayList();
    public ht6 j;
    public int k;
    public boolean l;

    public jp7(int i, fn7 fn7Var) {
        this.a = i;
        this.b = fn7Var;
        hp7.b(i).c(null);
    }

    public static String a(a9c a9cVar, String str) {
        return g(a9cVar) + "_" + a9cVar.edit_date + ">" + str;
    }

    public static boolean d(a9c a9cVar) {
        return (a9cVar == null || a9cVar.id <= 0 || TextUtils.isEmpty(a9cVar.message)) ? false : true;
    }

    public static boolean f(int i) {
        return vo7.e(i).d && rd7.w1(i).J3();
    }

    public static String g(a9c a9cVar) {
        return n57.E0(a9cVar) + "_" + a9cVar.id;
    }

    public static String i(String str) {
        if (str == null) {
            return "";
        }
        String lowerCase = str.toLowerCase();
        int indexOf = lowerCase.indexOf(45);
        if (indexOf < 0) {
            indexOf = lowerCase.indexOf(95);
        }
        return indexOf > 0 ? lowerCase.substring(0, indexOf) : lowerCase;
    }

    public static String l(int i) {
        String str = vo7.e(i).e;
        if (!TextUtils.isEmpty(str)) {
            return i(str);
        }
        String l = fcf.l();
        return l == null ? "en" : i(l);
    }

    public final void b(a9c a9cVar, Runnable runnable) {
        String g = g(a9cVar);
        HashMap hashMap = this.c;
        if (hashMap.containsKey(g)) {
            runnable.run();
            return;
        }
        HashMap hashMap2 = this.d;
        ArrayList arrayList = (ArrayList) hashMap2.get(g);
        if (arrayList != null) {
            arrayList.add(runnable);
            return;
        }
        String str = a9cVar.originalLanguage;
        if (str != null) {
            hashMap.put(g, i(str));
            runnable.run();
            return;
        }
        mv0 mv0Var = new mv0((Object) this, (Object) a9cVar, (Object) l(this.a), (Object) g, (byte) 13);
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(runnable);
        hashMap2.put(g, arrayList2);
        try {
            q06.b(a9cVar.message, new dp7(mv0Var), new dp7(mv0Var), false);
        } catch (Exception unused) {
            mv0Var.a("");
        }
    }

    public final void c() {
        jp7 jp7Var = this;
        jp7Var.j = null;
        int i = 0;
        jp7Var.k = 0;
        int i2 = jp7Var.a;
        String l = l(i2);
        ArrayList arrayList = jp7Var.i;
        ArrayList arrayList2 = new ArrayList(arrayList);
        arrayList.clear();
        ArrayList arrayList3 = new ArrayList();
        ArrayList arrayList4 = new ArrayList();
        int size = arrayList2.size();
        int i3 = 0;
        int i4 = 0;
        while (i4 < size) {
            Object obj = arrayList2.get(i4);
            i4++;
            a9c a9cVar = (a9c) obj;
            String str = a9cVar.message;
            int length = str == null ? 0 : str.length();
            if (!arrayList4.isEmpty() && (arrayList4.size() >= 20 || i3 + length > 32000)) {
                arrayList3.add(arrayList4);
                arrayList4 = new ArrayList();
                i3 = 0;
            }
            arrayList4.add(a9cVar);
            i3 += length;
        }
        if (!arrayList4.isEmpty()) {
            arrayList3.add(arrayList4);
        }
        int size2 = arrayList3.size();
        int i5 = 0;
        while (i5 < size2) {
            int i6 = i5 + 1;
            ArrayList arrayList5 = (ArrayList) arrayList3.get(i5);
            fp7 fp7Var = new fp7(l, arrayList5);
            q6e q6eVar = new q6e();
            q6eVar.posts = new ArrayList<>();
            int size3 = arrayList5.size();
            int i7 = i;
            while (i7 < size3) {
                Object obj2 = arrayList5.get(i7);
                i7++;
                a9c a9cVar2 = (a9c) obj2;
                jp7Var.e.add(a(a9cVar2, l));
                pzb pzbVar = new pzb();
                pzbVar.peer = rd7.w1(i2).n1(n57.E0(a9cVar2));
                pzbVar.msg_id = a9cVar2.id;
                q6eVar.posts.add(pzbVar);
                i2 = i2;
            }
            q6eVar.to_lang = l;
            jp7Var.g.add(fp7Var);
            fp7Var.d = ConnectionsManager.getInstance(i2).sendRequest(q6eVar, new cv0((Object) jp7Var, (Object) fp7Var, (Object) arrayList5, l, (byte) 11));
            i = 0;
            jp7Var = this;
            i5 = i6;
        }
    }

    public final boolean e(a9c a9cVar, String str) {
        if (a9cVar.translatedText == null || !str.equals(a9cVar.translatedToLanguage) || TextUtils.isEmpty(a9cVar.translatedText.text)) {
            hp7 b = hp7.b(this.a);
            ip7 ip7Var = (ip7) b.b.get(a(a9cVar, str));
            if (ip7Var == null) {
                return false;
            }
            a9cVar.translatedText = ip7Var.b;
            a9cVar.translatedToLanguage = str;
            if (!TextUtils.isEmpty(ip7Var.a)) {
                String g = g(a9cVar);
                HashMap hashMap = this.c;
                if (hashMap.get(g) == null) {
                    hashMap.put(g(a9cVar), ip7Var.a);
                }
            }
        }
        return true;
    }

    public final void h(a9c a9cVar, String str, String str2, String str3) {
        Character.UnicodeScript unicodeScript;
        String i = i(str3);
        int i2 = 0;
        if (i.isEmpty() || "und".equals(i)) {
            String str4 = a9cVar.message;
            int i3 = 0;
            int i4 = 0;
            for (int i5 = 0; i5 < str4.length(); i5++) {
                char charAt = str4.charAt(i5);
                if (Character.isLetter(charAt)) {
                    if (Character.UnicodeScript.of(charAt) == Character.UnicodeScript.LATIN) {
                        i4++;
                    } else {
                        i3++;
                    }
                }
            }
            boolean z = ("ru".equals(str) || "uk".equals(str) || "ar".equals(str) || "fa".equals(str) || "zh".equals(str) || "ja".equals(str) || "ko".equals(str)) ? false : true;
            int i6 = i4 + i3;
            if (i6 >= 8 && (!z ? i4 > i6 * 0.5f : i3 > i6 * 0.5f)) {
                String str5 = a9cVar.message;
                int i7 = 0;
                int i8 = 0;
                int i9 = 0;
                for (int i10 = 0; i10 < str5.length(); i10++) {
                    char charAt2 = str5.charAt(i10);
                    if (Character.isLetter(charAt2)) {
                        Character.UnicodeScript of = Character.UnicodeScript.of(charAt2);
                        if (of == Character.UnicodeScript.CYRILLIC) {
                            i7++;
                        } else if (of == Character.UnicodeScript.ARABIC) {
                            i8++;
                        } else {
                            unicodeScript = Character.UnicodeScript.HAN;
                            if (of == unicodeScript) {
                                i9++;
                            }
                        }
                    }
                }
                int max = Math.max(i7, Math.max(i8, i9));
                i = max == 0 ? "?" : max == i7 ? "ru" : max == i8 ? "ar" : "zh";
            }
        }
        this.c.put(str2, i);
        ArrayList arrayList = (ArrayList) this.d.remove(str2);
        if (arrayList != null) {
            int size = arrayList.size();
            while (i2 < size) {
                Object obj = arrayList.get(i2);
                i2++;
                ((Runnable) obj).run();
            }
        }
    }

    public final String j(a9c a9cVar) {
        String str;
        if (a9cVar != null) {
            String str2 = (String) this.c.get(g(a9cVar));
            if (TextUtils.isEmpty(str2) && (str = a9cVar.originalLanguage) != null) {
                str2 = i(str);
            }
            if (!TextUtils.isEmpty(str2)) {
                return str2;
            }
        }
        return null;
    }

    public final int k(a9c a9cVar) {
        HashSet g;
        if (!d(a9cVar)) {
            return 0;
        }
        int i = this.a;
        if (!f(i)) {
            return 0;
        }
        String l = l(i);
        String g2 = g(a9cVar);
        boolean e = e(a9cVar, l);
        HashMap hashMap = this.c;
        String str = (String) hashMap.get(g2);
        if (!TextUtils.isEmpty(str) && (g = vo7.g(i)) != null && g.contains(str)) {
            return 0;
        }
        if (e) {
            return this.h.contains(g2) ? 3 : 2;
        }
        String str2 = (String) hashMap.get(g2);
        return (str2 == null || !m(str2, l) || this.f.contains(a(a9cVar, l)) || this.l) ? 0 : 1;
    }

    public final boolean m(String str, String str2) {
        if (str == null || str.isEmpty() || "und".equals(str) || str.equals(str2)) {
            return false;
        }
        HashSet g = vo7.g(this.a);
        return g == null || !g.contains(str);
    }
}
