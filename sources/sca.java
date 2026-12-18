// default package

import java.util.ArrayList;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class sca {
    public static ArrayList d;
    public final String a;
    public final String b;
    public final String c;

    public sca(String str, String str2, String str3) {
        this.a = str;
        this.b = str2;
        this.c = str3;
    }

    public static sca a() {
        ArrayList b = b();
        return b.isEmpty() ? new sca("Google", "https://www.google.com/search?q=", "https://suggestqueries.google.com/complete/search?client=chrome&amp;q=") : (sca) b.get(Utilities.j(hwa.l0, b.size() - 1, 0));
    }

    public static ArrayList b() {
        if (d == null) {
            d = new ArrayList();
            int i = 1;
            while (true) {
                String c = c(on6.N0("SearchEngine" + i + "Name"));
                if (c == null) {
                    break;
                }
                String c2 = c(on6.N0("SearchEngine" + i + "SearchURL"));
                String c3 = c(on6.N0("SearchEngine" + i + "AutocompleteURL"));
                c(on6.N0("SearchEngine" + i + "PrivacyPolicyURL"));
                d.add(new sca(c, c2, c3));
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
