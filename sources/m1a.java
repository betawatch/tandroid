// default package

import java.util.ArrayList;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes3.dex */
public final class m1a {
    public static ArrayList d;
    public final String a;
    public final String b;
    public final String c;

    public m1a(String str, String str2, String str3) {
        this.a = str;
        this.b = str2;
        this.c = str3;
    }

    public static m1a a() {
        ArrayList b = b();
        return b.isEmpty() ? new m1a("Google", "https://www.google.com/search?q=", "https://suggestqueries.google.com/complete/search?client=chrome&amp;q=") : (m1a) b.get(Utilities.j(mka.l0, b.size() - 1, 0));
    }

    public static ArrayList b() {
        if (d == null) {
            d = new ArrayList();
            int i = 1;
            while (true) {
                String c = c(qf6.N0("SearchEngine" + i + "Name"));
                if (c == null) {
                    break;
                }
                String c2 = c(qf6.N0("SearchEngine" + i + "SearchURL"));
                String c3 = c(qf6.N0("SearchEngine" + i + "AutocompleteURL"));
                c(qf6.N0("SearchEngine" + i + "PrivacyPolicyURL"));
                d.add(new m1a(c, c2, c3));
                i++;
            }
        }
        return d;
    }

    public static String c(String str) {
        if (str.startsWith("LOC_ERR") || "reserved".equals(str)) {
            return null;
        }
        return str;
    }
}
