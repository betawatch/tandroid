// default package

import java.util.ArrayList;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class ly9 {
    public static ArrayList d;
    public final String a;
    public final String b;
    public final String c;

    public ly9(String str, String str2, String str3) {
        this.a = str;
        this.b = str2;
        this.c = str3;
    }

    public static ly9 a() {
        ArrayList b = b();
        return b.isEmpty() ? new ly9("Google", "https://www.google.com/search?q=", "https://suggestqueries.google.com/complete/search?client=chrome&amp;q=") : (ly9) b.get(Utilities.j(kha.m0, b.size() - 1, 0));
    }

    public static ArrayList b() {
        if (d == null) {
            d = new ArrayList();
            int i = 1;
            while (true) {
                String c = c(sc6.N0("SearchEngine" + i + "Name"));
                if (c == null) {
                    break;
                }
                String c2 = c(sc6.N0("SearchEngine" + i + "SearchURL"));
                String c3 = c(sc6.N0("SearchEngine" + i + "AutocompleteURL"));
                c(sc6.N0("SearchEngine" + i + "PrivacyPolicyURL"));
                d.add(new ly9(c, c2, c3));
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
