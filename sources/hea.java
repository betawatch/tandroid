// default package

import java.util.ArrayList;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes3.dex */
public final class hea {
    public static ArrayList d;
    public final String a;
    public final String b;
    public final String c;

    public hea(String str, String str2, String str3) {
        this.a = str;
        this.b = str2;
        this.c = str3;
    }

    public static hea a() {
        ArrayList b = b();
        return b.isEmpty() ? new hea("Google", "https://www.google.com/search?q=", "https://suggestqueries.google.com/complete/search?client=chrome&amp;q=") : (hea) b.get(Utilities.j(yxa.k0, b.size() - 1, 0));
    }

    public static ArrayList b() {
        if (d == null) {
            d = new ArrayList();
            int i = 1;
            while (true) {
                String c = c(xo6.N0("SearchEngine" + i + "Name"));
                if (c == null) {
                    break;
                }
                String c2 = c(xo6.N0("SearchEngine" + i + "SearchURL"));
                String c3 = c(xo6.N0("SearchEngine" + i + "AutocompleteURL"));
                c(xo6.N0("SearchEngine" + i + "PrivacyPolicyURL"));
                d.add(new hea(c, c2, c3));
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
