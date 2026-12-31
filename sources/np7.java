// default package

import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class np7 extends et5 {
    public static final Pattern e = Pattern.compile(" *$");

    @Override // et5
    public final an6 b() {
        this.d++;
        an6 an6Var = (an6) this.b.d;
        if (an6Var instanceof pre) {
            pre preVar = (pre) an6Var;
            if (preVar.g.endsWith(" ")) {
                String str = preVar.g;
                Matcher matcher = e.matcher(str);
                int end = matcher.find() ? matcher.end() - matcher.start() : 0;
                if (end > 0) {
                    preVar.g = os2.n(end, 0, str);
                }
                return end >= 2 ? new x34((byte) 1) : new x34((byte) 2);
            }
        }
        return new x34((byte) 2);
    }

    @Override // et5
    public final char c() {
        return '\n';
    }
}
