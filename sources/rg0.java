// default package

import java.util.regex.Pattern;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class rg0 extends a26 {
    public static final Pattern e = ky6.m;

    @Override // a26
    public final cw6 b() {
        int i = this.d + 1;
        this.d = i;
        ky6 ky6Var = this.a;
        ky6Var.g = i;
        if (ky6Var.d() == '\n') {
            j94 j94Var = new j94((byte) 1);
            this.d++;
            return j94Var;
        }
        if (this.d < this.c.length()) {
            String str = this.c;
            int i2 = this.d;
            if (e.matcher(str.substring(i2, i2 + 1)).matches()) {
                String str2 = this.c;
                int i3 = this.d;
                this.a.getClass();
                wmd wmdVar = new wmd(str2.substring(i3, i3 + 1));
                this.d++;
                return wmdVar;
            }
        }
        return e("\\");
    }

    @Override // a26
    public final char c() {
        return '\\';
    }
}
