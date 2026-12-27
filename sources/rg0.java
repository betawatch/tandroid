// default package

import java.util.regex.Pattern;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class rg0 extends c26 {
    public static final Pattern e = yy6.m;

    @Override // c26
    public final ew6 b() {
        int i = this.d + 1;
        this.d = i;
        yy6 yy6Var = this.a;
        yy6Var.g = i;
        if (yy6Var.d() == '\n') {
            k94 k94Var = new k94((byte) 1);
            this.d++;
            return k94Var;
        }
        if (this.d < this.c.length()) {
            String str = this.c;
            int i2 = this.d;
            if (e.matcher(str.substring(i2, i2 + 1)).matches()) {
                String str2 = this.c;
                int i3 = this.d;
                this.a.getClass();
                fod fodVar = new fod(str2.substring(i3, i3 + 1));
                this.d++;
                return fodVar;
            }
        }
        return e("\\");
    }

    @Override // c26
    public final char c() {
        return '\\';
    }
}
