// default package

import java.util.Arrays;
import java.util.Map;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes.dex */
public final class a0c {
    public static final char[] r;
    public static final int[] s = {8364, es7.M1, 8218, 402, 8222, 8230, 8224, 8225, 710, 8240, es7.W5, 8249, es7.I5, es7.W1, 381, es7.Y1, es7.Z1, 8216, 8217, 8220, 8221, 8226, 8211, 8212, 732, 8482, es7.X5, 8250, es7.J5, es7.m2, 382, 376};
    public final jl1 a;
    public final e38 b;
    public fy5 d;
    public vzb i;
    public final uzb j;
    public final tzb k;
    public final pzb l;
    public final rzb m;
    public final qzb n;
    public String o;
    public final int[] p;
    public final int[] q;
    public q2c c = q2c.a;
    public boolean e = false;
    public String f = null;
    public final StringBuilder g = new StringBuilder(1024);
    public final StringBuilder h = new StringBuilder(1024);

    static {
        char[] cArr = {'\t', '\n', '\r', '\f', ' ', '<', '&'};
        r = cArr;
        Arrays.sort(cArr);
    }

    public a0c(jl1 jl1Var, e38 e38Var) {
        uzb uzbVar = new uzb(2);
        uzbVar.m = new ez();
        this.j = uzbVar;
        this.k = new tzb(3);
        this.l = new pzb(5, (byte) 2);
        this.m = new rzb();
        this.n = new qzb();
        this.p = new int[1];
        this.q = new int[2];
        this.a = jl1Var;
        this.b = e38Var;
    }

    public final void a(q2c q2cVar) {
        this.a.a();
        this.c = q2cVar;
    }

    public final void b(String str) {
        e38 e38Var = this.b;
        if (e38Var.size() < 0) {
            jl1 jl1Var = this.a;
            e38Var.add(new km5(jl1Var.f + jl1Var.e, "Invalid character reference: %s", new Object[]{str}));
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:9:0x002d, code lost:
    
        if (java.util.Arrays.binarySearch(a0c.r, r3[r1.e]) >= 0) goto L11;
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
        jl1 jl1Var = this.a;
        String[] strArr = jl1Var.h;
        char[] cArr = jl1Var.a;
        if (!jl1Var.j() && (ch == null || ch.charValue() != jl1Var.i())) {
            jl1Var.b();
            if (!jl1Var.j()) {
            }
            jl1Var.g = jl1Var.e;
            boolean k = jl1Var.k("#");
            int[] iArr2 = this.p;
            if (k) {
                boolean l = jl1Var.l("X");
                if (l) {
                    jl1Var.b();
                    int i6 = jl1Var.e;
                    while (true) {
                        i5 = jl1Var.e;
                        iArr = null;
                        if (i5 >= jl1Var.c) {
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
                        jl1Var.e = i5 + 1;
                    }
                    c6 = jl1.c(cArr, strArr, i6, i5 - i6);
                } else {
                    c5 = 0;
                    iArr = null;
                    jl1Var.b();
                    int i7 = jl1Var.e;
                    while (true) {
                        i3 = jl1Var.e;
                        if (i3 >= jl1Var.c || (c7 = cArr[i3]) < '0' || c7 > '9') {
                            break;
                        }
                        jl1Var.e = i3 + 1;
                    }
                    c6 = jl1.c(cArr, strArr, i7, i3 - i7);
                }
                if (c6.length() == 0) {
                    b("numeric reference with no numerals");
                    jl1Var.e = jl1Var.g;
                    return iArr;
                }
                if (!jl1Var.k(";")) {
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
            jl1Var.b();
            int i8 = jl1Var.e;
            while (true) {
                int i9 = jl1Var.e;
                if (i9 >= jl1Var.c || (((c4 = cArr[i9]) < 'A' || c4 > 'Z') && ((c4 < 'a' || c4 > 'z') && !Character.isLetter(c4)))) {
                    break;
                }
                jl1Var.e++;
            }
            while (true) {
                i = jl1Var.e;
                if (i >= jl1Var.c || (c3 = cArr[i]) < '0' || c3 > '9') {
                    break;
                }
                jl1Var.e = i + 1;
            }
            String c9 = jl1.c(cArr, strArr, i8, i - i8);
            boolean m = jl1Var.m(';');
            Map map = uo2.a;
            if (!map.containsKey(c9) || !m) {
                jl1Var.e = jl1Var.g;
                if (!m) {
                    return null;
                }
                b("invalid named referenece '" + c9 + "'");
                return null;
            }
            if (z && (jl1Var.o() || ((!jl1Var.j() && (c2 = cArr[jl1Var.e]) >= '0' && c2 <= '9') || jl1Var.n('=', '-', '_')))) {
                jl1Var.e = jl1Var.g;
                return null;
            }
            if (!jl1Var.k(";")) {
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
            of6.i("Unexpected characters returned for ".concat(c9));
            return null;
        }
        return null;
    }

    public final vzb d(boolean z) {
        vzb vzbVar;
        if (z) {
            vzbVar = this.j;
            vzbVar.s();
        } else {
            vzbVar = this.k;
            vzbVar.s();
        }
        this.i = vzbVar;
        return vzbVar;
    }

    public final void e() {
        fy5.t(this.h);
    }

    public final void f(char c) {
        h(String.valueOf(c));
    }

    public final void g(fy5 fy5Var) {
        if (this.e) {
            of6.i("There is an unread token pending!");
            return;
        }
        this.d = fy5Var;
        this.e = true;
        int i = fy5Var.b;
        if (i == 2) {
            this.o = ((uzb) fy5Var).e;
            return;
        }
        if (i != 3 || ((tzb) fy5Var).m == null) {
            return;
        }
        e38 e38Var = this.b;
        if (e38Var.size() < 0) {
            jl1 jl1Var = this.a;
            int i2 = jl1Var.f + jl1Var.e;
            km5 km5Var = new km5();
            km5Var.b = i2;
            km5Var.c = "Attributes incorrectly present on end tag";
            e38Var.add(km5Var);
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
        vzb vzbVar = this.i;
        if (vzbVar.g != null) {
            vzbVar.A();
        }
        g(this.i);
    }

    public final void l(q2c q2cVar) {
        e38 e38Var = this.b;
        if (e38Var.size() < 0) {
            jl1 jl1Var = this.a;
            e38Var.add(new km5(jl1Var.f + jl1Var.e, "Unexpectedly reached end of file (EOF) in input state [%s]", new Object[]{q2cVar}));
        }
    }

    public final void m(q2c q2cVar) {
        e38 e38Var = this.b;
        if (e38Var.size() < 0) {
            jl1 jl1Var = this.a;
            e38Var.add(new km5(jl1Var.f + jl1Var.e, "Unexpected character '%s' in input state [%s]", new Object[]{Character.valueOf(jl1Var.i()), q2cVar}));
        }
    }

    public final boolean n() {
        return this.o != null && this.i.z().equalsIgnoreCase(this.o);
    }
}
