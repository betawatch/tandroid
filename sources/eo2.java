// default package

import java.util.Locale;
import java.util.Map;
import java.util.regex.Pattern;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class eo2 extends g26 {
    public static final Pattern e = qy6.n;

    /* JADX WARN: Removed duplicated region for block: B:27:0x00da  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0177  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x01cf  */
    @Override // g26
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final iw6 b() {
        boolean z;
        String str;
        String str2;
        int i = this.d + 1;
        this.d = i;
        qy6 qy6Var = this.a;
        x11 x11Var = qy6Var.i;
        if (x11Var == null) {
            return e("]");
        }
        u3c u3cVar = (u3c) x11Var.e;
        boolean z2 = x11Var.a;
        if (!x11Var.c) {
            qy6Var.i = (x11) x11Var.f;
            return e("]");
        }
        qy6Var.g = i;
        if (qy6Var.d() == '(') {
            this.d++;
            d();
            qy6 qy6Var2 = this.a;
            int i2 = this.d;
            qy6Var2.g = i2;
            int a = tff.a(i2, qy6Var2.f);
            if (a == -1) {
                str = null;
            } else {
                char d = qy6Var2.d();
                String str3 = qy6Var2.f;
                int i3 = qy6Var2.g;
                String substring = d == '<' ? str3.substring(i3 + 1, a - 1) : str3.substring(i3, a);
                qy6Var2.g = a;
                str = ub4.a(substring);
            }
            this.d = this.a.g;
            if (str != null) {
                d();
                String str4 = this.c;
                int i4 = this.d;
                if (e.matcher(str4.substring(i4 - 1, i4)).matches()) {
                    qy6 qy6Var3 = this.a;
                    int i5 = this.d;
                    qy6Var3.g = i5;
                    int c = tff.c(i5, qy6Var3.f);
                    if (c == -1) {
                        str2 = null;
                    } else {
                        String substring2 = qy6Var3.f.substring(qy6Var3.g + 1, c - 1);
                        qy6Var3.g = c;
                        str2 = ub4.a(substring2);
                    }
                    this.d = this.a.g;
                    d();
                } else {
                    str2 = null;
                }
                qy6 qy6Var4 = this.a;
                qy6Var4.g = this.d;
                if (qy6Var4.d() == ')') {
                    this.d++;
                    z = true;
                } else {
                    this.d = i;
                    z = false;
                }
                if (!z) {
                    int i6 = this.d;
                    qy6 qy6Var5 = this.a;
                    qy6Var5.g = i6;
                    if (i6 < qy6Var5.f.length() && qy6Var5.f.charAt(qy6Var5.g) == '[') {
                        int i7 = qy6Var5.g + 1;
                        int b = tff.b(i7, qy6Var5.f);
                        int i8 = b - i7;
                        if (b != -1 && i8 <= 999 && b < qy6Var5.f.length() && qy6Var5.f.charAt(b) == ']') {
                            qy6Var5.g = b + 1;
                        }
                    }
                    int i9 = this.a.g;
                    this.d = i9;
                    int i10 = i9 - i6;
                    String substring3 = i10 > 2 ? this.c.substring(i6, i10 + i6) : !x11Var.d ? this.c.substring(x11Var.b, i) : null;
                    if (substring3 != null) {
                        Pattern pattern = ub4.a;
                        String replaceAll = ub4.c.matcher(substring3.substring(1, substring3.length() - 1).trim().toLowerCase(Locale.ROOT)).replaceAll(" ");
                        qy6 qy6Var6 = this.a;
                        qy6Var6.getClass();
                        mj6 mj6Var = (mj6) ((Map) qy6Var6.a.c).get(replaceAll);
                        if (mj6Var != null) {
                            str = mj6Var.h;
                            str2 = mj6Var.i;
                            z = true;
                        }
                    }
                }
                if (z) {
                    this.d = i;
                    qy6 qy6Var7 = this.a;
                    qy6Var7.i = (x11) qy6Var7.i.f;
                    return e("]");
                }
                ly5 ly5Var = z2 ? new ly5(str, str2, (byte) 0) : new ly5(str, str2, (byte) 1);
                iw6 iw6Var = (iw6) u3cVar.f;
                while (iw6Var != null) {
                    iw6 iw6Var2 = (iw6) iw6Var.f;
                    ly5Var.b(iw6Var);
                    iw6Var = iw6Var2;
                }
                bl3 bl3Var = (bl3) x11Var.g;
                qy6 qy6Var8 = this.a;
                qy6Var8.g = this.d;
                qy6Var8.e(bl3Var);
                this.d = this.a.g;
                iw6 iw6Var3 = (iw6) ly5Var.c;
                iw6 iw6Var4 = (iw6) ly5Var.d;
                if (iw6Var3 != iw6Var4) {
                    vcf.b(iw6Var3, iw6Var4);
                }
                u3cVar.g();
                qy6 qy6Var9 = this.a;
                x11 x11Var2 = (x11) qy6Var9.i.f;
                qy6Var9.i = x11Var2;
                if (!z2) {
                    while (x11Var2 != null) {
                        if (!x11Var2.a) {
                            x11Var2.c = false;
                        }
                        x11Var2 = (x11) x11Var2.f;
                    }
                }
                return ly5Var;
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

    @Override // g26
    public final char c() {
        return ']';
    }
}
