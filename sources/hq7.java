// default package

import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class hq7 extends yt5 {
    public static final Pattern e = Pattern.compile(" *$");

    @Override // yt5
    public final jn6 b() {
        this.d++;
        jn6 jn6Var = (jn6) this.b.d;
        if (jn6Var instanceof bsb) {
            bsb bsbVar = (bsb) jn6Var;
            if (bsbVar.g.endsWith(" ")) {
                String str = bsbVar.g;
                Matcher matcher = e.matcher(str);
                int end = matcher.find() ? matcher.end() - matcher.start() : 0;
                if (end > 0) {
                    bsbVar.g = zt2.m(end, 0, str);
                }
                return end >= 2 ? new t44((byte) 1) : new t44((byte) 2);
            }
        }
        return new t44((byte) 2);
    }

    @Override // yt5
    public final char c() {
        return '\n';
    }
}
