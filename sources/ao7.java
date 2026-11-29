// default package

import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class ao7 extends rr5 {
    public static final Pattern e = Pattern.compile(" *$");

    @Override // rr5
    public final yk6 b() {
        this.d++;
        yk6 yk6Var = (yk6) this.b.d;
        if (yk6Var instanceof rnb) {
            rnb rnbVar = (rnb) yk6Var;
            if (rnbVar.g.endsWith(" ")) {
                String str = rnbVar.g;
                Matcher matcher = e.matcher(str);
                int end = matcher.find() ? matcher.end() - matcher.start() : 0;
                if (end > 0) {
                    rnbVar.g = ht2.n(end, 0, str);
                }
                return end >= 2 ? new u34((byte) 1) : new u34((byte) 2);
            }
        }
        return new u34((byte) 2);
    }

    @Override // rr5
    public final char c() {
        return '\n';
    }
}
