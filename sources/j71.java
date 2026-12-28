// default package

import j$.util.DesugarCollections;
import java.nio.charset.Charset;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class j71 {
    public static final String c;
    public static final Set d;
    public static final j71 e;
    public static final j71 f;
    public final String a;
    public final String b;

    static {
        String a = xxh.a("hts/frbslgiggolai.o/0clgbthfra=snpoo", "tp:/ieaeogn.ogepscmvc/o/ac?omtjo_rt3");
        c = a;
        String a2 = xxh.a("hts/frbslgigp.ogepscmv/ieo/eaybtho", "tp:/ieaeogn-agolai.o/1frlglgc/aclg");
        String a3 = xxh.a("AzSCki82AwsLzKd5O8zo", "IayckHiZRO1EFl1aGoK");
        d = DesugarCollections.unmodifiableSet(new HashSet(Arrays.asList(new v64("proto"), new v64("json"))));
        e = new j71(a, null);
        f = new j71(a2, a3);
    }

    public j71(String str, String str2) {
        this.a = str;
        this.b = str2;
    }

    public static j71 a(byte[] bArr) {
        String str = new String(bArr, Charset.forName("UTF-8"));
        if (!str.startsWith("1$")) {
            ji6.l("Version marker missing from extras");
            return null;
        }
        String[] split = str.substring(2).split("\\Q\\\\E", 2);
        if (split.length != 2) {
            ji6.l("Extra is not a valid encoded LegacyFlgDestination");
            return null;
        }
        String str2 = split[0];
        if (str2.isEmpty()) {
            ji6.l("Missing endpoint in CCTDestination extras");
            return null;
        }
        String str3 = split[1];
        return new j71(str2, str3.isEmpty() ? null : str3);
    }
}
