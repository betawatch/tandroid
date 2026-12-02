// default package

import java.util.Locale;
import java.util.Map;
import java.util.regex.Pattern;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes.dex */
public final class sk2 extends vs5 {
    public static final Pattern e = lo6.n;

    /* JADX WARN: Removed duplicated region for block: B:27:0x00da  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0177  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x01cf  */
    @Override // vs5
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final em6 b() {
        boolean z;
        String str;
        String str2;
        int i = this.d + 1;
        this.d = i;
        lo6 lo6Var = this.a;
        mz0 mz0Var = lo6Var.i;
        if (mz0Var == null) {
            return e("]");
        }
        vpb vpbVar = (vpb) mz0Var.e;
        boolean z2 = mz0Var.a;
        if (!mz0Var.c) {
            lo6Var.i = (mz0) mz0Var.f;
            return e("]");
        }
        lo6Var.g = i;
        if (lo6Var.d() == '(') {
            this.d++;
            d();
            lo6 lo6Var2 = this.a;
            int i2 = this.d;
            lo6Var2.g = i2;
            int a = jye.a(i2, lo6Var2.f);
            if (a == -1) {
                str = null;
            } else {
                char d = lo6Var2.d();
                String str3 = lo6Var2.f;
                int i3 = lo6Var2.g;
                String substring = d == '<' ? str3.substring(i3 + 1, a - 1) : str3.substring(i3, a);
                lo6Var2.g = a;
                str = b64.a(substring);
            }
            this.d = this.a.g;
            if (str != null) {
                d();
                String str4 = this.c;
                int i4 = this.d;
                if (e.matcher(str4.substring(i4 - 1, i4)).matches()) {
                    lo6 lo6Var3 = this.a;
                    int i5 = this.d;
                    lo6Var3.g = i5;
                    int c = jye.c(i5, lo6Var3.f);
                    if (c == -1) {
                        str2 = null;
                    } else {
                        String substring2 = lo6Var3.f.substring(lo6Var3.g + 1, c - 1);
                        lo6Var3.g = c;
                        str2 = b64.a(substring2);
                    }
                    this.d = this.a.g;
                    d();
                } else {
                    str2 = null;
                }
                lo6 lo6Var4 = this.a;
                lo6Var4.g = this.d;
                if (lo6Var4.d() == ')') {
                    this.d++;
                    z = true;
                } else {
                    this.d = i;
                    z = false;
                }
                if (!z) {
                    int i6 = this.d;
                    lo6 lo6Var5 = this.a;
                    lo6Var5.g = i6;
                    if (i6 < lo6Var5.f.length() && lo6Var5.f.charAt(lo6Var5.g) == '[') {
                        int i7 = lo6Var5.g + 1;
                        int b = jye.b(i7, lo6Var5.f);
                        int i8 = b - i7;
                        if (b != -1 && i8 <= 999 && b < lo6Var5.f.length() && lo6Var5.f.charAt(b) == ']') {
                            lo6Var5.g = b + 1;
                        }
                    }
                    int i9 = this.a.g;
                    this.d = i9;
                    int i10 = i9 - i6;
                    String substring3 = i10 > 2 ? this.c.substring(i6, i10 + i6) : !mz0Var.d ? this.c.substring(mz0Var.b, i) : null;
                    if (substring3 != null) {
                        Pattern pattern = b64.a;
                        String replaceAll = b64.c.matcher(substring3.substring(1, substring3.length() - 1).trim().toLowerCase(Locale.ROOT)).replaceAll(" ");
                        lo6 lo6Var6 = this.a;
                        lo6Var6.getClass();
                        m96 m96Var = (m96) ((Map) lo6Var6.a.c).get(replaceAll);
                        if (m96Var != null) {
                            str = m96Var.h;
                            str2 = m96Var.i;
                            z = true;
                        }
                    }
                }
                if (z) {
                    this.d = i;
                    lo6 lo6Var7 = this.a;
                    lo6Var7.i = (mz0) lo6Var7.i.f;
                    return e("]");
                }
                dp5 dp5Var = z2 ? new dp5(str, str2, (byte) 0) : new dp5(str, str2, (byte) 1);
                em6 em6Var = (em6) vpbVar.f;
                while (em6Var != null) {
                    em6 em6Var2 = (em6) em6Var.f;
                    dp5Var.b(em6Var);
                    em6Var = em6Var2;
                }
                uf3 uf3Var = (uf3) mz0Var.g;
                lo6 lo6Var8 = this.a;
                lo6Var8.g = this.d;
                lo6Var8.e(uf3Var);
                this.d = this.a.g;
                em6 em6Var3 = (em6) dp5Var.c;
                em6 em6Var4 = (em6) dp5Var.d;
                if (em6Var3 != em6Var4) {
                    qve.b(em6Var3, em6Var4);
                }
                vpbVar.g();
                lo6 lo6Var9 = this.a;
                mz0 mz0Var2 = (mz0) lo6Var9.i.f;
                lo6Var9.i = mz0Var2;
                if (!z2) {
                    while (mz0Var2 != null) {
                        if (!mz0Var2.a) {
                            mz0Var2.c = false;
                        }
                        mz0Var2 = (mz0) mz0Var2.f;
                    }
                }
                return dp5Var;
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

    @Override // vs5
    public final char c() {
        return ']';
    }
}
