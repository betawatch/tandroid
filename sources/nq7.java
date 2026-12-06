// default package

import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class nq7 extends fu5 {
    public static final Pattern e = Pattern.compile(" *$");

    @Override // fu5
    public final pn6 b() {
        this.d++;
        pn6 pn6Var = (pn6) this.b.d;
        if (pn6Var instanceof isb) {
            isb isbVar = (isb) pn6Var;
            if (isbVar.g.endsWith(" ")) {
                String str = isbVar.g;
                Matcher matcher = e.matcher(str);
                int end = matcher.find() ? matcher.end() - matcher.start() : 0;
                if (end > 0) {
                    isbVar.g = gu2.m(end, 0, str);
                }
                return end >= 2 ? new x44((byte) 1) : new x44((byte) 2);
            }
        }
        return new x44((byte) 2);
    }

    @Override // fu5
    public final char c() {
        return '\n';
    }
}
