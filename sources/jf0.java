// default package

import java.util.regex.Pattern;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class jf0 extends gw5 {
    public static final Pattern e = zr6.m;

    @Override // gw5
    public final sp6 b() {
        int i = this.d + 1;
        this.d = i;
        zr6 zr6Var = this.a;
        zr6Var.g = i;
        if (zr6Var.d() == '\n') {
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
                wub wubVar = new wub(str2.substring(i3, i3 + 1));
                this.d++;
                return wubVar;
            }
        }
        return e("\\");
    }

    @Override // gw5
    public final char c() {
        return '\\';
    }
}
