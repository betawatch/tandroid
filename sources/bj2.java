// default package

import java.util.Locale;
import java.util.Map;
import java.util.regex.Pattern;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class bj2 extends gr5 {
    public static final Pattern e = gn6.n;

    /* JADX WARN: Removed duplicated region for block: B:27:0x00da  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0177  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x01cf  */
    @Override // gr5
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final wk6 b() {
        boolean z;
        String str;
        String str2;
        int i = this.d + 1;
        this.d = i;
        gn6 gn6Var = this.a;
        c01 c01Var = gn6Var.i;
        if (c01Var == null) {
            return e("]");
        }
        ure ureVar = (ure) c01Var.e;
        boolean z2 = c01Var.a;
        if (!c01Var.b) {
            gn6Var.i = (c01) c01Var.f;
            return e("]");
        }
        gn6Var.g = i;
        if (gn6Var.d() == '(') {
            this.d++;
            d();
            gn6 gn6Var2 = this.a;
            int i2 = this.d;
            gn6Var2.g = i2;
            int a = v2i.a(i2, gn6Var2.f);
            if (a == -1) {
                str = null;
            } else {
                char d = gn6Var2.d();
                String str3 = gn6Var2.f;
                int i3 = gn6Var2.g;
                String substring = d == '<' ? str3.substring(i3 + 1, a - 1) : str3.substring(i3, a);
                gn6Var2.g = a;
                str = j44.a(substring);
            }
            this.d = this.a.g;
            if (str != null) {
                d();
                String str4 = this.c;
                int i4 = this.d;
                if (e.matcher(str4.substring(i4 - 1, i4)).matches()) {
                    gn6 gn6Var3 = this.a;
                    int i5 = this.d;
                    gn6Var3.g = i5;
                    int c = v2i.c(i5, gn6Var3.f);
                    if (c == -1) {
                        str2 = null;
                    } else {
                        String substring2 = gn6Var3.f.substring(gn6Var3.g + 1, c - 1);
                        gn6Var3.g = c;
                        str2 = j44.a(substring2);
                    }
                    this.d = this.a.g;
                    d();
                } else {
                    str2 = null;
                }
                gn6 gn6Var4 = this.a;
                gn6Var4.g = this.d;
                if (gn6Var4.d() == ')') {
                    this.d++;
                    z = true;
                } else {
                    this.d = i;
                    z = false;
                }
                if (!z) {
                    int i6 = this.d;
                    gn6 gn6Var5 = this.a;
                    gn6Var5.g = i6;
                    if (i6 < gn6Var5.f.length() && gn6Var5.f.charAt(gn6Var5.g) == '[') {
                        int i7 = gn6Var5.g + 1;
                        int b = v2i.b(i7, gn6Var5.f);
                        int i8 = b - i7;
                        if (b != -1 && i8 <= 999 && b < gn6Var5.f.length() && gn6Var5.f.charAt(b) == ']') {
                            gn6Var5.g = b + 1;
                        }
                    }
                    int i9 = this.a.g;
                    this.d = i9;
                    int i10 = i9 - i6;
                    String substring3 = i10 > 2 ? this.c.substring(i6, i10 + i6) : !c01Var.c ? this.c.substring(c01Var.d, i) : null;
                    if (substring3 != null) {
                        Pattern pattern = j44.a;
                        String replaceAll = j44.c.matcher(substring3.substring(1, substring3.length() - 1).trim().toLowerCase(Locale.ROOT)).replaceAll(" ");
                        gn6 gn6Var6 = this.a;
                        gn6Var6.getClass();
                        q76 q76Var = (q76) ((Map) gn6Var6.a.c).get(replaceAll);
                        if (q76Var != null) {
                            str = q76Var.h;
                            str2 = q76Var.i;
                            z = true;
                        }
                    }
                }
                if (z) {
                    this.d = i;
                    gn6 gn6Var7 = this.a;
                    gn6Var7.i = (c01) gn6Var7.i.f;
                    return e("]");
                }
                on5 on5Var = z2 ? new on5(str, str2, (byte) 0) : new on5(str, str2, (byte) 1);
                wk6 wk6Var = (wk6) ureVar.f;
                while (wk6Var != null) {
                    wk6 wk6Var2 = (wk6) wk6Var.f;
                    on5Var.b(wk6Var);
                    wk6Var = wk6Var2;
                }
                ff3 ff3Var = (ff3) c01Var.g;
                gn6 gn6Var8 = this.a;
                gn6Var8.g = this.d;
                gn6Var8.e(ff3Var);
                this.d = this.a.g;
                wk6 wk6Var3 = (wk6) on5Var.c;
                wk6 wk6Var4 = (wk6) on5Var.d;
                if (wk6Var3 != wk6Var4) {
                    a1i.b(wk6Var3, wk6Var4);
                }
                ureVar.g();
                gn6 gn6Var9 = this.a;
                c01 c01Var2 = (c01) gn6Var9.i.f;
                gn6Var9.i = c01Var2;
                if (!z2) {
                    while (c01Var2 != null) {
                        if (!c01Var2.a) {
                            c01Var2.b = false;
                        }
                        c01Var2 = (c01) c01Var2.f;
                    }
                }
                return on5Var;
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

    @Override // gr5
    public final char c() {
        return ']';
    }
}
