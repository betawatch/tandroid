// default package

import java.util.Locale;
import java.util.Map;
import java.util.regex.Pattern;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class am2 extends fw5 {
    public static final Pattern e = yr6.n;

    /* JADX WARN: Removed duplicated region for block: B:27:0x00da  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0177  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x01cf  */
    @Override // fw5
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final rp6 b() {
        boolean z;
        String str;
        String str2;
        int i = this.d + 1;
        this.d = i;
        yr6 yr6Var = this.a;
        j01 j01Var = yr6Var.i;
        if (j01Var == null) {
            return e("]");
        }
        uub uubVar = (uub) j01Var.e;
        boolean z2 = j01Var.a;
        if (!j01Var.c) {
            yr6Var.i = (j01) j01Var.f;
            return e("]");
        }
        yr6Var.g = i;
        if (yr6Var.d() == '(') {
            this.d++;
            d();
            yr6 yr6Var2 = this.a;
            int i2 = this.d;
            yr6Var2.g = i2;
            int a = t3f.a(i2, yr6Var2.f);
            if (a == -1) {
                str = null;
            } else {
                char d = yr6Var2.d();
                String str3 = yr6Var2.f;
                int i3 = yr6Var2.g;
                String substring = d == '<' ? str3.substring(i3 + 1, a - 1) : str3.substring(i3, a);
                yr6Var2.g = a;
                str = t74.a(substring);
            }
            this.d = this.a.g;
            if (str != null) {
                d();
                String str4 = this.c;
                int i4 = this.d;
                if (e.matcher(str4.substring(i4 - 1, i4)).matches()) {
                    yr6 yr6Var3 = this.a;
                    int i5 = this.d;
                    yr6Var3.g = i5;
                    int c = t3f.c(i5, yr6Var3.f);
                    if (c == -1) {
                        str2 = null;
                    } else {
                        String substring2 = yr6Var3.f.substring(yr6Var3.g + 1, c - 1);
                        yr6Var3.g = c;
                        str2 = t74.a(substring2);
                    }
                    this.d = this.a.g;
                    d();
                } else {
                    str2 = null;
                }
                yr6 yr6Var4 = this.a;
                yr6Var4.g = this.d;
                if (yr6Var4.d() == ')') {
                    this.d++;
                    z = true;
                } else {
                    this.d = i;
                    z = false;
                }
                if (!z) {
                    int i6 = this.d;
                    yr6 yr6Var5 = this.a;
                    yr6Var5.g = i6;
                    if (i6 < yr6Var5.f.length() && yr6Var5.f.charAt(yr6Var5.g) == '[') {
                        int i7 = yr6Var5.g + 1;
                        int b = t3f.b(i7, yr6Var5.f);
                        int i8 = b - i7;
                        if (b != -1 && i8 <= 999 && b < yr6Var5.f.length() && yr6Var5.f.charAt(b) == ']') {
                            yr6Var5.g = b + 1;
                        }
                    }
                    int i9 = this.a.g;
                    this.d = i9;
                    int i10 = i9 - i6;
                    String substring3 = i10 > 2 ? this.c.substring(i6, i10 + i6) : !j01Var.d ? this.c.substring(j01Var.b, i) : null;
                    if (substring3 != null) {
                        Pattern pattern = t74.a;
                        String replaceAll = t74.c.matcher(substring3.substring(1, substring3.length() - 1).trim().toLowerCase(Locale.ROOT)).replaceAll(" ");
                        yr6 yr6Var6 = this.a;
                        yr6Var6.getClass();
                        yc6 yc6Var = (yc6) ((Map) yr6Var6.a.c).get(replaceAll);
                        if (yc6Var != null) {
                            str = yc6Var.h;
                            str2 = yc6Var.i;
                            z = true;
                        }
                    }
                }
                if (z) {
                    this.d = i;
                    yr6 yr6Var7 = this.a;
                    yr6Var7.i = (j01) yr6Var7.i.f;
                    return e("]");
                }
                ns5 ns5Var = z2 ? new ns5(str, str2, (byte) 0) : new ns5(str, str2, (byte) 1);
                rp6 rp6Var = (rp6) uubVar.f;
                while (rp6Var != null) {
                    rp6 rp6Var2 = (rp6) rp6Var.f;
                    ns5Var.b(rp6Var);
                    rp6Var = rp6Var2;
                }
                jh3 jh3Var = (jh3) j01Var.g;
                yr6 yr6Var8 = this.a;
                yr6Var8.g = this.d;
                yr6Var8.e(jh3Var);
                this.d = this.a.g;
                rp6 rp6Var3 = (rp6) ns5Var.c;
                rp6 rp6Var4 = (rp6) ns5Var.d;
                if (rp6Var3 != rp6Var4) {
                    y0f.b(rp6Var3, rp6Var4);
                }
                uubVar.g();
                yr6 yr6Var9 = this.a;
                j01 j01Var2 = (j01) yr6Var9.i.f;
                yr6Var9.i = j01Var2;
                if (!z2) {
                    while (j01Var2 != null) {
                        if (!j01Var2.a) {
                            j01Var2.c = false;
                        }
                        j01Var2 = (j01) j01Var2.f;
                    }
                }
                return ns5Var;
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

    @Override // fw5
    public final char c() {
        return ']';
    }
}
