// default package

import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public final class mt7 extends sw5 {
    public static final Pattern e = Pattern.compile(" *$");

    @Override // sw5
    public final jq6 b() {
        this.d++;
        jq6 jq6Var = (jq6) this.b.d;
        if (jq6Var instanceof exb) {
            exb exbVar = (exb) jq6Var;
            if (exbVar.g.endsWith(" ")) {
                String str = exbVar.g;
                Matcher matcher = e.matcher(str);
                int end = matcher.find() ? matcher.end() - matcher.start() : 0;
                if (end > 0) {
                    exbVar.g = xu2.l(end, 0, str);
                }
                return end >= 2 ? new o54((byte) 1) : new o54((byte) 2);
            }
        }
        return new o54((byte) 2);
    }

    @Override // sw5
    public final char c() {
        return '\n';
    }
}
