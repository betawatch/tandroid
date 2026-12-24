// default package

import java.util.Locale;
import java.util.Map;
import java.util.regex.Pattern;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class go2 extends k26 {
    public static final Pattern e = fz6.n;

    /* JADX WARN: Removed duplicated region for block: B:27:0x00da  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0177  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x01cf  */
    @Override // k26
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final lw6 b() {
        boolean z;
        String str;
        String str2;
        int i = this.d + 1;
        this.d = i;
        fz6 fz6Var = this.a;
        z11 z11Var = fz6Var.i;
        if (z11Var == null) {
            return e("]");
        }
        a5c a5cVar = (a5c) z11Var.e;
        boolean z2 = z11Var.a;
        if (!z11Var.c) {
            fz6Var.i = (z11) z11Var.f;
            return e("]");
        }
        fz6Var.g = i;
        if (fz6Var.d() == '(') {
            this.d++;
            d();
            fz6 fz6Var2 = this.a;
            int i2 = this.d;
            fz6Var2.g = i2;
            int a = bhf.a(i2, fz6Var2.f);
            if (a == -1) {
                str = null;
            } else {
                char d = fz6Var2.d();
                String str3 = fz6Var2.f;
                int i3 = fz6Var2.g;
                String substring = d == '<' ? str3.substring(i3 + 1, a - 1) : str3.substring(i3, a);
                fz6Var2.g = a;
                str = wb4.a(substring);
            }
            this.d = this.a.g;
            if (str != null) {
                d();
                String str4 = this.c;
                int i4 = this.d;
                if (e.matcher(str4.substring(i4 - 1, i4)).matches()) {
                    fz6 fz6Var3 = this.a;
                    int i5 = this.d;
                    fz6Var3.g = i5;
                    int c = bhf.c(i5, fz6Var3.f);
                    if (c == -1) {
                        str2 = null;
                    } else {
                        String substring2 = fz6Var3.f.substring(fz6Var3.g + 1, c - 1);
                        fz6Var3.g = c;
                        str2 = wb4.a(substring2);
                    }
                    this.d = this.a.g;
                    d();
                } else {
                    str2 = null;
                }
                fz6 fz6Var4 = this.a;
                fz6Var4.g = this.d;
                if (fz6Var4.d() == ')') {
                    this.d++;
                    z = true;
                } else {
                    this.d = i;
                    z = false;
                }
                if (!z) {
                    int i6 = this.d;
                    fz6 fz6Var5 = this.a;
                    fz6Var5.g = i6;
                    if (i6 < fz6Var5.f.length() && fz6Var5.f.charAt(fz6Var5.g) == '[') {
                        int i7 = fz6Var5.g + 1;
                        int b = bhf.b(i7, fz6Var5.f);
                        int i8 = b - i7;
                        if (b != -1 && i8 <= 999 && b < fz6Var5.f.length() && fz6Var5.f.charAt(b) == ']') {
                            fz6Var5.g = b + 1;
                        }
                    }
                    int i9 = this.a.g;
                    this.d = i9;
                    int i10 = i9 - i6;
                    String substring3 = i10 > 2 ? this.c.substring(i6, i10 + i6) : !z11Var.d ? this.c.substring(z11Var.b, i) : null;
                    if (substring3 != null) {
                        Pattern pattern = wb4.a;
                        String replaceAll = wb4.c.matcher(substring3.substring(1, substring3.length() - 1).trim().toLowerCase(Locale.ROOT)).replaceAll(" ");
                        fz6 fz6Var6 = this.a;
                        fz6Var6.getClass();
                        oj6 oj6Var = (oj6) ((Map) fz6Var6.a.c).get(replaceAll);
                        if (oj6Var != null) {
                            str = oj6Var.h;
                            str2 = oj6Var.i;
                            z = true;
                        }
                    }
                }
                if (z) {
                    this.d = i;
                    fz6 fz6Var7 = this.a;
                    fz6Var7.i = (z11) fz6Var7.i.f;
                    return e("]");
                }
                py5 py5Var = z2 ? new py5(str, str2, (byte) 0) : new py5(str, str2, (byte) 1);
                lw6 lw6Var = (lw6) a5cVar.f;
                while (lw6Var != null) {
                    lw6 lw6Var2 = (lw6) lw6Var.f;
                    py5Var.b(lw6Var);
                    lw6Var = lw6Var2;
                }
                dl3 dl3Var = (dl3) z11Var.g;
                fz6 fz6Var8 = this.a;
                fz6Var8.g = this.d;
                fz6Var8.e(dl3Var);
                this.d = this.a.g;
                lw6 lw6Var3 = (lw6) py5Var.c;
                lw6 lw6Var4 = (lw6) py5Var.d;
                if (lw6Var3 != lw6Var4) {
                    def.b(lw6Var3, lw6Var4);
                }
                a5cVar.g();
                fz6 fz6Var9 = this.a;
                z11 z11Var2 = (z11) fz6Var9.i.f;
                fz6Var9.i = z11Var2;
                if (!z2) {
                    while (z11Var2 != null) {
                        if (!z11Var2.a) {
                            z11Var2.c = false;
                        }
                        z11Var2 = (z11) z11Var2.f;
                    }
                }
                return py5Var;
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

    @Override // k26
    public final char c() {
        return ']';
    }
}
