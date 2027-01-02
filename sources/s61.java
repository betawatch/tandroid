// default package

import j$.util.DesugarCollections;
import java.nio.charset.Charset;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class s61 {
    public static final String c;
    public static final Set d;
    public static final s61 e;
    public static final s61 f;
    public final String a;
    public final String b;

    static {
        String a = kbi.a("hts/frbslgiggolai.o/0clgbthfra=snpoo", "tp:/ieaeogn.ogepscmvc/o/ac?omtjo_rt3");
        c = a;
        String a2 = kbi.a("hts/frbslgigp.ogepscmv/ieo/eaybtho", "tp:/ieaeogn-agolai.o/1frlglgc/aclg");
        String a3 = kbi.a("AzSCki82AwsLzKd5O8zo", "IayckHiZRO1EFl1aGoK");
        d = DesugarCollections.unmodifiableSet(new HashSet(Arrays.asList(new g34("proto"), new g34("json"))));
        e = new s61(a, null);
        f = new s61(a2, a3);
    }

    public s61(String str, String str2) {
        this.a = str;
        this.b = str2;
    }

    public static s61 a(byte[] bArr) {
        String str = new String(bArr, Charset.forName("UTF-8"));
        if (!str.startsWith("1$")) {
            ld6.l("Version marker missing from extras");
            return null;
        }
        String[] split = str.substring(2).split("\\Q\\\\E", 2);
        if (split.length != 2) {
            ld6.l("Extra is not a valid encoded LegacyFlgDestination");
            return null;
        }
        String str2 = split[0];
        if (str2.isEmpty()) {
            ld6.l("Missing endpoint in CCTDestination extras");
            return null;
        }
        String str3 = split[1];
        return new s61(str2, str3.isEmpty() ? null : str3);
    }
}
