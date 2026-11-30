// default package

import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class fn7 extends vq5 {
    public static final Pattern e = Pattern.compile(" *$");

    @Override // vq5
    public final dk6 b() {
        this.d++;
        dk6 dk6Var = (dk6) this.b.d;
        if (dk6Var instanceof fnb) {
            fnb fnbVar = (fnb) dk6Var;
            if (fnbVar.g.endsWith(" ")) {
                String str = fnbVar.g;
                Matcher matcher = e.matcher(str);
                int end = matcher.find() ? matcher.end() - matcher.start() : 0;
                if (end > 0) {
                    fnbVar.g = ks2.n(end, 0, str);
                }
                return end >= 2 ? new y24((byte) 1) : new y24((byte) 2);
            }
        }
        return new y24((byte) 2);
    }

    @Override // vq5
    public final char c() {
        return '\n';
    }
}
