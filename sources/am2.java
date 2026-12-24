// default package

import java.util.Locale;
import java.util.Map;
import java.util.regex.Pattern;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public final class am2 extends sw5 {
    public static final Pattern e = dt6.n;

    /* JADX WARN: Removed duplicated region for block: B:27:0x00da  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0177  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x01cf  */
    @Override // sw5
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final jq6 b() {
        boolean z;
        String str;
        String str2;
        int i = this.d + 1;
        this.d = i;
        dt6 dt6Var = this.a;
        g01 g01Var = dt6Var.i;
        if (g01Var == null) {
            return e("]");
        }
        exb exbVar = (exb) g01Var.e;
        boolean z2 = g01Var.a;
        if (!g01Var.c) {
            dt6Var.i = (g01) g01Var.f;
            return e("]");
        }
        dt6Var.g = i;
        if (dt6Var.d() == '(') {
            this.d++;
            d();
            dt6 dt6Var2 = this.a;
            int i2 = this.d;
            dt6Var2.g = i2;
            int a = b7f.a(i2, dt6Var2.f);
            if (a == -1) {
                str = null;
            } else {
                char d = dt6Var2.d();
                String str3 = dt6Var2.f;
                int i3 = dt6Var2.g;
                String substring = d == '<' ? str3.substring(i3 + 1, a - 1) : str3.substring(i3, a);
                dt6Var2.g = a;
                str = r74.a(substring);
            }
            this.d = this.a.g;
            if (str != null) {
                d();
                String str4 = this.c;
                int i4 = this.d;
                if (e.matcher(str4.substring(i4 - 1, i4)).matches()) {
                    dt6 dt6Var3 = this.a;
                    int i5 = this.d;
                    dt6Var3.g = i5;
                    int c = b7f.c(i5, dt6Var3.f);
                    if (c == -1) {
                        str2 = null;
                    } else {
                        String substring2 = dt6Var3.f.substring(dt6Var3.g + 1, c - 1);
                        dt6Var3.g = c;
                        str2 = r74.a(substring2);
                    }
                    this.d = this.a.g;
                    d();
                } else {
                    str2 = null;
                }
                dt6 dt6Var4 = this.a;
                dt6Var4.g = this.d;
                if (dt6Var4.d() == ')') {
                    this.d++;
                    z = true;
                } else {
                    this.d = i;
                    z = false;
                }
                if (!z) {
                    int i6 = this.d;
                    dt6 dt6Var5 = this.a;
                    dt6Var5.g = i6;
                    if (i6 < dt6Var5.f.length() && dt6Var5.f.charAt(dt6Var5.g) == '[') {
                        int i7 = dt6Var5.g + 1;
                        int b = b7f.b(i7, dt6Var5.f);
                        int i8 = b - i7;
                        if (b != -1 && i8 <= 999 && b < dt6Var5.f.length() && dt6Var5.f.charAt(b) == ']') {
                            dt6Var5.g = b + 1;
                        }
                    }
                    int i9 = this.a.g;
                    this.d = i9;
                    int i10 = i9 - i6;
                    String substring3 = i10 > 2 ? this.c.substring(i6, i10 + i6) : !g01Var.d ? this.c.substring(g01Var.b, i) : null;
                    if (substring3 != null) {
                        Pattern pattern = r74.a;
                        String replaceAll = r74.c.matcher(substring3.substring(1, substring3.length() - 1).trim().toLowerCase(Locale.ROOT)).replaceAll(" ");
                        dt6 dt6Var6 = this.a;
                        dt6Var6.getClass();
                        nd6 nd6Var = (nd6) ((Map) dt6Var6.a.c).get(replaceAll);
                        if (nd6Var != null) {
                            str = nd6Var.h;
                            str2 = nd6Var.i;
                            z = true;
                        }
                    }
                }
                if (z) {
                    this.d = i;
                    dt6 dt6Var7 = this.a;
                    dt6Var7.i = (g01) dt6Var7.i.f;
                    return e("]");
                }
                bt5 bt5Var = z2 ? new bt5(str, str2, (byte) 0) : new bt5(str, str2, (byte) 1);
                jq6 jq6Var = (jq6) exbVar.f;
                while (jq6Var != null) {
                    jq6 jq6Var2 = (jq6) jq6Var.f;
                    bt5Var.b(jq6Var);
                    jq6Var = jq6Var2;
                }
                gh3 gh3Var = (gh3) g01Var.g;
                dt6 dt6Var8 = this.a;
                dt6Var8.g = this.d;
                dt6Var8.e(gh3Var);
                this.d = this.a.g;
                jq6 jq6Var3 = (jq6) bt5Var.c;
                jq6 jq6Var4 = (jq6) bt5Var.d;
                if (jq6Var3 != jq6Var4) {
                    i4f.b(jq6Var3, jq6Var4);
                }
                exbVar.g();
                dt6 dt6Var9 = this.a;
                g01 g01Var2 = (g01) dt6Var9.i.f;
                dt6Var9.i = g01Var2;
                if (!z2) {
                    while (g01Var2 != null) {
                        if (!g01Var2.a) {
                            g01Var2.c = false;
                        }
                        g01Var2 = (g01) g01Var2.f;
                    }
                }
                return bt5Var;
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

    @Override // sw5
    public final char c() {
        return ']';
    }
}
