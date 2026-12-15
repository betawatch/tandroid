// default package

import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class ks7 extends iw5 {
    public static final Pattern e = Pattern.compile(" *$");

    @Override // iw5
    public final up6 b() {
        this.d++;
        up6 up6Var = (up6) this.b.d;
        if (up6Var instanceof yub) {
            yub yubVar = (yub) up6Var;
            if (yubVar.g.endsWith(" ")) {
                String str = yubVar.g;
                Matcher matcher = e.matcher(str);
                int end = matcher.find() ? matcher.end() - matcher.start() : 0;
                if (end > 0) {
                    yubVar.g = zu2.l(end, 0, str);
                }
                return end >= 2 ? new q54((byte) 1) : new q54((byte) 2);
            }
        }
        return new q54((byte) 2);
    }

    @Override // iw5
    public final char c() {
        return '\n';
    }
}
