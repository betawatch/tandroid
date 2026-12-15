// default package

import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class is7 extends gw5 {
    public static final Pattern e = Pattern.compile(" *$");

    @Override // gw5
    public final sp6 b() {
        this.d++;
        sp6 sp6Var = (sp6) this.b.d;
        if (sp6Var instanceof wub) {
            wub wubVar = (wub) sp6Var;
            if (wubVar.g.endsWith(" ")) {
                String str = wubVar.g;
                Matcher matcher = e.matcher(str);
                int end = matcher.find() ? matcher.end() - matcher.start() : 0;
                if (end > 0) {
                    wubVar.g = zu2.l(end, 0, str);
                }
                return end >= 2 ? new q54((byte) 1) : new q54((byte) 2);
            }
        }
        return new q54((byte) 2);
    }

    @Override // gw5
    public final char c() {
        return '\n';
    }
}
