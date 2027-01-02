// default package

import java.util.Arrays;
import java.util.Map;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class g1f {
    public static final char[] r;
    public static final int[] s = {8364, jq7.M1, 8218, 402, 8222, 8230, 8224, 8225, 710, 8240, jq7.W5, 8249, jq7.I5, jq7.W1, 381, jq7.Y1, jq7.Z1, 8216, 8217, 8220, 8221, 8226, 8211, 8212, 732, 8482, jq7.X5, 8250, jq7.J5, jq7.m2, 382, 376};
    public final yk1 a;
    public final s18 b;
    public xv5 d;
    public b1f i;
    public final a1f j;
    public final z0f k;
    public final v0f l;
    public final x0f m;
    public final w0f n;
    public String o;
    public final int[] p;
    public final int[] q;
    public w3f c = w3f.a;
    public boolean e = false;
    public String f = null;
    public final StringBuilder g = new StringBuilder(1024);
    public final StringBuilder h = new StringBuilder(1024);

    static {
        char[] cArr = {'\t', '\n', '\r', '\f', ' ', '<', '&'};
        r = cArr;
        Arrays.sort(cArr);
    }

    public g1f(yk1 yk1Var, s18 s18Var) {
        a1f a1fVar = new a1f(2);
        a1fVar.m = new a00();
        this.j = a1fVar;
        this.k = new z0f(3);
        this.l = new v0f(5, (byte) 2);
        this.m = new x0f();
        this.n = new w0f();
        this.p = new int[1];
        this.q = new int[2];
        this.a = yk1Var;
        this.b = s18Var;
    }

    public final void a(w3f w3fVar) {
        this.a.a();
        this.c = w3fVar;
    }

    public final void b(String str) {
        s18 s18Var = this.b;
        if (s18Var.size() < 0) {
            yk1 yk1Var = this.a;
            s18Var.add(new ck5(yk1Var.f + yk1Var.e, "Invalid character reference: %s", new Object[]{str}));
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:9:0x002d, code lost:
    
        if (java.util.Arrays.binarySearch(g1f.r, r3[r1.e]) >= 0) goto L11;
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
        yk1 yk1Var = this.a;
        String[] strArr = yk1Var.h;
        char[] cArr = yk1Var.a;
        if (!yk1Var.j() && (ch == null || ch.charValue() != yk1Var.i())) {
            yk1Var.b();
            if (!yk1Var.j()) {
            }
            yk1Var.g = yk1Var.e;
            boolean k = yk1Var.k("#");
            int[] iArr2 = this.p;
            if (k) {
                boolean l = yk1Var.l("X");
                if (l) {
                    yk1Var.b();
                    int i6 = yk1Var.e;
                    while (true) {
                        i5 = yk1Var.e;
                        iArr = null;
                        if (i5 >= yk1Var.c) {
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
                        yk1Var.e = i5 + 1;
                    }
                    c6 = yk1.c(cArr, strArr, i6, i5 - i6);
                } else {
                    c5 = 0;
                    iArr = null;
                    yk1Var.b();
                    int i7 = yk1Var.e;
                    while (true) {
                        i3 = yk1Var.e;
                        if (i3 >= yk1Var.c || (c7 = cArr[i3]) < '0' || c7 > '9') {
                            break;
                        }
                        yk1Var.e = i3 + 1;
                    }
                    c6 = yk1.c(cArr, strArr, i7, i3 - i7);
                }
                if (c6.length() == 0) {
                    b("numeric reference with no numerals");
                    yk1Var.e = yk1Var.g;
                    return iArr;
                }
                if (!yk1Var.k(";")) {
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
            yk1Var.b();
            int i8 = yk1Var.e;
            while (true) {
                int i9 = yk1Var.e;
                if (i9 >= yk1Var.c || (((c4 = cArr[i9]) < 'A' || c4 > 'Z') && ((c4 < 'a' || c4 > 'z') && !Character.isLetter(c4)))) {
                    break;
                }
                yk1Var.e++;
            }
            while (true) {
                i = yk1Var.e;
                if (i >= yk1Var.c || (c3 = cArr[i]) < '0' || c3 > '9') {
                    break;
                }
                yk1Var.e = i + 1;
            }
            String c9 = yk1.c(cArr, strArr, i8, i - i8);
            boolean m = yk1Var.m(';');
            Map map = rm2.a;
            if (!map.containsKey(c9) || !m) {
                yk1Var.e = yk1Var.g;
                if (!m) {
                    return null;
                }
                b("invalid named referenece '" + c9 + "'");
                return null;
            }
            if (z && (yk1Var.o() || ((!yk1Var.j() && (c2 = cArr[yk1Var.e]) >= '0' && c2 <= '9') || yk1Var.n('=', '-', '_')))) {
                yk1Var.e = yk1Var.g;
                return null;
            }
            if (!yk1Var.k(";")) {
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
            ld6.l("Unexpected characters returned for ".concat(c9));
            return null;
        }
        return null;
    }

    public final b1f d(boolean z) {
        b1f b1fVar;
        if (z) {
            b1fVar = this.j;
            b1fVar.s();
        } else {
            b1fVar = this.k;
            b1fVar.s();
        }
        this.i = b1fVar;
        return b1fVar;
    }

    public final void e() {
        xv5.t(this.h);
    }

    public final void f(char c) {
        h(String.valueOf(c));
    }

    public final void g(xv5 xv5Var) {
        if (this.e) {
            ld6.l("There is an unread token pending!");
            return;
        }
        this.d = xv5Var;
        this.e = true;
        int i = xv5Var.b;
        if (i == 2) {
            this.o = ((a1f) xv5Var).e;
            return;
        }
        if (i != 3 || ((z0f) xv5Var).m == null) {
            return;
        }
        s18 s18Var = this.b;
        if (s18Var.size() < 0) {
            yk1 yk1Var = this.a;
            int i2 = yk1Var.f + yk1Var.e;
            ck5 ck5Var = new ck5();
            ck5Var.b = i2;
            ck5Var.c = "Attributes incorrectly present on end tag";
            s18Var.add(ck5Var);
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
        b1f b1fVar = this.i;
        if (b1fVar.g != null) {
            b1fVar.A();
        }
        g(this.i);
    }

    public final void l(w3f w3fVar) {
        s18 s18Var = this.b;
        if (s18Var.size() < 0) {
            yk1 yk1Var = this.a;
            s18Var.add(new ck5(yk1Var.f + yk1Var.e, "Unexpectedly reached end of file (EOF) in input state [%s]", new Object[]{w3fVar}));
        }
    }

    public final void m(w3f w3fVar) {
        s18 s18Var = this.b;
        if (s18Var.size() < 0) {
            yk1 yk1Var = this.a;
            s18Var.add(new ck5(yk1Var.f + yk1Var.e, "Unexpected character '%s' in input state [%s]", new Object[]{Character.valueOf(yk1Var.i()), w3fVar}));
        }
    }

    public final boolean n() {
        return this.o != null && this.i.z().equalsIgnoreCase(this.o);
    }
}
