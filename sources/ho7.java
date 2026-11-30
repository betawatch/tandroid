// default package

import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class ho7 extends zr5 {
    public static final Pattern e = Pattern.compile(" *$");

    @Override // zr5
    public final hl6 b() {
        this.d++;
        hl6 hl6Var = (hl6) this.b.d;
        if (hl6Var instanceof nob) {
            nob nobVar = (nob) hl6Var;
            if (nobVar.g.endsWith(" ")) {
                String str = nobVar.g;
                Matcher matcher = e.matcher(str);
                int end = matcher.find() ? matcher.end() - matcher.start() : 0;
                if (end > 0) {
                    nobVar.g = ls2.m(end, 0, str);
                }
                return end >= 2 ? new b34((byte) 1) : new b34((byte) 2);
            }
        }
        return new b34((byte) 2);
    }

    @Override // zr5
    public final char c() {
        return '\n';
    }
}
