// default package

import j$.util.DesugarCollections;
import java.nio.charset.Charset;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class c71 {
    public static final String c;
    public static final Set d;
    public static final c71 e;
    public static final c71 f;
    public final String a;
    public final String b;

    static {
        String a = raf.a("hts/frbslgiggolai.o/0clgbthfra=snpoo", "tp:/ieaeogn.ogepscmvc/o/ac?omtjo_rt3");
        c = a;
        String a2 = raf.a("hts/frbslgigp.ogepscmv/ieo/eaybtho", "tp:/ieaeogn-agolai.o/1frlglgc/aclg");
        String a3 = raf.a("AzSCki82AwsLzKd5O8zo", "IayckHiZRO1EFl1aGoK");
        d = DesugarCollections.unmodifiableSet(new HashSet(Arrays.asList(new o64("proto"), new o64("json"))));
        e = new c71(a, null);
        f = new c71(a2, a3);
    }

    public c71(String str, String str2) {
        this.a = str;
        this.b = str2;
    }

    public static c71 a(byte[] bArr) {
        String str = new String(bArr, Charset.forName("UTF-8"));
        if (!str.startsWith("1$")) {
            ji6.j("Version marker missing from extras");
            return null;
        }
        String[] split = str.substring(2).split("\\Q\\\\E", 2);
        if (split.length != 2) {
            ji6.j("Extra is not a valid encoded LegacyFlgDestination");
            return null;
        }
        String str2 = split[0];
        if (str2.isEmpty()) {
            ji6.j("Missing endpoint in CCTDestination extras");
            return null;
        }
        String str3 = split[1];
        return new c71(str2, str3.isEmpty() ? null : str3);
    }
}
