// default package

import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class uz7 extends c26 {
    public static final Pattern e = Pattern.compile(" *$");

    @Override // c26
    public final ew6 b() {
        this.d++;
        ew6 ew6Var = (ew6) this.b.d;
        if (ew6Var instanceof fod) {
            fod fodVar = (fod) ew6Var;
            if (fodVar.g.endsWith(" ")) {
                String str = fodVar.g;
                Matcher matcher = e.matcher(str);
                int end = matcher.find() ? matcher.end() - matcher.start() : 0;
                if (end > 0) {
                    fodVar.g = sw2.n(end, 0, str);
                }
                return end >= 2 ? new k94((byte) 1) : new k94((byte) 2);
            }
        }
        return new k94((byte) 2);
    }

    @Override // c26
    public final char c() {
        return '\n';
    }
}
