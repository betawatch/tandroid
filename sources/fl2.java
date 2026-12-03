// default package

import java.util.Locale;
import java.util.Map;
import java.util.regex.Pattern;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class fl2 extends pt5 {
    public static final Pattern e = ep6.n;

    /* JADX WARN: Removed duplicated region for block: B:27:0x00da  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0177  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x01cf  */
    @Override // pt5
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final xm6 b() {
        boolean z;
        String str;
        String str2;
        int i = this.d + 1;
        this.d = i;
        ep6 ep6Var = this.a;
        yz0 yz0Var = ep6Var.i;
        if (yz0Var == null) {
            return e("]");
        }
        nqb nqbVar = (nqb) yz0Var.e;
        boolean z2 = yz0Var.a;
        if (!yz0Var.c) {
            ep6Var.i = (yz0) yz0Var.f;
            return e("]");
        }
        ep6Var.g = i;
        if (ep6Var.d() == '(') {
            this.d++;
            d();
            ep6 ep6Var2 = this.a;
            int i2 = this.d;
            ep6Var2.g = i2;
            int a = gze.a(i2, ep6Var2.f);
            if (a == -1) {
                str = null;
            } else {
                char d = ep6Var2.d();
                String str3 = ep6Var2.f;
                int i3 = ep6Var2.g;
                String substring = d == '<' ? str3.substring(i3 + 1, a - 1) : str3.substring(i3, a);
                ep6Var2.g = a;
                str = w64.a(substring);
            }
            this.d = this.a.g;
            if (str != null) {
                d();
                String str4 = this.c;
                int i4 = this.d;
                if (e.matcher(str4.substring(i4 - 1, i4)).matches()) {
                    ep6 ep6Var3 = this.a;
                    int i5 = this.d;
                    ep6Var3.g = i5;
                    int c = gze.c(i5, ep6Var3.f);
                    if (c == -1) {
                        str2 = null;
                    } else {
                        String substring2 = ep6Var3.f.substring(ep6Var3.g + 1, c - 1);
                        ep6Var3.g = c;
                        str2 = w64.a(substring2);
                    }
                    this.d = this.a.g;
                    d();
                } else {
                    str2 = null;
                }
                ep6 ep6Var4 = this.a;
                ep6Var4.g = this.d;
                if (ep6Var4.d() == ')') {
                    this.d++;
                    z = true;
                } else {
                    this.d = i;
                    z = false;
                }
                if (!z) {
                    int i6 = this.d;
                    ep6 ep6Var5 = this.a;
                    ep6Var5.g = i6;
                    if (i6 < ep6Var5.f.length() && ep6Var5.f.charAt(ep6Var5.g) == '[') {
                        int i7 = ep6Var5.g + 1;
                        int b = gze.b(i7, ep6Var5.f);
                        int i8 = b - i7;
                        if (b != -1 && i8 <= 999 && b < ep6Var5.f.length() && ep6Var5.f.charAt(b) == ']') {
                            ep6Var5.g = b + 1;
                        }
                    }
                    int i9 = this.a.g;
                    this.d = i9;
                    int i10 = i9 - i6;
                    String substring3 = i10 > 2 ? this.c.substring(i6, i10 + i6) : !yz0Var.d ? this.c.substring(yz0Var.b, i) : null;
                    if (substring3 != null) {
                        Pattern pattern = w64.a;
                        String replaceAll = w64.c.matcher(substring3.substring(1, substring3.length() - 1).trim().toLowerCase(Locale.ROOT)).replaceAll(" ");
                        ep6 ep6Var6 = this.a;
                        ep6Var6.getClass();
                        fa6 fa6Var = (fa6) ((Map) ep6Var6.a.c).get(replaceAll);
                        if (fa6Var != null) {
                            str = fa6Var.h;
                            str2 = fa6Var.i;
                            z = true;
                        }
                    }
                }
                if (z) {
                    this.d = i;
                    ep6 ep6Var7 = this.a;
                    ep6Var7.i = (yz0) ep6Var7.i.f;
                    return e("]");
                }
                xp5 xp5Var = z2 ? new xp5(str, str2, (byte) 0) : new xp5(str, str2, (byte) 1);
                xm6 xm6Var = (xm6) nqbVar.f;
                while (xm6Var != null) {
                    xm6 xm6Var2 = (xm6) xm6Var.f;
                    xp5Var.b(xm6Var);
                    xm6Var = xm6Var2;
                }
                ng3 ng3Var = (ng3) yz0Var.g;
                ep6 ep6Var8 = this.a;
                ep6Var8.g = this.d;
                ep6Var8.e(ng3Var);
                this.d = this.a.g;
                xm6 xm6Var3 = (xm6) xp5Var.c;
                xm6 xm6Var4 = (xm6) xp5Var.d;
                if (xm6Var3 != xm6Var4) {
                    nwe.b(xm6Var3, xm6Var4);
                }
                nqbVar.g();
                ep6 ep6Var9 = this.a;
                yz0 yz0Var2 = (yz0) ep6Var9.i.f;
                ep6Var9.i = yz0Var2;
                if (!z2) {
                    while (yz0Var2 != null) {
                        if (!yz0Var2.a) {
                            yz0Var2.c = false;
                        }
                        yz0Var2 = (yz0) yz0Var2.f;
                    }
                }
                return xp5Var;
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

    @Override // pt5
    public final char c() {
        return ']';
    }
}
