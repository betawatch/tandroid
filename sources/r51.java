// default package

import j$.util.DesugarCollections;
import java.nio.charset.Charset;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class r51 {
    public static final String c;
    public static final Set d;
    public static final r51 e;
    public static final r51 f;
    public final String a;
    public final String b;

    static {
        String a = c2f.a("hts/frbslgiggolai.o/0clgbthfra=snpoo", "tp:/ieaeogn.ogepscmvc/o/ac?omtjo_rt3");
        c = a;
        String a2 = c2f.a("hts/frbslgigp.ogepscmv/ieo/eaybtho", "tp:/ieaeogn-agolai.o/1frlglgc/aclg");
        String a3 = c2f.a("AzSCki82AwsLzKd5O8zo", "IayckHiZRO1EFl1aGoK");
        d = DesugarCollections.unmodifiableSet(new HashSet(Arrays.asList(new w34("proto"), new w34("json"))));
        e = new r51(a, null);
        f = new r51(a2, a3);
    }

    public r51(String str, String str2) {
        this.a = str;
        this.b = str2;
    }

    public static r51 a(byte[] bArr) {
        String str = new String(bArr, Charset.forName("UTF-8"));
        if (!str.startsWith("1$")) {
            kr5.i("Version marker missing from extras");
            return null;
        }
        String[] split = str.substring(2).split("\\Q\\\\E", 2);
        if (split.length != 2) {
            kr5.i("Extra is not a valid encoded LegacyFlgDestination");
            return null;
        }
        String str2 = split[0];
        if (str2.isEmpty()) {
            kr5.i("Missing endpoint in CCTDestination extras");
            return null;
        }
        String str3 = split[1];
        return new r51(str2, str3.isEmpty() ? null : str3);
    }
}
