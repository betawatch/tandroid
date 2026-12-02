// default package

import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes.dex */
public final class hp7 extends vs5 {
    public static final Pattern e = Pattern.compile(" *$");

    @Override // vs5
    public final em6 b() {
        this.d++;
        em6 em6Var = (em6) this.b.d;
        if (em6Var instanceof vpb) {
            vpb vpbVar = (vpb) em6Var;
            if (vpbVar.g.endsWith(" ")) {
                String str = vpbVar.g;
                Matcher matcher = e.matcher(str);
                int end = matcher.find() ? matcher.end() - matcher.start() : 0;
                if (end > 0) {
                    vpbVar.g = et2.m(end, 0, str);
                }
                return end >= 2 ? new x34((byte) 1) : new x34((byte) 2);
            }
        }
        return new x34((byte) 2);
    }

    @Override // vs5
    public final char c() {
        return '\n';
    }
}
