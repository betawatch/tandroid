// default package

import java.util.ArrayList;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class d3a {
    public static ArrayList d;
    public final String a;
    public final String b;
    public final String c;

    public d3a(String str, String str2, String str3) {
        this.a = str;
        this.b = str2;
        this.c = str3;
    }

    public static d3a a() {
        ArrayList b = b();
        return b.isEmpty() ? new d3a("Google", "https://www.google.com/search?q=", "https://suggestqueries.google.com/complete/search?client=chrome&amp;q=") : (d3a) b.get(Utilities.j(fma.l0, b.size() - 1, 0));
    }

    public static ArrayList b() {
        if (d == null) {
            d = new ArrayList();
            int i = 1;
            while (true) {
                String c = c(fg6.N0("SearchEngine" + i + "Name"));
                if (c == null) {
                    break;
                }
                String c2 = c(fg6.N0("SearchEngine" + i + "SearchURL"));
                String c3 = c(fg6.N0("SearchEngine" + i + "AutocompleteURL"));
                c(fg6.N0("SearchEngine" + i + "PrivacyPolicyURL"));
                d.add(new d3a(c, c2, c3));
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
