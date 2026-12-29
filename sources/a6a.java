// default package

import java.util.ArrayList;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes3.dex */
public final class a6a {
    public static ArrayList d;
    public final String a;
    public final String b;
    public final String c;

    public a6a(String str, String str2, String str3) {
        this.a = str;
        this.b = str2;
        this.c = str3;
    }

    public static a6a a() {
        ArrayList b = b();
        return b.isEmpty() ? new a6a("Google", "https://www.google.com/search?q=", "https://suggestqueries.google.com/complete/search?client=chrome&amp;q=") : (a6a) b.get(Utilities.j(apa.k0, b.size() - 1, 0));
    }

    public static ArrayList b() {
        if (d == null) {
            d = new ArrayList();
            int i = 1;
            while (true) {
                String c = c(fj6.N0("SearchEngine" + i + "Name"));
                if (c == null) {
                    break;
                }
                String c2 = c(fj6.N0("SearchEngine" + i + "SearchURL"));
                String c3 = c(fj6.N0("SearchEngine" + i + "AutocompleteURL"));
                c(fj6.N0("SearchEngine" + i + "PrivacyPolicyURL"));
                d.add(new a6a(c, c2, c3));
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
