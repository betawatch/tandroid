// default package

import java.util.Locale;
import java.util.Map;
import java.util.regex.Pattern;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class am2 extends iw5 {
    public static final Pattern e = bs6.n;

    /* JADX WARN: Removed duplicated region for block: B:27:0x00da  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0177  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x01cf  */
    @Override // iw5
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final up6 b() {
        boolean z;
        String str;
        String str2;
        int i = this.d + 1;
        this.d = i;
        bs6 bs6Var = this.a;
        j01 j01Var = bs6Var.i;
        if (j01Var == null) {
            return e("]");
        }
        yub yubVar = (yub) j01Var.e;
        boolean z2 = j01Var.a;
        if (!j01Var.c) {
            bs6Var.i = (j01) j01Var.f;
            return e("]");
        }
        bs6Var.g = i;
        if (bs6Var.d() == '(') {
            this.d++;
            d();
            bs6 bs6Var2 = this.a;
            int i2 = this.d;
            bs6Var2.g = i2;
            int a = x3f.a(i2, bs6Var2.f);
            if (a == -1) {
                str = null;
            } else {
                char d = bs6Var2.d();
                String str3 = bs6Var2.f;
                int i3 = bs6Var2.g;
                String substring = d == '<' ? str3.substring(i3 + 1, a - 1) : str3.substring(i3, a);
                bs6Var2.g = a;
                str = u74.a(substring);
            }
            this.d = this.a.g;
            if (str != null) {
                d();
                String str4 = this.c;
                int i4 = this.d;
                if (e.matcher(str4.substring(i4 - 1, i4)).matches()) {
                    bs6 bs6Var3 = this.a;
                    int i5 = this.d;
                    bs6Var3.g = i5;
                    int c = x3f.c(i5, bs6Var3.f);
                    if (c == -1) {
                        str2 = null;
                    } else {
                        String substring2 = bs6Var3.f.substring(bs6Var3.g + 1, c - 1);
                        bs6Var3.g = c;
                        str2 = u74.a(substring2);
                    }
                    this.d = this.a.g;
                    d();
                } else {
                    str2 = null;
                }
                bs6 bs6Var4 = this.a;
                bs6Var4.g = this.d;
                if (bs6Var4.d() == ')') {
                    this.d++;
                    z = true;
                } else {
                    this.d = i;
                    z = false;
                }
                if (!z) {
                    int i6 = this.d;
                    bs6 bs6Var5 = this.a;
                    bs6Var5.g = i6;
                    if (i6 < bs6Var5.f.length() && bs6Var5.f.charAt(bs6Var5.g) == '[') {
                        int i7 = bs6Var5.g + 1;
                        int b = x3f.b(i7, bs6Var5.f);
                        int i8 = b - i7;
                        if (b != -1 && i8 <= 999 && b < bs6Var5.f.length() && bs6Var5.f.charAt(b) == ']') {
                            bs6Var5.g = b + 1;
                        }
                    }
                    int i9 = this.a.g;
                    this.d = i9;
                    int i10 = i9 - i6;
                    String substring3 = i10 > 2 ? this.c.substring(i6, i10 + i6) : !j01Var.d ? this.c.substring(j01Var.b, i) : null;
                    if (substring3 != null) {
                        Pattern pattern = u74.a;
                        String replaceAll = u74.c.matcher(substring3.substring(1, substring3.length() - 1).trim().toLowerCase(Locale.ROOT)).replaceAll(" ");
                        bs6 bs6Var6 = this.a;
                        bs6Var6.getClass();
                        bd6 bd6Var = (bd6) ((Map) bs6Var6.a.c).get(replaceAll);
                        if (bd6Var != null) {
                            str = bd6Var.h;
                            str2 = bd6Var.i;
                            z = true;
                        }
                    }
                }
                if (z) {
                    this.d = i;
                    bs6 bs6Var7 = this.a;
                    bs6Var7.i = (j01) bs6Var7.i.f;
                    return e("]");
                }
                qs5 qs5Var = z2 ? new qs5(str, str2, (byte) 0) : new qs5(str, str2, (byte) 1);
                up6 up6Var = (up6) yubVar.f;
                while (up6Var != null) {
                    up6 up6Var2 = (up6) up6Var.f;
                    qs5Var.b(up6Var);
                    up6Var = up6Var2;
                }
                jh3 jh3Var = (jh3) j01Var.g;
                bs6 bs6Var8 = this.a;
                bs6Var8.g = this.d;
                bs6Var8.e(jh3Var);
                this.d = this.a.g;
                up6 up6Var3 = (up6) qs5Var.c;
                up6 up6Var4 = (up6) qs5Var.d;
                if (up6Var3 != up6Var4) {
                    c1f.b(up6Var3, up6Var4);
                }
                yubVar.g();
                bs6 bs6Var9 = this.a;
                j01 j01Var2 = (j01) bs6Var9.i.f;
                bs6Var9.i = j01Var2;
                if (!z2) {
                    while (j01Var2 != null) {
                        if (!j01Var2.a) {
                            j01Var2.c = false;
                        }
                        j01Var2 = (j01) j01Var2.f;
                    }
                }
                return qs5Var;
            }
            z = false;
        } else {
            z = false;
            str = null;
        }
        str2 = null;
        if (!z) {
        }
        if (z) {
        }
    }

    @Override // iw5
    public final char c() {
        return ']';
    }
}
