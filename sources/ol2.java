// default package

import java.util.Locale;
import java.util.Map;
import java.util.regex.Pattern;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class ol2 extends iv5 {
    public static final Pattern e = cr6.n;

    /* JADX WARN: Removed duplicated region for block: B:27:0x00da  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0177  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x01cf  */
    @Override // iv5
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final uo6 b() {
        boolean z;
        String str;
        String str2;
        int i = this.d + 1;
        this.d = i;
        cr6 cr6Var = this.a;
        j01 j01Var = cr6Var.i;
        if (j01Var == null) {
            return e("]");
        }
        zsb zsbVar = (zsb) j01Var.e;
        boolean z2 = j01Var.a;
        if (!j01Var.c) {
            cr6Var.i = (j01) j01Var.f;
            return e("]");
        }
        cr6Var.g = i;
        if (cr6Var.d() == '(') {
            this.d++;
            d();
            cr6 cr6Var2 = this.a;
            int i2 = this.d;
            cr6Var2.g = i2;
            int a = p1f.a(i2, cr6Var2.f);
            if (a == -1) {
                str = null;
            } else {
                char d = cr6Var2.d();
                String str3 = cr6Var2.f;
                int i3 = cr6Var2.g;
                String substring = d == '<' ? str3.substring(i3 + 1, a - 1) : str3.substring(i3, a);
                cr6Var2.g = a;
                str = d74.a(substring);
            }
            this.d = this.a.g;
            if (str != null) {
                d();
                String str4 = this.c;
                int i4 = this.d;
                if (e.matcher(str4.substring(i4 - 1, i4)).matches()) {
                    cr6 cr6Var3 = this.a;
                    int i5 = this.d;
                    cr6Var3.g = i5;
                    int c = p1f.c(i5, cr6Var3.f);
                    if (c == -1) {
                        str2 = null;
                    } else {
                        String substring2 = cr6Var3.f.substring(cr6Var3.g + 1, c - 1);
                        cr6Var3.g = c;
                        str2 = d74.a(substring2);
                    }
                    this.d = this.a.g;
                    d();
                } else {
                    str2 = null;
                }
                cr6 cr6Var4 = this.a;
                cr6Var4.g = this.d;
                if (cr6Var4.d() == ')') {
                    this.d++;
                    z = true;
                } else {
                    this.d = i;
                    z = false;
                }
                if (!z) {
                    int i6 = this.d;
                    cr6 cr6Var5 = this.a;
                    cr6Var5.g = i6;
                    if (i6 < cr6Var5.f.length() && cr6Var5.f.charAt(cr6Var5.g) == '[') {
                        int i7 = cr6Var5.g + 1;
                        int b = p1f.b(i7, cr6Var5.f);
                        int i8 = b - i7;
                        if (b != -1 && i8 <= 999 && b < cr6Var5.f.length() && cr6Var5.f.charAt(b) == ']') {
                            cr6Var5.g = b + 1;
                        }
                    }
                    int i9 = this.a.g;
                    this.d = i9;
                    int i10 = i9 - i6;
                    String substring3 = i10 > 2 ? this.c.substring(i6, i10 + i6) : !j01Var.d ? this.c.substring(j01Var.b, i) : null;
                    if (substring3 != null) {
                        Pattern pattern = d74.a;
                        String replaceAll = d74.c.matcher(substring3.substring(1, substring3.length() - 1).trim().toLowerCase(Locale.ROOT)).replaceAll(" ");
                        cr6 cr6Var6 = this.a;
                        cr6Var6.getClass();
                        ac6 ac6Var = (ac6) ((Map) cr6Var6.a.c).get(replaceAll);
                        if (ac6Var != null) {
                            str = ac6Var.h;
                            str2 = ac6Var.i;
                            z = true;
                        }
                    }
                }
                if (z) {
                    this.d = i;
                    cr6 cr6Var7 = this.a;
                    cr6Var7.i = (j01) cr6Var7.i.f;
                    return e("]");
                }
                qr5 qr5Var = z2 ? new qr5(str, str2, (byte) 0) : new qr5(str, str2, (byte) 1);
                uo6 uo6Var = (uo6) zsbVar.f;
                while (uo6Var != null) {
                    uo6 uo6Var2 = (uo6) uo6Var.f;
                    qr5Var.b(uo6Var);
                    uo6Var = uo6Var2;
                }
                xg3 xg3Var = (xg3) j01Var.g;
                cr6 cr6Var8 = this.a;
                cr6Var8.g = this.d;
                cr6Var8.e(xg3Var);
                this.d = this.a.g;
                uo6 uo6Var3 = (uo6) qr5Var.c;
                uo6 uo6Var4 = (uo6) qr5Var.d;
                if (uo6Var3 != uo6Var4) {
                    uye.b(uo6Var3, uo6Var4);
                }
                zsbVar.g();
                cr6 cr6Var9 = this.a;
                j01 j01Var2 = (j01) cr6Var9.i.f;
                cr6Var9.i = j01Var2;
                if (!z2) {
                    while (j01Var2 != null) {
                        if (!j01Var2.a) {
                            j01Var2.c = false;
                        }
                        j01Var2 = (j01) j01Var2.f;
                    }
                }
                return qr5Var;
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

    @Override // iv5
    public final char c() {
        return ']';
    }
}
