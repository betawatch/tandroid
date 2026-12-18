// default package

import j$.util.DesugarCollections;
import java.nio.charset.Charset;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class t71 {
    public static final String c;
    public static final Set d;
    public static final t71 e;
    public static final t71 f;
    public final String a;
    public final String b;

    static {
        String a = ilf.a("hts/frbslgiggolai.o/0clgbthfra=snpoo", "tp:/ieaeogn.ogepscmvc/o/ac?omtjo_rt3");
        c = a;
        String a2 = ilf.a("hts/frbslgigp.ogepscmv/ieo/eaybtho", "tp:/ieaeogn-agolai.o/1frlglgc/aclg");
        String a3 = ilf.a("AzSCki82AwsLzKd5O8zo", "IayckHiZRO1EFl1aGoK");
        d = DesugarCollections.unmodifiableSet(new HashSet(Arrays.asList(new k94("proto"), new k94("json"))));
        e = new t71(a, null);
        f = new t71(a2, a3);
    }

    public t71(String str, String str2) {
        this.a = str;
        this.b = str2;
    }

    public static t71 a(byte[] bArr) {
        String str = new String(bArr, Charset.forName("UTF-8"));
        if (!str.startsWith("1$")) {
            nn6.k("Version marker missing from extras");
            return null;
        }
        String[] split = str.substring(2).split("\\Q\\\\E", 2);
        if (split.length != 2) {
            nn6.k("Extra is not a valid encoded LegacyFlgDestination");
            return null;
        }
        String str2 = split[0];
        if (str2.isEmpty()) {
            nn6.k("Missing endpoint in CCTDestination extras");
            return null;
        }
        String str3 = split[1];
        return new t71(str2, str3.isEmpty() ? null : str3);
    }
}
