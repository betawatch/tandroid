// default package

import java.util.regex.Pattern;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class if0 extends jv5 {
    public static final Pattern e = dr6.m;

    @Override // jv5
    public final vo6 b() {
        int i = this.d + 1;
        this.d = i;
        dr6 dr6Var = this.a;
        dr6Var.g = i;
        if (dr6Var.d() == '\n') {
            b54 b54Var = new b54((byte) 1);
            this.d++;
            return b54Var;
        }
        if (this.d < this.c.length()) {
            String str = this.c;
            int i2 = this.d;
            if (e.matcher(str.substring(i2, i2 + 1)).matches()) {
                String str2 = this.c;
                int i3 = this.d;
                this.a.getClass();
                etb etbVar = new etb(str2.substring(i3, i3 + 1));
                this.d++;
                return etbVar;
            }
        }
        return e("\\");
    }

    @Override // jv5
    public final char c() {
        return '\\';
    }
}
