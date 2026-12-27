// default package

import j$.util.DesugarCollections;
import java.nio.charset.Charset;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class m81 {
    public static final String c;
    public static final Set d;
    public static final m81 e;
    public static final m81 f;
    public final String a;
    public final String b;

    static {
        String a = s5h.a("hts/frbslgiggolai.o/0clgbthfra=snpoo", "tp:/ieaeogn.ogepscmvc/o/ac?omtjo_rt3");
        c = a;
        String a2 = s5h.a("hts/frbslgigp.ogepscmv/ieo/eaybtho", "tp:/ieaeogn-agolai.o/1frlglgc/aclg");
        String a3 = s5h.a("AzSCki82AwsLzKd5O8zo", "IayckHiZRO1EFl1aGoK");
        d = DesugarCollections.unmodifiableSet(new HashSet(Arrays.asList(new ka4("proto"), new ka4("json"))));
        e = new m81(a, null);
        f = new m81(a2, a3);
    }

    public m81(String str, String str2) {
        this.a = str;
        this.b = str2;
    }

    public static m81 a(byte[] bArr) {
        String str = new String(bArr, Charset.forName("UTF-8"));
        if (!str.startsWith("1$")) {
            no6.j("Version marker missing from extras");
            return null;
        }
        String[] split = str.substring(2).split("\\Q\\\\E", 2);
        if (split.length != 2) {
            no6.j("Extra is not a valid encoded LegacyFlgDestination");
            return null;
        }
        String str2 = split[0];
        if (str2.isEmpty()) {
            no6.j("Missing endpoint in CCTDestination extras");
            return null;
        }
        String str3 = split[1];
        return new m81(str2, str3.isEmpty() ? null : str3);
    }
}
