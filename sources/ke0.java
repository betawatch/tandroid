// default package

import java.util.regex.Pattern;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class ke0 extends ws5 {
    public static final Pattern e = mo6.m;

    @Override // ws5
    public final fm6 b() {
        int i = this.d + 1;
        this.d = i;
        mo6 mo6Var = this.a;
        mo6Var.g = i;
        if (mo6Var.d() == '\n') {
            y34 y34Var = new y34((byte) 1);
            this.d++;
            return y34Var;
        }
        if (this.d < this.c.length()) {
            String str = this.c;
            int i2 = this.d;
            if (e.matcher(str.substring(i2, i2 + 1)).matches()) {
                String str2 = this.c;
                int i3 = this.d;
                this.a.getClass();
                tpb tpbVar = new tpb(str2.substring(i3, i3 + 1));
                this.d++;
                return tpbVar;
            }
        }
        return e("\\");
    }

    @Override // ws5
    public final char c() {
        return '\\';
    }
}
