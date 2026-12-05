// default package

import java.util.Locale;
import java.util.Map;
import java.util.regex.Pattern;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class fl2 extends yt5 {
    public static final Pattern e = qp6.n;

    /* JADX WARN: Removed duplicated region for block: B:27:0x00da  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0177  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x01cf  */
    @Override // yt5
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final jn6 b() {
        boolean z;
        String str;
        String str2;
        int i = this.d + 1;
        this.d = i;
        qp6 qp6Var = this.a;
        zz0 zz0Var = qp6Var.i;
        if (zz0Var == null) {
            return e("]");
        }
        bsb bsbVar = (bsb) zz0Var.e;
        boolean z2 = zz0Var.a;
        if (!zz0Var.c) {
            qp6Var.i = (zz0) zz0Var.f;
            return e("]");
        }
        qp6Var.g = i;
        if (qp6Var.d() == '(') {
            this.d++;
            d();
            qp6 qp6Var2 = this.a;
            int i2 = this.d;
            qp6Var2.g = i2;
            int a = x0f.a(i2, qp6Var2.f);
            if (a == -1) {
                str = null;
            } else {
                char d = qp6Var2.d();
                String str3 = qp6Var2.f;
                int i3 = qp6Var2.g;
                String substring = d == '<' ? str3.substring(i3 + 1, a - 1) : str3.substring(i3, a);
                qp6Var2.g = a;
                str = w64.a(substring);
            }
            this.d = this.a.g;
            if (str != null) {
                d();
                String str4 = this.c;
                int i4 = this.d;
                if (e.matcher(str4.substring(i4 - 1, i4)).matches()) {
                    qp6 qp6Var3 = this.a;
                    int i5 = this.d;
                    qp6Var3.g = i5;
                    int c = x0f.c(i5, qp6Var3.f);
                    if (c == -1) {
                        str2 = null;
                    } else {
                        String substring2 = qp6Var3.f.substring(qp6Var3.g + 1, c - 1);
                        qp6Var3.g = c;
                        str2 = w64.a(substring2);
                    }
                    this.d = this.a.g;
                    d();
                } else {
                    str2 = null;
                }
                qp6 qp6Var4 = this.a;
                qp6Var4.g = this.d;
                if (qp6Var4.d() == ')') {
                    this.d++;
                    z = true;
                } else {
                    this.d = i;
                    z = false;
                }
                if (!z) {
                    int i6 = this.d;
                    qp6 qp6Var5 = this.a;
                    qp6Var5.g = i6;
                    if (i6 < qp6Var5.f.length() && qp6Var5.f.charAt(qp6Var5.g) == '[') {
                        int i7 = qp6Var5.g + 1;
                        int b = x0f.b(i7, qp6Var5.f);
                        int i8 = b - i7;
                        if (b != -1 && i8 <= 999 && b < qp6Var5.f.length() && qp6Var5.f.charAt(b) == ']') {
                            qp6Var5.g = b + 1;
                        }
                    }
                    int i9 = this.a.g;
                    this.d = i9;
                    int i10 = i9 - i6;
                    String substring3 = i10 > 2 ? this.c.substring(i6, i10 + i6) : !zz0Var.d ? this.c.substring(zz0Var.b, i) : null;
                    if (substring3 != null) {
                        Pattern pattern = w64.a;
                        String replaceAll = w64.c.matcher(substring3.substring(1, substring3.length() - 1).trim().toLowerCase(Locale.ROOT)).replaceAll(" ");
                        qp6 qp6Var6 = this.a;
                        qp6Var6.getClass();
                        ra6 ra6Var = (ra6) ((Map) qp6Var6.a.c).get(replaceAll);
                        if (ra6Var != null) {
                            str = ra6Var.h;
                            str2 = ra6Var.i;
                            z = true;
                        }
                    }
                }
                if (z) {
                    this.d = i;
                    qp6 qp6Var7 = this.a;
                    qp6Var7.i = (zz0) qp6Var7.i.f;
                    return e("]");
                }
                gq5 gq5Var = z2 ? new gq5(str, str2, (byte) 0) : new gq5(str, str2, (byte) 1);
                jn6 jn6Var = (jn6) bsbVar.f;
                while (jn6Var != null) {
                    jn6 jn6Var2 = (jn6) jn6Var.f;
                    gq5Var.b(jn6Var);
                    jn6Var = jn6Var2;
                }
                ng3 ng3Var = (ng3) zz0Var.g;
                qp6 qp6Var8 = this.a;
                qp6Var8.g = this.d;
                qp6Var8.e(ng3Var);
                this.d = this.a.g;
                jn6 jn6Var3 = (jn6) gq5Var.c;
                jn6 jn6Var4 = (jn6) gq5Var.d;
                if (jn6Var3 != jn6Var4) {
                    eye.b(jn6Var3, jn6Var4);
                }
                bsbVar.g();
                qp6 qp6Var9 = this.a;
                zz0 zz0Var2 = (zz0) qp6Var9.i.f;
                qp6Var9.i = zz0Var2;
                if (!z2) {
                    while (zz0Var2 != null) {
                        if (!zz0Var2.a) {
                            zz0Var2.c = false;
                        }
                        zz0Var2 = (zz0) zz0Var2.f;
                    }
                }
                return gq5Var;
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

    @Override // yt5
    public final char c() {
        return ']';
    }
}
