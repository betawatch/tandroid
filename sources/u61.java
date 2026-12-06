// default package

import j$.util.DesugarCollections;
import java.nio.charset.Charset;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class u61 {
    public static final String c;
    public static final Set d;
    public static final u61 e;
    public static final u61 f;
    public final String a;
    public final String b;

    static {
        String a = x7f.a("hts/frbslgiggolai.o/0clgbthfra=snpoo", "tp:/ieaeogn.ogepscmvc/o/ac?omtjo_rt3");
        c = a;
        String a2 = x7f.a("hts/frbslgigp.ogepscmv/ieo/eaybtho", "tp:/ieaeogn-agolai.o/1frlglgc/aclg");
        String a3 = x7f.a("AzSCki82AwsLzKd5O8zo", "IayckHiZRO1EFl1aGoK");
        d = DesugarCollections.unmodifiableSet(new HashSet(Arrays.asList(new v54("proto"), new v54("json"))));
        e = new u61(a, null);
        f = new u61(a2, a3);
    }

    public u61(String str, String str2) {
        this.a = str;
        this.b = str2;
    }

    public static u61 a(byte[] bArr) {
        String str = new String(bArr, Charset.forName("UTF-8"));
        if (!str.startsWith("1$")) {
            eg6.i("Version marker missing from extras");
            return null;
        }
        String[] split = str.substring(2).split("\\Q\\\\E", 2);
        if (split.length != 2) {
            eg6.i("Extra is not a valid encoded LegacyFlgDestination");
            return null;
        }
        String str2 = split[0];
        if (str2.isEmpty()) {
            eg6.i("Missing endpoint in CCTDestination extras");
            return null;
        }
        String str3 = split[1];
        return new u61(str2, str3.isEmpty() ? null : str3);
    }
}
