// default package

import java.util.Locale;
import java.util.Map;
import java.util.regex.Pattern;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class kl2 extends fu5 {
    public static final Pattern e = wp6.n;

    /* JADX WARN: Removed duplicated region for block: B:27:0x00da  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0177  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x01cf  */
    @Override // fu5
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final pn6 b() {
        boolean z;
        String str;
        String str2;
        int i = this.d + 1;
        this.d = i;
        wp6 wp6Var = this.a;
        e01 e01Var = wp6Var.i;
        if (e01Var == null) {
            return e("]");
        }
        isb isbVar = (isb) e01Var.e;
        boolean z2 = e01Var.a;
        if (!e01Var.c) {
            wp6Var.i = (e01) e01Var.f;
            return e("]");
        }
        wp6Var.g = i;
        if (wp6Var.d() == '(') {
            this.d++;
            d();
            wp6 wp6Var2 = this.a;
            int i2 = this.d;
            wp6Var2.g = i2;
            int a = b1f.a(i2, wp6Var2.f);
            if (a == -1) {
                str = null;
            } else {
                char d = wp6Var2.d();
                String str3 = wp6Var2.f;
                int i3 = wp6Var2.g;
                String substring = d == '<' ? str3.substring(i3 + 1, a - 1) : str3.substring(i3, a);
                wp6Var2.g = a;
                str = a74.a(substring);
            }
            this.d = this.a.g;
            if (str != null) {
                d();
                String str4 = this.c;
                int i4 = this.d;
                if (e.matcher(str4.substring(i4 - 1, i4)).matches()) {
                    wp6 wp6Var3 = this.a;
                    int i5 = this.d;
                    wp6Var3.g = i5;
                    int c = b1f.c(i5, wp6Var3.f);
                    if (c == -1) {
                        str2 = null;
                    } else {
                        String substring2 = wp6Var3.f.substring(wp6Var3.g + 1, c - 1);
                        wp6Var3.g = c;
                        str2 = a74.a(substring2);
                    }
                    this.d = this.a.g;
                    d();
                } else {
                    str2 = null;
                }
                wp6 wp6Var4 = this.a;
                wp6Var4.g = this.d;
                if (wp6Var4.d() == ')') {
                    this.d++;
                    z = true;
                } else {
                    this.d = i;
                    z = false;
                }
                if (!z) {
                    int i6 = this.d;
                    wp6 wp6Var5 = this.a;
                    wp6Var5.g = i6;
                    if (i6 < wp6Var5.f.length() && wp6Var5.f.charAt(wp6Var5.g) == '[') {
                        int i7 = wp6Var5.g + 1;
                        int b = b1f.b(i7, wp6Var5.f);
                        int i8 = b - i7;
                        if (b != -1 && i8 <= 999 && b < wp6Var5.f.length() && wp6Var5.f.charAt(b) == ']') {
                            wp6Var5.g = b + 1;
                        }
                    }
                    int i9 = this.a.g;
                    this.d = i9;
                    int i10 = i9 - i6;
                    String substring3 = i10 > 2 ? this.c.substring(i6, i10 + i6) : !e01Var.d ? this.c.substring(e01Var.b, i) : null;
                    if (substring3 != null) {
                        Pattern pattern = a74.a;
                        String replaceAll = a74.c.matcher(substring3.substring(1, substring3.length() - 1).trim().toLowerCase(Locale.ROOT)).replaceAll(" ");
                        wp6 wp6Var6 = this.a;
                        wp6Var6.getClass();
                        wa6 wa6Var = (wa6) ((Map) wp6Var6.a.c).get(replaceAll);
                        if (wa6Var != null) {
                            str = wa6Var.h;
                            str2 = wa6Var.i;
                            z = true;
                        }
                    }
                }
                if (z) {
                    this.d = i;
                    wp6 wp6Var7 = this.a;
                    wp6Var7.i = (e01) wp6Var7.i.f;
                    return e("]");
                }
                nq5 nq5Var = z2 ? new nq5(str, str2, (byte) 0) : new nq5(str, str2, (byte) 1);
                pn6 pn6Var = (pn6) isbVar.f;
                while (pn6Var != null) {
                    pn6 pn6Var2 = (pn6) pn6Var.f;
                    nq5Var.b(pn6Var);
                    pn6Var = pn6Var2;
                }
                tg3 tg3Var = (tg3) e01Var.g;
                wp6 wp6Var8 = this.a;
                wp6Var8.g = this.d;
                wp6Var8.e(tg3Var);
                this.d = this.a.g;
                pn6 pn6Var3 = (pn6) nq5Var.c;
                pn6 pn6Var4 = (pn6) nq5Var.d;
                if (pn6Var3 != pn6Var4) {
                    iye.b(pn6Var3, pn6Var4);
                }
                isbVar.g();
                wp6 wp6Var9 = this.a;
                e01 e01Var2 = (e01) wp6Var9.i.f;
                wp6Var9.i = e01Var2;
                if (!z2) {
                    while (e01Var2 != null) {
                        if (!e01Var2.a) {
                            e01Var2.c = false;
                        }
                        e01Var2 = (e01) e01Var2.f;
                    }
                }
                return nq5Var;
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

    @Override // fu5
    public final char c() {
        return ']';
    }
}
