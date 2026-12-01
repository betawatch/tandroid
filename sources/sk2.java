// default package

import java.util.Locale;
import java.util.Map;
import java.util.regex.Pattern;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class sk2 extends ws5 {
    public static final Pattern e = mo6.n;

    /* JADX WARN: Removed duplicated region for block: B:27:0x00da  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0177  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x01cf  */
    @Override // ws5
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final fm6 b() {
        boolean z;
        String str;
        String str2;
        int i = this.d + 1;
        this.d = i;
        mo6 mo6Var = this.a;
        mz0 mz0Var = mo6Var.i;
        if (mz0Var == null) {
            return e("]");
        }
        tpb tpbVar = (tpb) mz0Var.e;
        boolean z2 = mz0Var.a;
        if (!mz0Var.c) {
            mo6Var.i = (mz0) mz0Var.f;
            return e("]");
        }
        mo6Var.g = i;
        if (mo6Var.d() == '(') {
            this.d++;
            d();
            mo6 mo6Var2 = this.a;
            int i2 = this.d;
            mo6Var2.g = i2;
            int a = iye.a(i2, mo6Var2.f);
            if (a == -1) {
                str = null;
            } else {
                char d = mo6Var2.d();
                String str3 = mo6Var2.f;
                int i3 = mo6Var2.g;
                String substring = d == '<' ? str3.substring(i3 + 1, a - 1) : str3.substring(i3, a);
                mo6Var2.g = a;
                str = c64.a(substring);
            }
            this.d = this.a.g;
            if (str != null) {
                d();
                String str4 = this.c;
                int i4 = this.d;
                if (e.matcher(str4.substring(i4 - 1, i4)).matches()) {
                    mo6 mo6Var3 = this.a;
                    int i5 = this.d;
                    mo6Var3.g = i5;
                    int c = iye.c(i5, mo6Var3.f);
                    if (c == -1) {
                        str2 = null;
                    } else {
                        String substring2 = mo6Var3.f.substring(mo6Var3.g + 1, c - 1);
                        mo6Var3.g = c;
                        str2 = c64.a(substring2);
                    }
                    this.d = this.a.g;
                    d();
                } else {
                    str2 = null;
                }
                mo6 mo6Var4 = this.a;
                mo6Var4.g = this.d;
                if (mo6Var4.d() == ')') {
                    this.d++;
                    z = true;
                } else {
                    this.d = i;
                    z = false;
                }
                if (!z) {
                    int i6 = this.d;
                    mo6 mo6Var5 = this.a;
                    mo6Var5.g = i6;
                    if (i6 < mo6Var5.f.length() && mo6Var5.f.charAt(mo6Var5.g) == '[') {
                        int i7 = mo6Var5.g + 1;
                        int b = iye.b(i7, mo6Var5.f);
                        int i8 = b - i7;
                        if (b != -1 && i8 <= 999 && b < mo6Var5.f.length() && mo6Var5.f.charAt(b) == ']') {
                            mo6Var5.g = b + 1;
                        }
                    }
                    int i9 = this.a.g;
                    this.d = i9;
                    int i10 = i9 - i6;
                    String substring3 = i10 > 2 ? this.c.substring(i6, i10 + i6) : !mz0Var.d ? this.c.substring(mz0Var.b, i) : null;
                    if (substring3 != null) {
                        Pattern pattern = c64.a;
                        String replaceAll = c64.c.matcher(substring3.substring(1, substring3.length() - 1).trim().toLowerCase(Locale.ROOT)).replaceAll(" ");
                        mo6 mo6Var6 = this.a;
                        mo6Var6.getClass();
                        m96 m96Var = (m96) ((Map) mo6Var6.a.c).get(replaceAll);
                        if (m96Var != null) {
                            str = m96Var.h;
                            str2 = m96Var.i;
                            z = true;
                        }
                    }
                }
                if (z) {
                    this.d = i;
                    mo6 mo6Var7 = this.a;
                    mo6Var7.i = (mz0) mo6Var7.i.f;
                    return e("]");
                }
                ep5 ep5Var = z2 ? new ep5(str, str2, (byte) 0) : new ep5(str, str2, (byte) 1);
                fm6 fm6Var = (fm6) tpbVar.f;
                while (fm6Var != null) {
                    fm6 fm6Var2 = (fm6) fm6Var.f;
                    ep5Var.b(fm6Var);
                    fm6Var = fm6Var2;
                }
                uf3 uf3Var = (uf3) mz0Var.g;
                mo6 mo6Var8 = this.a;
                mo6Var8.g = this.d;
                mo6Var8.e(uf3Var);
                this.d = this.a.g;
                fm6 fm6Var3 = (fm6) ep5Var.c;
                fm6 fm6Var4 = (fm6) ep5Var.d;
                if (fm6Var3 != fm6Var4) {
                    pve.b(fm6Var3, fm6Var4);
                }
                tpbVar.g();
                mo6 mo6Var9 = this.a;
                mz0 mz0Var2 = (mz0) mo6Var9.i.f;
                mo6Var9.i = mz0Var2;
                if (!z2) {
                    while (mz0Var2 != null) {
                        if (!mz0Var2.a) {
                            mz0Var2.c = false;
                        }
                        mz0Var2 = (mz0) mz0Var2.f;
                    }
                }
                return ep5Var;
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

    @Override // ws5
    public final char c() {
        return ']';
    }
}
