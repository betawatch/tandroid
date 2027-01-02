// default package

import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class an7 extends gr5 {
    public static final Pattern e = Pattern.compile(" *$");

    @Override // gr5
    public final wk6 b() {
        this.d++;
        wk6 wk6Var = (wk6) this.b.d;
        if (wk6Var instanceof ure) {
            ure ureVar = (ure) wk6Var;
            if (ureVar.g.endsWith(" ")) {
                String str = ureVar.g;
                Matcher matcher = e.matcher(str);
                int end = matcher.find() ? matcher.end() - matcher.start() : 0;
                if (end > 0) {
                    ureVar.g = sr2.n(end, 0, str);
                }
                return end >= 2 ? new e24((byte) 1) : new e24((byte) 2);
            }
        }
        return new e24((byte) 2);
    }

    @Override // gr5
    public final char c() {
        return '\n';
    }
}
