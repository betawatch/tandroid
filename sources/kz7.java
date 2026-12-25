// default package

import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class kz7 extends g26 {
    public static final Pattern e = Pattern.compile(" *$");

    @Override // g26
    public final iw6 b() {
        this.d++;
        iw6 iw6Var = (iw6) this.b.d;
        if (iw6Var instanceof u3c) {
            u3c u3cVar = (u3c) iw6Var;
            if (u3cVar.g.endsWith(" ")) {
                String str = u3cVar.g;
                Matcher matcher = e.matcher(str);
                int end = matcher.find() ? matcher.end() - matcher.start() : 0;
                if (end > 0) {
                    u3cVar.g = yw2.n(end, 0, str);
                }
                return end >= 2 ? new o94((byte) 1) : new o94((byte) 2);
            }
        }
        return new o94((byte) 2);
    }

    @Override // g26
    public final char c() {
        return '\n';
    }
}
