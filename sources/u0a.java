// default package

import java.util.ArrayList;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class u0a {
    public static ArrayList d;
    public final String a;
    public final String b;
    public final String c;

    public u0a(String str, String str2, String str3) {
        this.a = str;
        this.b = str2;
        this.c = str3;
    }

    public static u0a a() {
        ArrayList b = b();
        return b.isEmpty() ? new u0a("Google", "https://www.google.com/search?q=", "https://suggestqueries.google.com/complete/search?client=chrome&amp;q=") : (u0a) b.get(Utilities.j(vja.m0, b.size() - 1, 0));
    }

    public static ArrayList b() {
        if (d == null) {
            d = new ArrayList();
            int i = 1;
            while (true) {
                String c = c(ve6.N0("SearchEngine" + i + "Name"));
                if (c == null) {
                    break;
                }
                String c2 = c(ve6.N0("SearchEngine" + i + "SearchURL"));
                String c3 = c(ve6.N0("SearchEngine" + i + "AutocompleteURL"));
                c(ve6.N0("SearchEngine" + i + "PrivacyPolicyURL"));
                d.add(new u0a(c, c2, c3));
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
