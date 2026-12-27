// default package

import java.util.Arrays;
import java.util.Map;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class swd {
    public static final char[] r;
    public static final int[] s = {8364, q28.M1, 8218, 402, 8222, 8230, 8224, 8225, 710, 8240, q28.W5, 8249, q28.I5, q28.W1, 381, q28.Y1, q28.Z1, 8216, 8217, 8220, 8221, 8226, 8211, 8212, 732, 8482, q28.X5, 8250, q28.J5, q28.m2, 382, 376};
    public final hn1 a;
    public final ud8 b;
    public z66 d;
    public nwd i;
    public final mwd j;
    public final lwd k;
    public final hwd l;
    public final jwd m;
    public final iwd n;
    public String o;
    public final int[] p;
    public final int[] q;
    public izd c = izd.a;
    public boolean e = false;
    public String f = null;
    public final StringBuilder g = new StringBuilder(1024);
    public final StringBuilder h = new StringBuilder(1024);

    static {
        char[] cArr = {'\t', '\n', '\r', '\f', ' ', '<', '&'};
        r = cArr;
        Arrays.sort(cArr);
    }

    public swd(hn1 hn1Var, ud8 ud8Var) {
        mwd mwdVar = new mwd(2);
        mwdVar.m = new u00();
        this.j = mwdVar;
        this.k = new lwd(3);
        this.l = new hwd(5, (byte) 2);
        this.m = new jwd();
        this.n = new iwd();
        this.p = new int[1];
        this.q = new int[2];
        this.a = hn1Var;
        this.b = ud8Var;
    }

    public final void a(izd izdVar) {
        this.a.a();
        this.c = izdVar;
    }

    public final void b(String str) {
        ud8 ud8Var = this.b;
        if (ud8Var.size() < 0) {
            hn1 hn1Var = this.a;
            ud8Var.add(new pu5(hn1Var.f + hn1Var.e, "Invalid character reference: %s", new Object[]{str}));
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:9:0x002d, code lost:
    
        if (java.util.Arrays.binarySearch(swd.r, r3[r1.e]) >= 0) goto L11;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int[] c(Character ch, boolean z) {
        int i;
        char c;
        int i2;
        char c2;
        char c3;
        char c4;
        char c5;
        int[] iArr;
        int i3;
        String c6;
        char c7;
        int i4;
        int i5;
        hn1 hn1Var = this.a;
        String[] strArr = hn1Var.h;
        char[] cArr = hn1Var.a;
        if (!hn1Var.j() && (ch == null || ch.charValue() != hn1Var.i())) {
            hn1Var.b();
            if (!hn1Var.j()) {
            }
            hn1Var.g = hn1Var.e;
            boolean k = hn1Var.k("#");
            int[] iArr2 = this.p;
            if (k) {
                boolean l = hn1Var.l("X");
                if (l) {
                    hn1Var.b();
                    int i6 = hn1Var.e;
                    while (true) {
                        i5 = hn1Var.e;
                        iArr = null;
                        if (i5 >= hn1Var.c) {
                            c5 = 0;
                            break;
                        }
                        char c8 = cArr[i5];
                        if (c8 < '0' || c8 > '9') {
                            c5 = 0;
                            if (c8 >= 'A') {
                                if (c8 <= 'F') {
                                    continue;
                                }
                            }
                            if (c8 < 'a' || c8 > 'f') {
                                break;
                            }
                        }
                        hn1Var.e = i5 + 1;
                    }
                    c6 = hn1.c(cArr, strArr, i6, i5 - i6);
                } else {
                    c5 = 0;
                    iArr = null;
                    hn1Var.b();
                    int i7 = hn1Var.e;
                    while (true) {
                        i3 = hn1Var.e;
                        if (i3 >= hn1Var.c || (c7 = cArr[i3]) < '0' || c7 > '9') {
                            break;
                        }
                        hn1Var.e = i3 + 1;
                    }
                    c6 = hn1.c(cArr, strArr, i7, i3 - i7);
                }
                if (c6.length() == 0) {
                    b("numeric reference with no numerals");
                    hn1Var.e = hn1Var.g;
                    return iArr;
                }
                if (!hn1Var.k(";")) {
                    b("missing semicolon");
                }
                try {
                    i4 = Integer.valueOf(c6, l ? 16 : 10).intValue();
                } catch (NumberFormatException unused) {
                    i4 = -1;
                }
                if (i4 == -1 || ((i4 >= 55296 && i4 <= 57343) || i4 > 1114111)) {
                    b("character outside of valid range");
                    iArr2[c5] = 65533;
                    return iArr2;
                }
                if (i4 >= 128 && i4 < 160) {
                    b("character is not a valid unicode code point");
                    i4 = s[i4 - 128];
                }
                iArr2[c5] = i4;
                return iArr2;
            }
            hn1Var.b();
            int i8 = hn1Var.e;
            while (true) {
                int i9 = hn1Var.e;
                if (i9 >= hn1Var.c || (((c4 = cArr[i9]) < 'A' || c4 > 'Z') && ((c4 < 'a' || c4 > 'z') && !Character.isLetter(c4)))) {
                    break;
                }
                hn1Var.e++;
            }
            while (true) {
                i = hn1Var.e;
                if (i >= hn1Var.c || (c3 = cArr[i]) < '0' || c3 > '9') {
                    break;
                }
                hn1Var.e = i + 1;
            }
            String c9 = hn1.c(cArr, strArr, i8, i - i8);
            boolean m = hn1Var.m(';');
            Map map = or2.a;
            if (!map.containsKey(c9) || !m) {
                hn1Var.e = hn1Var.g;
                if (!m) {
                    return null;
                }
                b("invalid named referenece '" + c9 + "'");
                return null;
            }
            if (z && (hn1Var.o() || ((!hn1Var.j() && (c2 = cArr[hn1Var.e]) >= '0' && c2 <= '9') || hn1Var.n('=', '-', '_')))) {
                hn1Var.e = hn1Var.g;
                return null;
            }
            if (!hn1Var.k(";")) {
                b("missing semicolon");
            }
            String str = (String) map.get(c9);
            int[] iArr3 = this.q;
            if (str != null) {
                i2 = str.length();
                c = 0;
                if (i2 == 1) {
                    iArr3[0] = str.charAt(0);
                } else {
                    iArr3[0] = str.charAt(0);
                    iArr3[1] = str.charAt(1);
                }
            } else {
                c = 0;
                i2 = 0;
            }
            if (i2 == 1) {
                iArr2[c] = iArr3[c];
                return iArr2;
            }
            if (i2 == 2) {
                return iArr3;
            }
            no6.j("Unexpected characters returned for ".concat(c9));
            return null;
        }
        return null;
    }

    public final nwd d(boolean z) {
        nwd nwdVar;
        if (z) {
            nwdVar = this.j;
            nwdVar.s();
        } else {
            nwdVar = this.k;
            nwdVar.s();
        }
        this.i = nwdVar;
        return nwdVar;
    }

    public final void e() {
        z66.t(this.h);
    }

    public final void f(char c) {
        h(String.valueOf(c));
    }

    public final void g(z66 z66Var) {
        if (this.e) {
            no6.j("There is an unread token pending!");
            return;
        }
        this.d = z66Var;
        this.e = true;
        int i = z66Var.b;
        if (i == 2) {
            this.o = ((mwd) z66Var).e;
            return;
        }
        if (i != 3 || ((lwd) z66Var).m == null) {
            return;
        }
        ud8 ud8Var = this.b;
        if (ud8Var.size() < 0) {
            hn1 hn1Var = this.a;
            int i2 = hn1Var.f + hn1Var.e;
            pu5 pu5Var = new pu5();
            pu5Var.b = i2;
            pu5Var.c = "Attributes incorrectly present on end tag";
            ud8Var.add(pu5Var);
        }
    }

    public final void h(String str) {
        if (this.f == null) {
            this.f = str;
            return;
        }
        StringBuilder sb = this.g;
        if (sb.length() == 0) {
            sb.append(this.f);
        }
        sb.append(str);
    }

    public final void i() {
        g(this.n);
    }

    public final void j() {
        g(this.m);
    }

    public final void k() {
        nwd nwdVar = this.i;
        if (nwdVar.g != null) {
            nwdVar.A();
        }
        g(this.i);
    }

    public final void l(izd izdVar) {
        ud8 ud8Var = this.b;
        if (ud8Var.size() < 0) {
            hn1 hn1Var = this.a;
            ud8Var.add(new pu5(hn1Var.f + hn1Var.e, "Unexpectedly reached end of file (EOF) in input state [%s]", new Object[]{izdVar}));
        }
    }

    public final void m(izd izdVar) {
        ud8 ud8Var = this.b;
        if (ud8Var.size() < 0) {
            hn1 hn1Var = this.a;
            ud8Var.add(new pu5(hn1Var.f + hn1Var.e, "Unexpected character '%s' in input state [%s]", new Object[]{Character.valueOf(hn1Var.i()), izdVar}));
        }
    }

    public final boolean n() {
        return this.o != null && this.i.z().equalsIgnoreCase(this.o);
    }
}
