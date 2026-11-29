// default package

import java.util.regex.Pattern;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class af0 extends rr5 {
    public static final Pattern e = fn6.m;

    @Override // rr5
    public final yk6 b() {
        int i = this.d + 1;
        this.d = i;
        fn6 fn6Var = this.a;
        fn6Var.g = i;
        if (fn6Var.d() == '\n') {
            u34 u34Var = new u34((byte) 1);
            this.d++;
            return u34Var;
        }
        if (this.d < this.c.length()) {
            String str = this.c;
            int i2 = this.d;
            if (e.matcher(str.substring(i2, i2 + 1)).matches()) {
                String str2 = this.c;
                int i3 = this.d;
                this.a.getClass();
                rnb rnbVar = new rnb(str2.substring(i3, i3 + 1));
                this.d++;
                return rnbVar;
            }
        }
        return e("\\");
    }

    @Override // rr5
    public final char c() {
        return '\\';
    }
}
