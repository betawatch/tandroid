// default package

import java.util.Locale;
import java.util.Map;
import java.util.regex.Pattern;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public final class fl2 extends qt5 {
    public static final Pattern e = fp6.n;

    /* JADX WARN: Removed duplicated region for block: B:27:0x00da  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0177  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x01cf  */
    @Override // qt5
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final ym6 b() {
        boolean z;
        String str;
        String str2;
        int i = this.d + 1;
        this.d = i;
        fp6 fp6Var = this.a;
        yz0 yz0Var = fp6Var.i;
        if (yz0Var == null) {
            return e("]");
        }
        oqb oqbVar = (oqb) yz0Var.e;
        boolean z2 = yz0Var.a;
        if (!yz0Var.c) {
            fp6Var.i = (yz0) yz0Var.f;
            return e("]");
        }
        fp6Var.g = i;
        if (fp6Var.d() == '(') {
            this.d++;
            d();
            fp6 fp6Var2 = this.a;
            int i2 = this.d;
            fp6Var2.g = i2;
            int a = hze.a(i2, fp6Var2.f);
            if (a == -1) {
                str = null;
            } else {
                char d = fp6Var2.d();
                String str3 = fp6Var2.f;
                int i3 = fp6Var2.g;
                String substring = d == '<' ? str3.substring(i3 + 1, a - 1) : str3.substring(i3, a);
                fp6Var2.g = a;
                str = w64.a(substring);
            }
            this.d = this.a.g;
            if (str != null) {
                d();
                String str4 = this.c;
                int i4 = this.d;
                if (e.matcher(str4.substring(i4 - 1, i4)).matches()) {
                    fp6 fp6Var3 = this.a;
                    int i5 = this.d;
                    fp6Var3.g = i5;
                    int c = hze.c(i5, fp6Var3.f);
                    if (c == -1) {
                        str2 = null;
                    } else {
                        String substring2 = fp6Var3.f.substring(fp6Var3.g + 1, c - 1);
                        fp6Var3.g = c;
                        str2 = w64.a(substring2);
                    }
                    this.d = this.a.g;
                    d();
                } else {
                    str2 = null;
                }
                fp6 fp6Var4 = this.a;
                fp6Var4.g = this.d;
                if (fp6Var4.d() == ')') {
                    this.d++;
                    z = true;
                } else {
                    this.d = i;
                    z = false;
                }
                if (!z) {
                    int i6 = this.d;
                    fp6 fp6Var5 = this.a;
                    fp6Var5.g = i6;
                    if (i6 < fp6Var5.f.length() && fp6Var5.f.charAt(fp6Var5.g) == '[') {
                        int i7 = fp6Var5.g + 1;
                        int b = hze.b(i7, fp6Var5.f);
                        int i8 = b - i7;
                        if (b != -1 && i8 <= 999 && b < fp6Var5.f.length() && fp6Var5.f.charAt(b) == ']') {
                            fp6Var5.g = b + 1;
                        }
                    }
                    int i9 = this.a.g;
                    this.d = i9;
                    int i10 = i9 - i6;
                    String substring3 = i10 > 2 ? this.c.substring(i6, i10 + i6) : !yz0Var.d ? this.c.substring(yz0Var.b, i) : null;
                    if (substring3 != null) {
                        Pattern pattern = w64.a;
                        String replaceAll = w64.c.matcher(substring3.substring(1, substring3.length() - 1).trim().toLowerCase(Locale.ROOT)).replaceAll(" ");
                        fp6 fp6Var6 = this.a;
                        fp6Var6.getClass();
                        ga6 ga6Var = (ga6) ((Map) fp6Var6.a.c).get(replaceAll);
                        if (ga6Var != null) {
                            str = ga6Var.h;
                            str2 = ga6Var.i;
                            z = true;
                        }
                    }
                }
                if (z) {
                    this.d = i;
                    fp6 fp6Var7 = this.a;
                    fp6Var7.i = (yz0) fp6Var7.i.f;
                    return e("]");
                }
                yp5 yp5Var = z2 ? new yp5(str, str2, (byte) 0) : new yp5(str, str2, (byte) 1);
                ym6 ym6Var = (ym6) oqbVar.f;
                while (ym6Var != null) {
                    ym6 ym6Var2 = (ym6) ym6Var.f;
                    yp5Var.b(ym6Var);
                    ym6Var = ym6Var2;
                }
                ng3 ng3Var = (ng3) yz0Var.g;
                fp6 fp6Var8 = this.a;
                fp6Var8.g = this.d;
                fp6Var8.e(ng3Var);
                this.d = this.a.g;
                ym6 ym6Var3 = (ym6) yp5Var.c;
                ym6 ym6Var4 = (ym6) yp5Var.d;
                if (ym6Var3 != ym6Var4) {
                    owe.b(ym6Var3, ym6Var4);
                }
                oqbVar.g();
                fp6 fp6Var9 = this.a;
                yz0 yz0Var2 = (yz0) fp6Var9.i.f;
                fp6Var9.i = yz0Var2;
                if (!z2) {
                    while (yz0Var2 != null) {
                        if (!yz0Var2.a) {
                            yz0Var2.c = false;
                        }
                        yz0Var2 = (yz0) yz0Var2.f;
                    }
                }
                return yp5Var;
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

    @Override // qt5
    public final char c() {
        return ']';
    }
}
