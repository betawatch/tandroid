// default package

import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class my7 extends d16 {
    public static final Pattern e = Pattern.compile(" *$");

    @Override // d16
    public final bv6 b() {
        this.d++;
        bv6 bv6Var = (bv6) this.b.d;
        if (bv6Var instanceof z2c) {
            z2c z2cVar = (z2c) bv6Var;
            if (z2cVar.g.endsWith(" ")) {
                String str = z2cVar.g;
                Matcher matcher = e.matcher(str);
                int end = matcher.find() ? matcher.end() - matcher.start() : 0;
                if (end > 0) {
                    z2cVar.g = xv2.n(end, 0, str);
                }
                return end >= 2 ? new j84((byte) 1) : new j84((byte) 2);
            }
        }
        return new j84((byte) 2);
    }

    @Override // d16
    public final char c() {
        return '\n';
    }
}
