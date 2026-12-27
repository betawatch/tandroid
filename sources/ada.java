// default package

import java.util.ArrayList;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final class ada {
    public static ArrayList d;
    public final String a;
    public final String b;
    public final String c;

    public ada(String str, String str2, String str3) {
        this.a = str;
        this.b = str2;
        this.c = str3;
    }

    public static ada a() {
        ArrayList b = b();
        return b.isEmpty() ? new ada("Google", "https://www.google.com/search?q=", "https://suggestqueries.google.com/complete/search?client=chrome&amp;q=") : (ada) b.get(Utilities.j(pwa.k0, b.size() - 1, 0));
    }

    public static ArrayList b() {
        if (d == null) {
            d = new ArrayList();
            int i = 1;
            while (true) {
                String c = c(oo6.N0("SearchEngine" + i + "Name"));
                if (c == null) {
                    break;
                }
                String c2 = c(oo6.N0("SearchEngine" + i + "SearchURL"));
                String c3 = c(oo6.N0("SearchEngine" + i + "AutocompleteURL"));
                c(oo6.N0("SearchEngine" + i + "PrivacyPolicyURL"));
                d.add(new ada(c, c2, c3));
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
