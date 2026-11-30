// default package

import java.util.regex.Pattern;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class ae0 extends zr5 {
    public static final Pattern e = on6.m;

    @Override // zr5
    public final hl6 b() {
        int i = this.d + 1;
        this.d = i;
        on6 on6Var = this.a;
        on6Var.g = i;
        if (on6Var.d() == '\n') {
            b34 b34Var = new b34((byte) 1);
            this.d++;
            return b34Var;
        }
        if (this.d < this.c.length()) {
            String str = this.c;
            int i2 = this.d;
            if (e.matcher(str.substring(i2, i2 + 1)).matches()) {
                String str2 = this.c;
                int i3 = this.d;
                this.a.getClass();
                nob nobVar = new nob(str2.substring(i3, i3 + 1));
                this.d++;
                return nobVar;
            }
        }
        return e("\\");
    }

    @Override // zr5
    public final char c() {
        return '\\';
    }
}
