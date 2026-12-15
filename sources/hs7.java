// default package

import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class hs7 extends fw5 {
    public static final Pattern e = Pattern.compile(" *$");

    @Override // fw5
    public final rp6 b() {
        this.d++;
        rp6 rp6Var = (rp6) this.b.d;
        if (rp6Var instanceof uub) {
            uub uubVar = (uub) rp6Var;
            if (uubVar.g.endsWith(" ")) {
                String str = uubVar.g;
                Matcher matcher = e.matcher(str);
                int end = matcher.find() ? matcher.end() - matcher.start() : 0;
                if (end > 0) {
                    uubVar.g = zu2.l(end, 0, str);
                }
                return end >= 2 ? new p54((byte) 1) : new p54((byte) 2);
            }
        }
        return new p54((byte) 2);
    }

    @Override // fw5
    public final char c() {
        return '\n';
    }
}
