// default package

import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class os7 extends mw5 {
    public static final Pattern e = Pattern.compile(" *$");

    @Override // mw5
    public final wp6 b() {
        this.d++;
        wp6 wp6Var = (wp6) this.b.d;
        if (wp6Var instanceof rfe) {
            rfe rfeVar = (rfe) wp6Var;
            if (rfeVar.g.endsWith(" ")) {
                String str = rfeVar.g;
                Matcher matcher = e.matcher(str);
                int end = matcher.find() ? matcher.end() - matcher.start() : 0;
                if (end > 0) {
                    rfeVar.g = du2.n(end, 0, str);
                }
                return end >= 2 ? new u54((byte) 1) : new u54((byte) 2);
            }
        }
        return new u54((byte) 2);
    }

    @Override // mw5
    public final char c() {
        return '\n';
    }
}
