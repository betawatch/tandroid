// default package

import java.util.regex.Pattern;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class ug0 extends k26 {
    public static final Pattern e = fz6.m;

    @Override // k26
    public final lw6 b() {
        int i = this.d + 1;
        this.d = i;
        fz6 fz6Var = this.a;
        fz6Var.g = i;
        if (fz6Var.d() == '\n') {
            q94 q94Var = new q94((byte) 1);
            this.d++;
            return q94Var;
        }
        if (this.d < this.c.length()) {
            String str = this.c;
            int i2 = this.d;
            if (e.matcher(str.substring(i2, i2 + 1)).matches()) {
                String str2 = this.c;
                int i3 = this.d;
                this.a.getClass();
                a5c a5cVar = new a5c(str2.substring(i3, i3 + 1));
                this.d++;
                return a5cVar;
            }
        }
        return e("\\");
    }

    @Override // k26
    public final char c() {
        return '\\';
    }
}
