// default package

import java.util.Locale;
import java.util.Map;
import java.util.regex.Pattern;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class kl2 extends ow5 {
    public static final Pattern e = ht6.n;

    /* JADX WARN: Removed duplicated region for block: B:27:0x00da  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0177  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x01cf  */
    @Override // ow5
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final rq6 b() {
        boolean z;
        String str;
        String str2;
        int i = this.d + 1;
        this.d = i;
        ht6 ht6Var = this.a;
        s01 s01Var = ht6Var.i;
        if (s01Var == null) {
            return e("]");
        }
        nie nieVar = (nie) s01Var.e;
        boolean z2 = s01Var.a;
        if (!s01Var.c) {
            ht6Var.i = (s01) s01Var.f;
            return e("]");
        }
        ht6Var.g = i;
        if (ht6Var.d() == '(') {
            this.d++;
            d();
            ht6 ht6Var2 = this.a;
            int i2 = this.d;
            ht6Var2.g = i2;
            int a = ruh.a(i2, ht6Var2.f);
            if (a == -1) {
                str = null;
            } else {
                char d = ht6Var2.d();
                String str3 = ht6Var2.f;
                int i3 = ht6Var2.g;
                String substring = d == '<' ? str3.substring(i3 + 1, a - 1) : str3.substring(i3, a);
                ht6Var2.g = a;
                str = b84.a(substring);
            }
            this.d = this.a.g;
            if (str != null) {
                d();
                String str4 = this.c;
                int i4 = this.d;
                if (e.matcher(str4.substring(i4 - 1, i4)).matches()) {
                    ht6 ht6Var3 = this.a;
                    int i5 = this.d;
                    ht6Var3.g = i5;
                    int c = ruh.c(i5, ht6Var3.f);
                    if (c == -1) {
                        str2 = null;
                    } else {
                        String substring2 = ht6Var3.f.substring(ht6Var3.g + 1, c - 1);
                        ht6Var3.g = c;
                        str2 = b84.a(substring2);
                    }
                    this.d = this.a.g;
                    d();
                } else {
                    str2 = null;
                }
                ht6 ht6Var4 = this.a;
                ht6Var4.g = this.d;
                if (ht6Var4.d() == ')') {
                    this.d++;
                    z = true;
                } else {
                    this.d = i;
                    z = false;
                }
                if (!z) {
                    int i6 = this.d;
                    ht6 ht6Var5 = this.a;
                    ht6Var5.g = i6;
                    if (i6 < ht6Var5.f.length() && ht6Var5.f.charAt(ht6Var5.g) == '[') {
                        int i7 = ht6Var5.g + 1;
                        int b = ruh.b(i7, ht6Var5.f);
                        int i8 = b - i7;
                        if (b != -1 && i8 <= 999 && b < ht6Var5.f.length() && ht6Var5.f.charAt(b) == ']') {
                            ht6Var5.g = b + 1;
                        }
                    }
                    int i9 = this.a.g;
                    this.d = i9;
                    int i10 = i9 - i6;
                    String substring3 = i10 > 2 ? this.c.substring(i6, i10 + i6) : !s01Var.d ? this.c.substring(s01Var.b, i) : null;
                    if (substring3 != null) {
                        Pattern pattern = b84.a;
                        String replaceAll = b84.c.matcher(substring3.substring(1, substring3.length() - 1).trim().toLowerCase(Locale.ROOT)).replaceAll(" ");
                        ht6 ht6Var6 = this.a;
                        ht6Var6.getClass();
                        hd6 hd6Var = (hd6) ((Map) ht6Var6.a.c).get(replaceAll);
                        if (hd6Var != null) {
                            str = hd6Var.h;
                            str2 = hd6Var.i;
                            z = true;
                        }
                    }
                }
                if (z) {
                    this.d = i;
                    ht6 ht6Var7 = this.a;
                    ht6Var7.i = (s01) ht6Var7.i.f;
                    return e("]");
                }
                ts5 ts5Var = z2 ? new ts5(str, str2, (byte) 0) : new ts5(str, str2, (byte) 1);
                rq6 rq6Var = (rq6) nieVar.f;
                while (rq6Var != null) {
                    rq6 rq6Var2 = (rq6) rq6Var.f;
                    ts5Var.b(rq6Var);
                    rq6Var = rq6Var2;
                }
                ai3 ai3Var = (ai3) s01Var.g;
                ht6 ht6Var8 = this.a;
                ht6Var8.g = this.d;
                ht6Var8.e(ai3Var);
                this.d = this.a.g;
                rq6 rq6Var3 = (rq6) ts5Var.c;
                rq6 rq6Var4 = (rq6) ts5Var.d;
                if (rq6Var3 != rq6Var4) {
                    xrh.b(rq6Var3, rq6Var4);
                }
                nieVar.g();
                ht6 ht6Var9 = this.a;
                s01 s01Var2 = (s01) ht6Var9.i.f;
                ht6Var9.i = s01Var2;
                if (!z2) {
                    while (s01Var2 != null) {
                        if (!s01Var2.a) {
                            s01Var2.c = false;
                        }
                        s01Var2 = (s01) s01Var2.f;
                    }
                }
                return ts5Var;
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

    @Override // ow5
    public final char c() {
        return ']';
    }
}
