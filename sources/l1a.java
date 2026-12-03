// default package

import java.util.ArrayList;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes3.dex */
public final class l1a {
    public static ArrayList d;
    public final String a;
    public final String b;
    public final String c;

    public l1a(String str, String str2, String str3) {
        this.a = str;
        this.b = str2;
        this.c = str3;
    }

    public static l1a a() {
        ArrayList b = b();
        return b.isEmpty() ? new l1a("Google", "https://www.google.com/search?q=", "https://suggestqueries.google.com/complete/search?client=chrome&amp;q=") : (l1a) b.get(Utilities.j(lka.l0, b.size() - 1, 0));
    }

    public static ArrayList b() {
        if (d == null) {
            d = new ArrayList();
            int i = 1;
            while (true) {
                String c = c(of6.N0("SearchEngine" + i + "Name"));
                if (c == null) {
                    break;
                }
                String c2 = c(of6.N0("SearchEngine" + i + "SearchURL"));
                String c3 = c(of6.N0("SearchEngine" + i + "AutocompleteURL"));
                c(of6.N0("SearchEngine" + i + "PrivacyPolicyURL"));
                d.add(new l1a(c, c2, c3));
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
