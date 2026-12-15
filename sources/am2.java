// default package

import java.util.Locale;
import java.util.Map;
import java.util.regex.Pattern;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class am2 extends dw5 {
    public static final Pattern e = wr6.n;

    /* JADX WARN: Removed duplicated region for block: B:27:0x00da  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0177  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x01cf  */
    @Override // dw5
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final pp6 b() {
        boolean z;
        String str;
        String str2;
        int i = this.d + 1;
        this.d = i;
        wr6 wr6Var = this.a;
        j01 j01Var = wr6Var.i;
        if (j01Var == null) {
            return e("]");
        }
        nub nubVar = (nub) j01Var.e;
        boolean z2 = j01Var.a;
        if (!j01Var.c) {
            wr6Var.i = (j01) j01Var.f;
            return e("]");
        }
        wr6Var.g = i;
        if (wr6Var.d() == '(') {
            this.d++;
            d();
            wr6 wr6Var2 = this.a;
            int i2 = this.d;
            wr6Var2.g = i2;
            int a = j3f.a(i2, wr6Var2.f);
            if (a == -1) {
                str = null;
            } else {
                char d = wr6Var2.d();
                String str3 = wr6Var2.f;
                int i3 = wr6Var2.g;
                String substring = d == '<' ? str3.substring(i3 + 1, a - 1) : str3.substring(i3, a);
                wr6Var2.g = a;
                str = r74.a(substring);
            }
            this.d = this.a.g;
            if (str != null) {
                d();
                String str4 = this.c;
                int i4 = this.d;
                if (e.matcher(str4.substring(i4 - 1, i4)).matches()) {
                    wr6 wr6Var3 = this.a;
                    int i5 = this.d;
                    wr6Var3.g = i5;
                    int c = j3f.c(i5, wr6Var3.f);
                    if (c == -1) {
                        str2 = null;
                    } else {
                        String substring2 = wr6Var3.f.substring(wr6Var3.g + 1, c - 1);
                        wr6Var3.g = c;
                        str2 = r74.a(substring2);
                    }
                    this.d = this.a.g;
                    d();
                } else {
                    str2 = null;
                }
                wr6 wr6Var4 = this.a;
                wr6Var4.g = this.d;
                if (wr6Var4.d() == ')') {
                    this.d++;
                    z = true;
                } else {
                    this.d = i;
                    z = false;
                }
                if (!z) {
                    int i6 = this.d;
                    wr6 wr6Var5 = this.a;
                    wr6Var5.g = i6;
                    if (i6 < wr6Var5.f.length() && wr6Var5.f.charAt(wr6Var5.g) == '[') {
                        int i7 = wr6Var5.g + 1;
                        int b = j3f.b(i7, wr6Var5.f);
                        int i8 = b - i7;
                        if (b != -1 && i8 <= 999 && b < wr6Var5.f.length() && wr6Var5.f.charAt(b) == ']') {
                            wr6Var5.g = b + 1;
                        }
                    }
                    int i9 = this.a.g;
                    this.d = i9;
                    int i10 = i9 - i6;
                    String substring3 = i10 > 2 ? this.c.substring(i6, i10 + i6) : !j01Var.d ? this.c.substring(j01Var.b, i) : null;
                    if (substring3 != null) {
                        Pattern pattern = r74.a;
                        String replaceAll = r74.c.matcher(substring3.substring(1, substring3.length() - 1).trim().toLowerCase(Locale.ROOT)).replaceAll(" ");
                        wr6 wr6Var6 = this.a;
                        wr6Var6.getClass();
                        wc6 wc6Var = (wc6) ((Map) wr6Var6.a.c).get(replaceAll);
                        if (wc6Var != null) {
                            str = wc6Var.h;
                            str2 = wc6Var.i;
                            z = true;
                        }
                    }
                }
                if (z) {
                    this.d = i;
                    wr6 wr6Var7 = this.a;
                    wr6Var7.i = (j01) wr6Var7.i.f;
                    return e("]");
                }
                ls5 ls5Var = z2 ? new ls5(str, str2, (byte) 0) : new ls5(str, str2, (byte) 1);
                pp6 pp6Var = (pp6) nubVar.f;
                while (pp6Var != null) {
                    pp6 pp6Var2 = (pp6) pp6Var.f;
                    ls5Var.b(pp6Var);
                    pp6Var = pp6Var2;
                }
                jh3 jh3Var = (jh3) j01Var.g;
                wr6 wr6Var8 = this.a;
                wr6Var8.g = this.d;
                wr6Var8.e(jh3Var);
                this.d = this.a.g;
                pp6 pp6Var3 = (pp6) ls5Var.c;
                pp6 pp6Var4 = (pp6) ls5Var.d;
                if (pp6Var3 != pp6Var4) {
                    o0f.b(pp6Var3, pp6Var4);
                }
                nubVar.g();
                wr6 wr6Var9 = this.a;
                j01 j01Var2 = (j01) wr6Var9.i.f;
                wr6Var9.i = j01Var2;
                if (!z2) {
                    while (j01Var2 != null) {
                        if (!j01Var2.a) {
                            j01Var2.c = false;
                        }
                        j01Var2 = (j01) j01Var2.f;
                    }
                }
                return ls5Var;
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

    @Override // dw5
    public final char c() {
        return ']';
    }
}
