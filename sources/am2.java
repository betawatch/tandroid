// default package

import java.util.Locale;
import java.util.Map;
import java.util.regex.Pattern;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class am2 extends gw5 {
    public static final Pattern e = zr6.n;

    /* JADX WARN: Removed duplicated region for block: B:27:0x00da  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0177  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x01cf  */
    @Override // gw5
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final sp6 b() {
        boolean z;
        String str;
        String str2;
        int i = this.d + 1;
        this.d = i;
        zr6 zr6Var = this.a;
        j01 j01Var = zr6Var.i;
        if (j01Var == null) {
            return e("]");
        }
        wub wubVar = (wub) j01Var.e;
        boolean z2 = j01Var.a;
        if (!j01Var.c) {
            zr6Var.i = (j01) j01Var.f;
            return e("]");
        }
        zr6Var.g = i;
        if (zr6Var.d() == '(') {
            this.d++;
            d();
            zr6 zr6Var2 = this.a;
            int i2 = this.d;
            zr6Var2.g = i2;
            int a = v3f.a(i2, zr6Var2.f);
            if (a == -1) {
                str = null;
            } else {
                char d = zr6Var2.d();
                String str3 = zr6Var2.f;
                int i3 = zr6Var2.g;
                String substring = d == '<' ? str3.substring(i3 + 1, a - 1) : str3.substring(i3, a);
                zr6Var2.g = a;
                str = u74.a(substring);
            }
            this.d = this.a.g;
            if (str != null) {
                d();
                String str4 = this.c;
                int i4 = this.d;
                if (e.matcher(str4.substring(i4 - 1, i4)).matches()) {
                    zr6 zr6Var3 = this.a;
                    int i5 = this.d;
                    zr6Var3.g = i5;
                    int c = v3f.c(i5, zr6Var3.f);
                    if (c == -1) {
                        str2 = null;
                    } else {
                        String substring2 = zr6Var3.f.substring(zr6Var3.g + 1, c - 1);
                        zr6Var3.g = c;
                        str2 = u74.a(substring2);
                    }
                    this.d = this.a.g;
                    d();
                } else {
                    str2 = null;
                }
                zr6 zr6Var4 = this.a;
                zr6Var4.g = this.d;
                if (zr6Var4.d() == ')') {
                    this.d++;
                    z = true;
                } else {
                    this.d = i;
                    z = false;
                }
                if (!z) {
                    int i6 = this.d;
                    zr6 zr6Var5 = this.a;
                    zr6Var5.g = i6;
                    if (i6 < zr6Var5.f.length() && zr6Var5.f.charAt(zr6Var5.g) == '[') {
                        int i7 = zr6Var5.g + 1;
                        int b = v3f.b(i7, zr6Var5.f);
                        int i8 = b - i7;
                        if (b != -1 && i8 <= 999 && b < zr6Var5.f.length() && zr6Var5.f.charAt(b) == ']') {
                            zr6Var5.g = b + 1;
                        }
                    }
                    int i9 = this.a.g;
                    this.d = i9;
                    int i10 = i9 - i6;
                    String substring3 = i10 > 2 ? this.c.substring(i6, i10 + i6) : !j01Var.d ? this.c.substring(j01Var.b, i) : null;
                    if (substring3 != null) {
                        Pattern pattern = u74.a;
                        String replaceAll = u74.c.matcher(substring3.substring(1, substring3.length() - 1).trim().toLowerCase(Locale.ROOT)).replaceAll(" ");
                        zr6 zr6Var6 = this.a;
                        zr6Var6.getClass();
                        zc6 zc6Var = (zc6) ((Map) zr6Var6.a.c).get(replaceAll);
                        if (zc6Var != null) {
                            str = zc6Var.h;
                            str2 = zc6Var.i;
                            z = true;
                        }
                    }
                }
                if (z) {
                    this.d = i;
                    zr6 zr6Var7 = this.a;
                    zr6Var7.i = (j01) zr6Var7.i.f;
                    return e("]");
                }
                os5 os5Var = z2 ? new os5(str, str2, (byte) 0) : new os5(str, str2, (byte) 1);
                sp6 sp6Var = (sp6) wubVar.f;
                while (sp6Var != null) {
                    sp6 sp6Var2 = (sp6) sp6Var.f;
                    os5Var.b(sp6Var);
                    sp6Var = sp6Var2;
                }
                jh3 jh3Var = (jh3) j01Var.g;
                zr6 zr6Var8 = this.a;
                zr6Var8.g = this.d;
                zr6Var8.e(jh3Var);
                this.d = this.a.g;
                sp6 sp6Var3 = (sp6) os5Var.c;
                sp6 sp6Var4 = (sp6) os5Var.d;
                if (sp6Var3 != sp6Var4) {
                    a1f.b(sp6Var3, sp6Var4);
                }
                wubVar.g();
                zr6 zr6Var9 = this.a;
                j01 j01Var2 = (j01) zr6Var9.i.f;
                zr6Var9.i = j01Var2;
                if (!z2) {
                    while (j01Var2 != null) {
                        if (!j01Var2.a) {
                            j01Var2.c = false;
                        }
                        j01Var2 = (j01) j01Var2.f;
                    }
                }
                return os5Var;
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

    @Override // gw5
    public final char c() {
        return ']';
    }
}
