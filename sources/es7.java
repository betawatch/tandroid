// default package

import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class es7 extends dw5 {
    public static final Pattern e = Pattern.compile(" *$");

    @Override // dw5
    public final pp6 b() {
        this.d++;
        pp6 pp6Var = (pp6) this.b.d;
        if (pp6Var instanceof nub) {
            nub nubVar = (nub) pp6Var;
            if (nubVar.g.endsWith(" ")) {
                String str = nubVar.g;
                Matcher matcher = e.matcher(str);
                int end = matcher.find() ? matcher.end() - matcher.start() : 0;
                if (end > 0) {
                    nubVar.g = zu2.l(end, 0, str);
                }
                return end >= 2 ? new n54((byte) 1) : new n54((byte) 2);
            }
        }
        return new n54((byte) 2);
    }

    @Override // dw5
    public final char c() {
        return '\n';
    }
}
