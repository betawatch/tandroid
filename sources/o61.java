// default package

import j$.util.DesugarCollections;
import java.nio.charset.Charset;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class o61 {
    public static final String c;
    public static final Set d;
    public static final o61 e;
    public static final o61 f;
    public final String a;
    public final String b;

    static {
        String a = z5f.a("hts/frbslgiggolai.o/0clgbthfra=snpoo", "tp:/ieaeogn.ogepscmvc/o/ac?omtjo_rt3");
        c = a;
        String a2 = z5f.a("hts/frbslgigp.ogepscmv/ieo/eaybtho", "tp:/ieaeogn-agolai.o/1frlglgc/aclg");
        String a3 = z5f.a("AzSCki82AwsLzKd5O8zo", "IayckHiZRO1EFl1aGoK");
        d = DesugarCollections.unmodifiableSet(new HashSet(Arrays.asList(new q54("proto"), new q54("json"))));
        e = new o61(a, null);
        f = new o61(a2, a3);
    }

    public o61(String str, String str2) {
        this.a = str;
        this.b = str2;
    }

    public static o61 a(byte[] bArr) {
        String str = new String(bArr, Charset.forName("UTF-8"));
        if (!str.startsWith("1$")) {
            nf6.i("Version marker missing from extras");
            return null;
        }
        String[] split = str.substring(2).split("\\Q\\\\E", 2);
        if (split.length != 2) {
            nf6.i("Extra is not a valid encoded LegacyFlgDestination");
            return null;
        }
        String str2 = split[0];
        if (str2.isEmpty()) {
            nf6.i("Missing endpoint in CCTDestination extras");
            return null;
        }
        String str3 = split[1];
        return new o61(str2, str3.isEmpty() ? null : str3);
    }
}
