// default package

import java.util.regex.Pattern;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class rf0 extends gr5 {
    public static final Pattern e = gn6.m;

    @Override // gr5
    public final wk6 b() {
        int i = this.d + 1;
        this.d = i;
        gn6 gn6Var = this.a;
        gn6Var.g = i;
        if (gn6Var.d() == '\n') {
            e24 e24Var = new e24((byte) 1);
            this.d++;
            return e24Var;
        }
        if (this.d < this.c.length()) {
            String str = this.c;
            int i2 = this.d;
            if (e.matcher(str.substring(i2, i2 + 1)).matches()) {
                String str2 = this.c;
                int i3 = this.d;
                this.a.getClass();
                ure ureVar = new ure(str2.substring(i3, i3 + 1));
                this.d++;
                return ureVar;
            }
        }
        return e("\\");
    }

    @Override // gr5
    public final char c() {
        return '\\';
    }
}
