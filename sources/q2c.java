// default package

import java.util.Arrays;
import java.util.Map;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class q2c {
    public static final char[] r;
    public static final int[] s = {8364, dv7.M1, 8218, 402, 8222, 8230, 8224, 8225, 710, 8240, dv7.W5, 8249, dv7.I5, dv7.W1, 381, dv7.Y1, dv7.Z1, 8216, 8217, 8220, 8221, 8226, 8211, 8212, 732, 8482, dv7.X5, 8250, dv7.J5, dv7.m2, 382, 376};
    public final ul1 a;
    public final a68 b;
    public zz5 d;
    public l2c i;
    public final k2c j;
    public final j2c k;
    public final f2c l;
    public final h2c m;
    public final g2c n;
    public String o;
    public final int[] p;
    public final int[] q;
    public g5c c = g5c.a;
    public boolean e = false;
    public String f = null;
    public final StringBuilder g = new StringBuilder(1024);
    public final StringBuilder h = new StringBuilder(1024);

    static {
        char[] cArr = {'\t', '\n', '\r', '\f', ' ', '<', '&'};
        r = cArr;
        Arrays.sort(cArr);
    }

    public q2c(ul1 ul1Var, a68 a68Var) {
        k2c k2cVar = new k2c(2);
        k2cVar.m = new qz();
        this.j = k2cVar;
        this.k = new j2c(3);
        this.l = new f2c(5, (byte) 2);
        this.m = new h2c();
        this.n = new g2c();
        this.p = new int[1];
        this.q = new int[2];
        this.a = ul1Var;
        this.b = a68Var;
    }

    public final void a(g5c g5cVar) {
        this.a.a();
        this.c = g5cVar;
    }

    public final void b(String str) {
        a68 a68Var = this.b;
        if (a68Var.size() < 0) {
            ul1 ul1Var = this.a;
            a68Var.add(new co5(ul1Var.f + ul1Var.e, "Invalid character reference: %s", new Object[]{str}));
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:9:0x002d, code lost:
    
        if (java.util.Arrays.binarySearch(q2c.r, r3[r1.e]) >= 0) goto L11;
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
        ul1 ul1Var = this.a;
        String[] strArr = ul1Var.h;
        char[] cArr = ul1Var.a;
        if (!ul1Var.j() && (ch == null || ch.charValue() != ul1Var.i())) {
            ul1Var.b();
            if (!ul1Var.j()) {
            }
            ul1Var.g = ul1Var.e;
            boolean k = ul1Var.k("#");
            int[] iArr2 = this.p;
            if (k) {
                boolean l = ul1Var.l("X");
                if (l) {
                    ul1Var.b();
                    int i6 = ul1Var.e;
                    while (true) {
                        i5 = ul1Var.e;
                        iArr = null;
                        if (i5 >= ul1Var.c) {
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
                        ul1Var.e = i5 + 1;
                    }
                    c6 = ul1.c(cArr, strArr, i6, i5 - i6);
                } else {
                    c5 = 0;
                    iArr = null;
                    ul1Var.b();
                    int i7 = ul1Var.e;
                    while (true) {
                        i3 = ul1Var.e;
                        if (i3 >= ul1Var.c || (c7 = cArr[i3]) < '0' || c7 > '9') {
                            break;
                        }
                        ul1Var.e = i3 + 1;
                    }
                    c6 = ul1.c(cArr, strArr, i7, i3 - i7);
                }
                if (c6.length() == 0) {
                    b("numeric reference with no numerals");
                    ul1Var.e = ul1Var.g;
                    return iArr;
                }
                if (!ul1Var.k(";")) {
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
            ul1Var.b();
            int i8 = ul1Var.e;
            while (true) {
                int i9 = ul1Var.e;
                if (i9 >= ul1Var.c || (((c4 = cArr[i9]) < 'A' || c4 > 'Z') && ((c4 < 'a' || c4 > 'z') && !Character.isLetter(c4)))) {
                    break;
                }
                ul1Var.e++;
            }
            while (true) {
                i = ul1Var.e;
                if (i >= ul1Var.c || (c3 = cArr[i]) < '0' || c3 > '9') {
                    break;
                }
                ul1Var.e = i + 1;
            }
            String c9 = ul1.c(cArr, strArr, i8, i - i8);
            boolean m = ul1Var.m(';');
            Map map = ep2.a;
            if (!map.containsKey(c9) || !m) {
                ul1Var.e = ul1Var.g;
                if (!m) {
                    return null;
                }
                b("invalid named referenece '" + c9 + "'");
                return null;
            }
            if (z && (ul1Var.o() || ((!ul1Var.j() && (c2 = cArr[ul1Var.e]) >= '0' && c2 <= '9') || ul1Var.n('=', '-', '_')))) {
                ul1Var.e = ul1Var.g;
                return null;
            }
            if (!ul1Var.k(";")) {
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
            jh6.j("Unexpected characters returned for ".concat(c9));
            return null;
        }
        return null;
    }

    public final l2c d(boolean z) {
        l2c l2cVar;
        if (z) {
            l2cVar = this.j;
            l2cVar.s();
        } else {
            l2cVar = this.k;
            l2cVar.s();
        }
        this.i = l2cVar;
        return l2cVar;
    }

    public final void e() {
        zz5.t(this.h);
    }

    public final void f(char c) {
        h(String.valueOf(c));
    }

    public final void g(zz5 zz5Var) {
        if (this.e) {
            jh6.j("There is an unread token pending!");
            return;
        }
        this.d = zz5Var;
        this.e = true;
        int i = zz5Var.b;
        if (i == 2) {
            this.o = ((k2c) zz5Var).e;
            return;
        }
        if (i != 3 || ((j2c) zz5Var).m == null) {
            return;
        }
        a68 a68Var = this.b;
        if (a68Var.size() < 0) {
            ul1 ul1Var = this.a;
            int i2 = ul1Var.f + ul1Var.e;
            co5 co5Var = new co5();
            co5Var.b = i2;
            co5Var.c = "Attributes incorrectly present on end tag";
            a68Var.add(co5Var);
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
        l2c l2cVar = this.i;
        if (l2cVar.g != null) {
            l2cVar.A();
        }
        g(this.i);
    }

    public final void l(g5c g5cVar) {
        a68 a68Var = this.b;
        if (a68Var.size() < 0) {
            ul1 ul1Var = this.a;
            a68Var.add(new co5(ul1Var.f + ul1Var.e, "Unexpectedly reached end of file (EOF) in input state [%s]", new Object[]{g5cVar}));
        }
    }

    public final void m(g5c g5cVar) {
        a68 a68Var = this.b;
        if (a68Var.size() < 0) {
            ul1 ul1Var = this.a;
            a68Var.add(new co5(ul1Var.f + ul1Var.e, "Unexpected character '%s' in input state [%s]", new Object[]{Character.valueOf(ul1Var.i()), g5cVar}));
        }
    }

    public final boolean n() {
        return this.o != null && this.i.z().equalsIgnoreCase(this.o);
    }
}
