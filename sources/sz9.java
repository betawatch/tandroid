// default package

import java.util.ArrayList;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes3.dex */
public final class sz9 {
    public static ArrayList d;
    public final String a;
    public final String b;
    public final String c;

    public sz9(String str, String str2, String str3) {
        this.a = str;
        this.b = str2;
        this.c = str3;
    }

    public static sz9 a() {
        ArrayList b = b();
        return b.isEmpty() ? new sz9("Google", "https://www.google.com/search?q=", "https://suggestqueries.google.com/complete/search?client=chrome&amp;q=") : (sz9) b.get(Utilities.j(qia.m0, b.size() - 1, 0));
    }

    public static ArrayList b() {
        if (d == null) {
            d = new ArrayList();
            int i = 1;
            while (true) {
                String c = c(xd6.N0("SearchEngine" + i + "Name"));
                if (c == null) {
                    break;
                }
                String c2 = c(xd6.N0("SearchEngine" + i + "SearchURL"));
                String c3 = c(xd6.N0("SearchEngine" + i + "AutocompleteURL"));
                c(xd6.N0("SearchEngine" + i + "PrivacyPolicyURL"));
                d.add(new sz9(c, c2, c3));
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
