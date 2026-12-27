// default package

import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class gz7 extends a26 {
    public static final Pattern e = Pattern.compile(" *$");

    @Override // a26
    public final cw6 b() {
        this.d++;
        cw6 cw6Var = (cw6) this.b.d;
        if (cw6Var instanceof wmd) {
            wmd wmdVar = (wmd) cw6Var;
            if (wmdVar.g.endsWith(" ")) {
                String str = wmdVar.g;
                Matcher matcher = e.matcher(str);
                int end = matcher.find() ? matcher.end() - matcher.start() : 0;
                if (end > 0) {
                    wmdVar.g = rw2.n(end, 0, str);
                }
                return end >= 2 ? new j94((byte) 1) : new j94((byte) 2);
            }
        }
        return new j94((byte) 2);
    }

    @Override // a26
    public final char c() {
        return '\n';
    }
}
