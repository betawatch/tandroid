// default package

import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class ir7 extends iv5 {
    public static final Pattern e = Pattern.compile(" *$");

    @Override // iv5
    public final uo6 b() {
        this.d++;
        uo6 uo6Var = (uo6) this.b.d;
        if (uo6Var instanceof zsb) {
            zsb zsbVar = (zsb) uo6Var;
            if (zsbVar.g.endsWith(" ")) {
                String str = zsbVar.g;
                Matcher matcher = e.matcher(str);
                int end = matcher.find() ? matcher.end() - matcher.start() : 0;
                if (end > 0) {
                    zsbVar.g = ku2.m(end, 0, str);
                }
                return end >= 2 ? new z44((byte) 1) : new z44((byte) 2);
            }
        }
        return new z44((byte) 2);
    }

    @Override // iv5
    public final char c() {
        return '\n';
    }
}
