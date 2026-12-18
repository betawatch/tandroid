// default package

import java.util.Locale;
import java.util.Map;
import java.util.regex.Pattern;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class dn2 extends d16 {
    public static final Pattern e = vx6.n;

    /* JADX WARN: Removed duplicated region for block: B:27:0x00da  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0177  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x01cf  */
    @Override // d16
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final bv6 b() {
        boolean z;
        String str;
        String str2;
        int i = this.d + 1;
        this.d = i;
        vx6 vx6Var = this.a;
        z01 z01Var = vx6Var.i;
        if (z01Var == null) {
            return e("]");
        }
        z2c z2cVar = (z2c) z01Var.e;
        boolean z2 = z01Var.a;
        if (!z01Var.c) {
            vx6Var.i = (z01) z01Var.f;
            return e("]");
        }
        vx6Var.g = i;
        if (vx6Var.d() == '(') {
            this.d++;
            d();
            vx6 vx6Var2 = this.a;
            int i2 = this.d;
            vx6Var2.g = i2;
            int a = oef.a(i2, vx6Var2.f);
            if (a == -1) {
                str = null;
            } else {
                char d = vx6Var2.d();
                String str3 = vx6Var2.f;
                int i3 = vx6Var2.g;
                String substring = d == '<' ? str3.substring(i3 + 1, a - 1) : str3.substring(i3, a);
                vx6Var2.g = a;
                str = pa4.a(substring);
            }
            this.d = this.a.g;
            if (str != null) {
                d();
                String str4 = this.c;
                int i4 = this.d;
                if (e.matcher(str4.substring(i4 - 1, i4)).matches()) {
                    vx6 vx6Var3 = this.a;
                    int i5 = this.d;
                    vx6Var3.g = i5;
                    int c = oef.c(i5, vx6Var3.f);
                    if (c == -1) {
                        str2 = null;
                    } else {
                        String substring2 = vx6Var3.f.substring(vx6Var3.g + 1, c - 1);
                        vx6Var3.g = c;
                        str2 = pa4.a(substring2);
                    }
                    this.d = this.a.g;
                    d();
                } else {
                    str2 = null;
                }
                vx6 vx6Var4 = this.a;
                vx6Var4.g = this.d;
                if (vx6Var4.d() == ')') {
                    this.d++;
                    z = true;
                } else {
                    this.d = i;
                    z = false;
                }
                if (!z) {
                    int i6 = this.d;
                    vx6 vx6Var5 = this.a;
                    vx6Var5.g = i6;
                    if (i6 < vx6Var5.f.length() && vx6Var5.f.charAt(vx6Var5.g) == '[') {
                        int i7 = vx6Var5.g + 1;
                        int b = oef.b(i7, vx6Var5.f);
                        int i8 = b - i7;
                        if (b != -1 && i8 <= 999 && b < vx6Var5.f.length() && vx6Var5.f.charAt(b) == ']') {
                            vx6Var5.g = b + 1;
                        }
                    }
                    int i9 = this.a.g;
                    this.d = i9;
                    int i10 = i9 - i6;
                    String substring3 = i10 > 2 ? this.c.substring(i6, i10 + i6) : !z01Var.d ? this.c.substring(z01Var.b, i) : null;
                    if (substring3 != null) {
                        Pattern pattern = pa4.a;
                        String replaceAll = pa4.c.matcher(substring3.substring(1, substring3.length() - 1).trim().toLowerCase(Locale.ROOT)).replaceAll(" ");
                        vx6 vx6Var6 = this.a;
                        vx6Var6.getClass();
                        fi6 fi6Var = (fi6) ((Map) vx6Var6.a.c).get(replaceAll);
                        if (fi6Var != null) {
                            str = fi6Var.h;
                            str2 = fi6Var.i;
                            z = true;
                        }
                    }
                }
                if (z) {
                    this.d = i;
                    vx6 vx6Var7 = this.a;
                    vx6Var7.i = (z01) vx6Var7.i.f;
                    return e("]");
                }
                ix5 ix5Var = z2 ? new ix5(str, str2, (byte) 0) : new ix5(str, str2, (byte) 1);
                bv6 bv6Var = (bv6) z2cVar.f;
                while (bv6Var != null) {
                    bv6 bv6Var2 = (bv6) bv6Var.f;
                    ix5Var.b(bv6Var);
                    bv6Var = bv6Var2;
                }
                yj3 yj3Var = (yj3) z01Var.g;
                vx6 vx6Var8 = this.a;
                vx6Var8.g = this.d;
                vx6Var8.e(yj3Var);
                this.d = this.a.g;
                bv6 bv6Var3 = (bv6) ix5Var.c;
                bv6 bv6Var4 = (bv6) ix5Var.d;
                if (bv6Var3 != bv6Var4) {
                    qbf.b(bv6Var3, bv6Var4);
                }
                z2cVar.g();
                vx6 vx6Var9 = this.a;
                z01 z01Var2 = (z01) vx6Var9.i.f;
                vx6Var9.i = z01Var2;
                if (!z2) {
                    while (z01Var2 != null) {
                        if (!z01Var2.a) {
                            z01Var2.c = false;
                        }
                        z01Var2 = (z01) z01Var2.f;
                    }
                }
                return ix5Var;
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

    @Override // d16
    public final char c() {
        return ']';
    }
}
