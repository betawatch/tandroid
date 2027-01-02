// default package

import java.util.ArrayList;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes3.dex */
public final class sv9 {
    public static ArrayList d;
    public final String a;
    public final String b;
    public final String c;

    public sv9(String str, String str2, String str3) {
        this.a = str;
        this.b = str2;
        this.c = str3;
    }

    public static sv9 a() {
        ArrayList b = b();
        return b.isEmpty() ? new sv9("Google", "https://www.google.com/search?q=", "https://suggestqueries.google.com/complete/search?client=chrome&amp;q=") : (sv9) b.get(Utilities.j(yda.k0, b.size() - 1, 0));
    }

    public static ArrayList b() {
        if (d == null) {
            d = new ArrayList();
            int i = 1;
            while (true) {
                String c = c(md6.N0("SearchEngine" + i + "Name"));
                if (c == null) {
                    break;
                }
                String c2 = c(md6.N0("SearchEngine" + i + "SearchURL"));
                String c3 = c(md6.N0("SearchEngine" + i + "AutocompleteURL"));
                c(md6.N0("SearchEngine" + i + "PrivacyPolicyURL"));
                d.add(new sv9(c, c2, c3));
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
