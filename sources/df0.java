// default package

import java.util.regex.Pattern;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class df0 extends fu5 {
    public static final Pattern e = wp6.m;

    @Override // fu5
    public final pn6 b() {
        int i = this.d + 1;
        this.d = i;
        wp6 wp6Var = this.a;
        wp6Var.g = i;
        if (wp6Var.d() == '\n') {
            x44 x44Var = new x44((byte) 1);
            this.d++;
            return x44Var;
        }
        if (this.d < this.c.length()) {
            String str = this.c;
            int i2 = this.d;
            if (e.matcher(str.substring(i2, i2 + 1)).matches()) {
                String str2 = this.c;
                int i3 = this.d;
                this.a.getClass();
                isb isbVar = new isb(str2.substring(i3, i3 + 1));
                this.d++;
                return isbVar;
            }
        }
        return e("\\");
    }

    @Override // fu5
    public final char c() {
        return '\\';
    }
}
