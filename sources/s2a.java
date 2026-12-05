// default package

import java.util.ArrayList;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes3.dex */
public final class s2a {
    public static ArrayList d;
    public final String a;
    public final String b;
    public final String c;

    public s2a(String str, String str2, String str3) {
        this.a = str;
        this.b = str2;
        this.c = str3;
    }

    public static s2a a() {
        ArrayList b = b();
        return b.isEmpty() ? new s2a("Google", "https://www.google.com/search?q=", "https://suggestqueries.google.com/complete/search?client=chrome&amp;q=") : (s2a) b.get(Utilities.j(tla.l0, b.size() - 1, 0));
    }

    public static ArrayList b() {
        if (d == null) {
            d = new ArrayList();
            int i = 1;
            while (true) {
                String c = c(ag6.N0("SearchEngine" + i + "Name"));
                if (c == null) {
                    break;
                }
                String c2 = c(ag6.N0("SearchEngine" + i + "SearchURL"));
                String c3 = c(ag6.N0("SearchEngine" + i + "AutocompleteURL"));
                c(ag6.N0("SearchEngine" + i + "PrivacyPolicyURL"));
                d.add(new s2a(c, c2, c3));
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
