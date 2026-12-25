// default package

import j$.util.DesugarCollections;
import java.nio.charset.Charset;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class r81 {
    public static final String c;
    public static final Set d;
    public static final r81 e;
    public static final r81 f;
    public final String a;
    public final String b;

    static {
        String a = nmf.a("hts/frbslgiggolai.o/0clgbthfra=snpoo", "tp:/ieaeogn.ogepscmvc/o/ac?omtjo_rt3");
        c = a;
        String a2 = nmf.a("hts/frbslgigp.ogepscmv/ieo/eaybtho", "tp:/ieaeogn-agolai.o/1frlglgc/aclg");
        String a3 = nmf.a("AzSCki82AwsLzKd5O8zo", "IayckHiZRO1EFl1aGoK");
        d = DesugarCollections.unmodifiableSet(new HashSet(Arrays.asList(new pa4("proto"), new pa4("json"))));
        e = new r81(a, null);
        f = new r81(a2, a3);
    }

    public r81(String str, String str2) {
        this.a = str;
        this.b = str2;
    }

    public static r81 a(byte[] bArr) {
        String str = new String(bArr, Charset.forName("UTF-8"));
        if (!str.startsWith("1$")) {
            to6.k("Version marker missing from extras");
            return null;
        }
        String[] split = str.substring(2).split("\\Q\\\\E", 2);
        if (split.length != 2) {
            to6.k("Extra is not a valid encoded LegacyFlgDestination");
            return null;
        }
        String str2 = split[0];
        if (str2.isEmpty()) {
            to6.k("Missing endpoint in CCTDestination extras");
            return null;
        }
        String str3 = split[1];
        return new r81(str2, str3.isEmpty() ? null : str3);
    }
}
