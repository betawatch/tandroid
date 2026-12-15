// default package

import java.util.regex.Pattern;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class jf0 extends iw5 {
    public static final Pattern e = bs6.m;

    @Override // iw5
    public final up6 b() {
        int i = this.d + 1;
        this.d = i;
        bs6 bs6Var = this.a;
        bs6Var.g = i;
        if (bs6Var.d() == '\n') {
            q54 q54Var = new q54((byte) 1);
            this.d++;
            return q54Var;
        }
        if (this.d < this.c.length()) {
            String str = this.c;
            int i2 = this.d;
            if (e.matcher(str.substring(i2, i2 + 1)).matches()) {
                String str2 = this.c;
                int i3 = this.d;
                this.a.getClass();
                yub yubVar = new yub(str2.substring(i3, i3 + 1));
                this.d++;
                return yubVar;
            }
        }
        return e("\\");
    }

    @Override // iw5
    public final char c() {
        return '\\';
    }
}
