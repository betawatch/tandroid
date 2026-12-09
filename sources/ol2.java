// default package

import java.util.Locale;
import java.util.Map;
import java.util.regex.Pattern;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class ol2 extends jv5 {
    public static final Pattern e = dr6.n;

    /* JADX WARN: Removed duplicated region for block: B:27:0x00da  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0177  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x01cf  */
    @Override // jv5
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final vo6 b() {
        boolean z;
        String str;
        String str2;
        int i = this.d + 1;
        this.d = i;
        dr6 dr6Var = this.a;
        j01 j01Var = dr6Var.i;
        if (j01Var == null) {
            return e("]");
        }
        etb etbVar = (etb) j01Var.e;
        boolean z2 = j01Var.a;
        if (!j01Var.c) {
            dr6Var.i = (j01) j01Var.f;
            return e("]");
        }
        dr6Var.g = i;
        if (dr6Var.d() == '(') {
            this.d++;
            d();
            dr6 dr6Var2 = this.a;
            int i2 = this.d;
            dr6Var2.g = i2;
            int a = y1f.a(i2, dr6Var2.f);
            if (a == -1) {
                str = null;
            } else {
                char d = dr6Var2.d();
                String str3 = dr6Var2.f;
                int i3 = dr6Var2.g;
                String substring = d == '<' ? str3.substring(i3 + 1, a - 1) : str3.substring(i3, a);
                dr6Var2.g = a;
                str = e74.a(substring);
            }
            this.d = this.a.g;
            if (str != null) {
                d();
                String str4 = this.c;
                int i4 = this.d;
                if (e.matcher(str4.substring(i4 - 1, i4)).matches()) {
                    dr6 dr6Var3 = this.a;
                    int i5 = this.d;
                    dr6Var3.g = i5;
                    int c = y1f.c(i5, dr6Var3.f);
                    if (c == -1) {
                        str2 = null;
                    } else {
                        String substring2 = dr6Var3.f.substring(dr6Var3.g + 1, c - 1);
                        dr6Var3.g = c;
                        str2 = e74.a(substring2);
                    }
                    this.d = this.a.g;
                    d();
                } else {
                    str2 = null;
                }
                dr6 dr6Var4 = this.a;
                dr6Var4.g = this.d;
                if (dr6Var4.d() == ')') {
                    this.d++;
                    z = true;
                } else {
                    this.d = i;
                    z = false;
                }
                if (!z) {
                    int i6 = this.d;
                    dr6 dr6Var5 = this.a;
                    dr6Var5.g = i6;
                    if (i6 < dr6Var5.f.length() && dr6Var5.f.charAt(dr6Var5.g) == '[') {
                        int i7 = dr6Var5.g + 1;
                        int b = y1f.b(i7, dr6Var5.f);
                        int i8 = b - i7;
                        if (b != -1 && i8 <= 999 && b < dr6Var5.f.length() && dr6Var5.f.charAt(b) == ']') {
                            dr6Var5.g = b + 1;
                        }
                    }
                    int i9 = this.a.g;
                    this.d = i9;
                    int i10 = i9 - i6;
                    String substring3 = i10 > 2 ? this.c.substring(i6, i10 + i6) : !j01Var.d ? this.c.substring(j01Var.b, i) : null;
                    if (substring3 != null) {
                        Pattern pattern = e74.a;
                        String replaceAll = e74.c.matcher(substring3.substring(1, substring3.length() - 1).trim().toLowerCase(Locale.ROOT)).replaceAll(" ");
                        dr6 dr6Var6 = this.a;
                        dr6Var6.getClass();
                        bc6 bc6Var = (bc6) ((Map) dr6Var6.a.c).get(replaceAll);
                        if (bc6Var != null) {
                            str = bc6Var.h;
                            str2 = bc6Var.i;
                            z = true;
                        }
                    }
                }
                if (z) {
                    this.d = i;
                    dr6 dr6Var7 = this.a;
                    dr6Var7.i = (j01) dr6Var7.i.f;
                    return e("]");
                }
                rr5 rr5Var = z2 ? new rr5(str, str2, (byte) 0) : new rr5(str, str2, (byte) 1);
                vo6 vo6Var = (vo6) etbVar.f;
                while (vo6Var != null) {
                    vo6 vo6Var2 = (vo6) vo6Var.f;
                    rr5Var.b(vo6Var);
                    vo6Var = vo6Var2;
                }
                yg3 yg3Var = (yg3) j01Var.g;
                dr6 dr6Var8 = this.a;
                dr6Var8.g = this.d;
                dr6Var8.e(yg3Var);
                this.d = this.a.g;
                vo6 vo6Var3 = (vo6) rr5Var.c;
                vo6 vo6Var4 = (vo6) rr5Var.d;
                if (vo6Var3 != vo6Var4) {
                    dze.b(vo6Var3, vo6Var4);
                }
                etbVar.g();
                dr6 dr6Var9 = this.a;
                j01 j01Var2 = (j01) dr6Var9.i.f;
                dr6Var9.i = j01Var2;
                if (!z2) {
                    while (j01Var2 != null) {
                        if (!j01Var2.a) {
                            j01Var2.c = false;
                        }
                        j01Var2 = (j01) j01Var2.f;
                    }
                }
                return rr5Var;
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

    @Override // jv5
    public final char c() {
        return ']';
    }
}
