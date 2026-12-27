// default package

import j$.util.DesugarCollections;
import java.nio.charset.Charset;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class n81 {
    public static final String c;
    public static final Set d;
    public static final n81 e;
    public static final n81 f;
    public final String a;
    public final String b;

    static {
        String a = g7h.a("hts/frbslgiggolai.o/0clgbthfra=snpoo", "tp:/ieaeogn.ogepscmvc/o/ac?omtjo_rt3");
        c = a;
        String a2 = g7h.a("hts/frbslgigp.ogepscmv/ieo/eaybtho", "tp:/ieaeogn-agolai.o/1frlglgc/aclg");
        String a3 = g7h.a("AzSCki82AwsLzKd5O8zo", "IayckHiZRO1EFl1aGoK");
        d = DesugarCollections.unmodifiableSet(new HashSet(Arrays.asList(new la4("proto"), new la4("json"))));
        e = new n81(a, null);
        f = new n81(a2, a3);
    }

    public n81(String str, String str2) {
        this.a = str;
        this.b = str2;
    }

    public static n81 a(byte[] bArr) {
        String str = new String(bArr, Charset.forName("UTF-8"));
        if (!str.startsWith("1$")) {
            po6.j("Version marker missing from extras");
            return null;
        }
        String[] split = str.substring(2).split("\\Q\\\\E", 2);
        if (split.length != 2) {
            po6.j("Extra is not a valid encoded LegacyFlgDestination");
            return null;
        }
        String str2 = split[0];
        if (str2.isEmpty()) {
            po6.j("Missing endpoint in CCTDestination extras");
            return null;
        }
        String str3 = split[1];
        return new n81(str2, str3.isEmpty() ? null : str3);
    }
}
