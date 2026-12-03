// default package

import java.util.Locale;
import java.util.Map;
import java.util.regex.Pattern;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes.dex */
public final class gl2 extends rt5 {
    public static final Pattern e = gp6.n;

    /* JADX WARN: Removed duplicated region for block: B:27:0x00da  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0177  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x01cf  */
    @Override // rt5
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final zm6 b() {
        boolean z;
        String str;
        String str2;
        int i = this.d + 1;
        this.d = i;
        gp6 gp6Var = this.a;
        zz0 zz0Var = gp6Var.i;
        if (zz0Var == null) {
            return e("]");
        }
        oqb oqbVar = (oqb) zz0Var.e;
        boolean z2 = zz0Var.a;
        if (!zz0Var.c) {
            gp6Var.i = (zz0) zz0Var.f;
            return e("]");
        }
        gp6Var.g = i;
        if (gp6Var.d() == '(') {
            this.d++;
            d();
            gp6 gp6Var2 = this.a;
            int i2 = this.d;
            gp6Var2.g = i2;
            int a = gze.a(i2, gp6Var2.f);
            if (a == -1) {
                str = null;
            } else {
                char d = gp6Var2.d();
                String str3 = gp6Var2.f;
                int i3 = gp6Var2.g;
                String substring = d == '<' ? str3.substring(i3 + 1, a - 1) : str3.substring(i3, a);
                gp6Var2.g = a;
                str = x64.a(substring);
            }
            this.d = this.a.g;
            if (str != null) {
                d();
                String str4 = this.c;
                int i4 = this.d;
                if (e.matcher(str4.substring(i4 - 1, i4)).matches()) {
                    gp6 gp6Var3 = this.a;
                    int i5 = this.d;
                    gp6Var3.g = i5;
                    int c = gze.c(i5, gp6Var3.f);
                    if (c == -1) {
                        str2 = null;
                    } else {
                        String substring2 = gp6Var3.f.substring(gp6Var3.g + 1, c - 1);
                        gp6Var3.g = c;
                        str2 = x64.a(substring2);
                    }
                    this.d = this.a.g;
                    d();
                } else {
                    str2 = null;
                }
                gp6 gp6Var4 = this.a;
                gp6Var4.g = this.d;
                if (gp6Var4.d() == ')') {
                    this.d++;
                    z = true;
                } else {
                    this.d = i;
                    z = false;
                }
                if (!z) {
                    int i6 = this.d;
                    gp6 gp6Var5 = this.a;
                    gp6Var5.g = i6;
                    if (i6 < gp6Var5.f.length() && gp6Var5.f.charAt(gp6Var5.g) == '[') {
                        int i7 = gp6Var5.g + 1;
                        int b = gze.b(i7, gp6Var5.f);
                        int i8 = b - i7;
                        if (b != -1 && i8 <= 999 && b < gp6Var5.f.length() && gp6Var5.f.charAt(b) == ']') {
                            gp6Var5.g = b + 1;
                        }
                    }
                    int i9 = this.a.g;
                    this.d = i9;
                    int i10 = i9 - i6;
                    String substring3 = i10 > 2 ? this.c.substring(i6, i10 + i6) : !zz0Var.d ? this.c.substring(zz0Var.b, i) : null;
                    if (substring3 != null) {
                        Pattern pattern = x64.a;
                        String replaceAll = x64.c.matcher(substring3.substring(1, substring3.length() - 1).trim().toLowerCase(Locale.ROOT)).replaceAll(" ");
                        gp6 gp6Var6 = this.a;
                        gp6Var6.getClass();
                        ha6 ha6Var = (ha6) ((Map) gp6Var6.a.c).get(replaceAll);
                        if (ha6Var != null) {
                            str = ha6Var.h;
                            str2 = ha6Var.i;
                            z = true;
                        }
                    }
                }
                if (z) {
                    this.d = i;
                    gp6 gp6Var7 = this.a;
                    gp6Var7.i = (zz0) gp6Var7.i.f;
                    return e("]");
                }
                zp5 zp5Var = z2 ? new zp5(str, str2, (byte) 0) : new zp5(str, str2, (byte) 1);
                zm6 zm6Var = (zm6) oqbVar.f;
                while (zm6Var != null) {
                    zm6 zm6Var2 = (zm6) zm6Var.f;
                    zp5Var.b(zm6Var);
                    zm6Var = zm6Var2;
                }
                og3 og3Var = (og3) zz0Var.g;
                gp6 gp6Var8 = this.a;
                gp6Var8.g = this.d;
                gp6Var8.e(og3Var);
                this.d = this.a.g;
                zm6 zm6Var3 = (zm6) zp5Var.c;
                zm6 zm6Var4 = (zm6) zp5Var.d;
                if (zm6Var3 != zm6Var4) {
                    nwe.b(zm6Var3, zm6Var4);
                }
                oqbVar.g();
                gp6 gp6Var9 = this.a;
                zz0 zz0Var2 = (zz0) gp6Var9.i.f;
                gp6Var9.i = zz0Var2;
                if (!z2) {
                    while (zz0Var2 != null) {
                        if (!zz0Var2.a) {
                            zz0Var2.c = false;
                        }
                        zz0Var2 = (zz0) zz0Var2.f;
                    }
                }
                return zp5Var;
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

    @Override // rt5
    public final char c() {
        return ']';
    }
}
