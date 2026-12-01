// default package

import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class hp7 extends ws5 {
    public static final Pattern e = Pattern.compile(" *$");

    @Override // ws5
    public final fm6 b() {
        this.d++;
        fm6 fm6Var = (fm6) this.b.d;
        if (fm6Var instanceof tpb) {
            tpb tpbVar = (tpb) fm6Var;
            if (tpbVar.g.endsWith(" ")) {
                String str = tpbVar.g;
                Matcher matcher = e.matcher(str);
                int end = matcher.find() ? matcher.end() - matcher.start() : 0;
                if (end > 0) {
                    tpbVar.g = et2.m(end, 0, str);
                }
                return end >= 2 ? new y34((byte) 1) : new y34((byte) 2);
            }
        }
        return new y34((byte) 2);
    }

    @Override // ws5
    public final char c() {
        return '\n';
    }
}
