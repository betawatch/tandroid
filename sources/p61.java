// default package

import j$.util.DesugarCollections;
import java.nio.charset.Charset;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes.dex */
public final class p61 {
    public static final String c;
    public static final Set d;
    public static final p61 e;
    public static final p61 f;
    public final String a;
    public final String b;

    static {
        String a = z5f.a("hts/frbslgiggolai.o/0clgbthfra=snpoo", "tp:/ieaeogn.ogepscmvc/o/ac?omtjo_rt3");
        c = a;
        String a2 = z5f.a("hts/frbslgigp.ogepscmv/ieo/eaybtho", "tp:/ieaeogn-agolai.o/1frlglgc/aclg");
        String a3 = z5f.a("AzSCki82AwsLzKd5O8zo", "IayckHiZRO1EFl1aGoK");
        d = DesugarCollections.unmodifiableSet(new HashSet(Arrays.asList(new r54("proto"), new r54("json"))));
        e = new p61(a, null);
        f = new p61(a2, a3);
    }

    public p61(String str, String str2) {
        this.a = str;
        this.b = str2;
    }

    public static p61 a(byte[] bArr) {
        String str = new String(bArr, Charset.forName("UTF-8"));
        if (!str.startsWith("1$")) {
            pf6.i("Version marker missing from extras");
            return null;
        }
        String[] split = str.substring(2).split("\\Q\\\\E", 2);
        if (split.length != 2) {
            pf6.i("Extra is not a valid encoded LegacyFlgDestination");
            return null;
        }
        String str2 = split[0];
        if (str2.isEmpty()) {
            pf6.i("Missing endpoint in CCTDestination extras");
            return null;
        }
        String str3 = split[1];
        return new p61(str2, str3.isEmpty() ? null : str3);
    }
}
