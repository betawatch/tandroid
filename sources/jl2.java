// default package

import java.util.Locale;
import java.util.Map;
import java.util.regex.Pattern;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class jl2 extends mw5 {
    public static final Pattern e = as6.n;

    /* JADX WARN: Removed duplicated region for block: B:27:0x00da  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0177  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x01cf  */
    @Override // mw5
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final wp6 b() {
        boolean z;
        String str;
        String str2;
        int i = this.d + 1;
        this.d = i;
        as6 as6Var = this.a;
        r01 r01Var = as6Var.i;
        if (r01Var == null) {
            return e("]");
        }
        rfe rfeVar = (rfe) r01Var.e;
        boolean z2 = r01Var.a;
        if (!r01Var.c) {
            as6Var.i = (r01) r01Var.f;
            return e("]");
        }
        as6Var.g = i;
        if (as6Var.d() == '(') {
            this.d++;
            d();
            as6 as6Var2 = this.a;
            int i2 = this.d;
            as6Var2.g = i2;
            int a = yqh.a(i2, as6Var2.f);
            if (a == -1) {
                str = null;
            } else {
                char d = as6Var2.d();
                String str3 = as6Var2.f;
                int i3 = as6Var2.g;
                String substring = d == '<' ? str3.substring(i3 + 1, a - 1) : str3.substring(i3, a);
                as6Var2.g = a;
                str = a84.a(substring);
            }
            this.d = this.a.g;
            if (str != null) {
                d();
                String str4 = this.c;
                int i4 = this.d;
                if (e.matcher(str4.substring(i4 - 1, i4)).matches()) {
                    as6 as6Var3 = this.a;
                    int i5 = this.d;
                    as6Var3.g = i5;
                    int c = yqh.c(i5, as6Var3.f);
                    if (c == -1) {
                        str2 = null;
                    } else {
                        String substring2 = as6Var3.f.substring(as6Var3.g + 1, c - 1);
                        as6Var3.g = c;
                        str2 = a84.a(substring2);
                    }
                    this.d = this.a.g;
                    d();
                } else {
                    str2 = null;
                }
                as6 as6Var4 = this.a;
                as6Var4.g = this.d;
                if (as6Var4.d() == ')') {
                    this.d++;
                    z = true;
                } else {
                    this.d = i;
                    z = false;
                }
                if (!z) {
                    int i6 = this.d;
                    as6 as6Var5 = this.a;
                    as6Var5.g = i6;
                    if (i6 < as6Var5.f.length() && as6Var5.f.charAt(as6Var5.g) == '[') {
                        int i7 = as6Var5.g + 1;
                        int b = yqh.b(i7, as6Var5.f);
                        int i8 = b - i7;
                        if (b != -1 && i8 <= 999 && b < as6Var5.f.length() && as6Var5.f.charAt(b) == ']') {
                            as6Var5.g = b + 1;
                        }
                    }
                    int i9 = this.a.g;
                    this.d = i9;
                    int i10 = i9 - i6;
                    String substring3 = i10 > 2 ? this.c.substring(i6, i10 + i6) : !r01Var.d ? this.c.substring(r01Var.b, i) : null;
                    if (substring3 != null) {
                        Pattern pattern = a84.a;
                        String replaceAll = a84.c.matcher(substring3.substring(1, substring3.length() - 1).trim().toLowerCase(Locale.ROOT)).replaceAll(" ");
                        as6 as6Var6 = this.a;
                        as6Var6.getClass();
                        dd6 dd6Var = (dd6) ((Map) as6Var6.a.c).get(replaceAll);
                        if (dd6Var != null) {
                            str = dd6Var.h;
                            str2 = dd6Var.i;
                            z = true;
                        }
                    }
                }
                if (z) {
                    this.d = i;
                    as6 as6Var7 = this.a;
                    as6Var7.i = (r01) as6Var7.i.f;
                    return e("]");
                }
                rs5 rs5Var = z2 ? new rs5(str, str2, (byte) 0) : new rs5(str, str2, (byte) 1);
                wp6 wp6Var = (wp6) rfeVar.f;
                while (wp6Var != null) {
                    wp6 wp6Var2 = (wp6) wp6Var.f;
                    rs5Var.b(wp6Var);
                    wp6Var = wp6Var2;
                }
                zh3 zh3Var = (zh3) r01Var.g;
                as6 as6Var8 = this.a;
                as6Var8.g = this.d;
                as6Var8.e(zh3Var);
                this.d = this.a.g;
                wp6 wp6Var3 = (wp6) rs5Var.c;
                wp6 wp6Var4 = (wp6) rs5Var.d;
                if (wp6Var3 != wp6Var4) {
                    hoh.b(wp6Var3, wp6Var4);
                }
                rfeVar.g();
                as6 as6Var9 = this.a;
                r01 r01Var2 = (r01) as6Var9.i.f;
                as6Var9.i = r01Var2;
                if (!z2) {
                    while (r01Var2 != null) {
                        if (!r01Var2.a) {
                            r01Var2.c = false;
                        }
                        r01Var2 = (r01) r01Var2.f;
                    }
                }
                return rs5Var;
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

    @Override // mw5
    public final char c() {
        return ']';
    }
}
