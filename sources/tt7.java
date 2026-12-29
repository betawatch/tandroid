// default package

import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class tt7 extends ow5 {
    public static final Pattern e = Pattern.compile(" *$");

    @Override // ow5
    public final rq6 b() {
        this.d++;
        rq6 rq6Var = (rq6) this.b.d;
        if (rq6Var instanceof nie) {
            nie nieVar = (nie) rq6Var;
            if (nieVar.g.endsWith(" ")) {
                String str = nieVar.g;
                Matcher matcher = e.matcher(str);
                int end = matcher.find() ? matcher.end() - matcher.start() : 0;
                if (end > 0) {
                    nieVar.g = eu2.n(end, 0, str);
                }
                return end >= 2 ? new v54((byte) 1) : new v54((byte) 2);
            }
        }
        return new v54((byte) 2);
    }

    @Override // ow5
    public final char c() {
        return '\n';
    }
}
