// default package

import java.util.Arrays;
import java.util.Map;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class gse {
    public static final char[] r;
    public static final int[] s = {8364, ex7.M1, 8218, 402, 8222, 8230, 8224, 8225, 710, 8240, ex7.W5, 8249, ex7.I5, ex7.W1, 381, ex7.Y1, ex7.Z1, 8216, 8217, 8220, 8221, 8226, 8211, 8212, 732, 8482, ex7.X5, 8250, ex7.J5, ex7.m2, 382, 376};
    public final yl1 a;
    public final s88 b;
    public k16 d;
    public bse i;
    public final ase j;
    public final zre k;
    public final vre l;
    public final xre m;
    public final wre n;
    public String o;
    public final int[] p;
    public final int[] q;
    public wue c = wue.a;
    public boolean e = false;
    public String f = null;
    public final StringBuilder g = new StringBuilder(1024);
    public final StringBuilder h = new StringBuilder(1024);

    static {
        char[] cArr = {'\t', '\n', '\r', '\f', ' ', '<', '&'};
        r = cArr;
        Arrays.sort(cArr);
    }

    public gse(yl1 yl1Var, s88 s88Var) {
        ase aseVar = new ase(2);
        aseVar.m = new f00();
        this.j = aseVar;
        this.k = new zre(3);
        this.l = new vre(5, (byte) 2);
        this.m = new xre();
        this.n = new wre();
        this.p = new int[1];
        this.q = new int[2];
        this.a = yl1Var;
        this.b = s88Var;
    }

    public final void a(wue wueVar) {
        this.a.a();
        this.c = wueVar;
    }

    public final void b(String str) {
        s88 s88Var = this.b;
        if (s88Var.size() < 0) {
            yl1 yl1Var = this.a;
            s88Var.add(new ep5(yl1Var.f + yl1Var.e, "Invalid character reference: %s", new Object[]{str}));
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:9:0x002d, code lost:
    
        if (java.util.Arrays.binarySearch(gse.r, r3[r1.e]) >= 0) goto L11;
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
        yl1 yl1Var = this.a;
        String[] strArr = yl1Var.h;
        char[] cArr = yl1Var.a;
        if (!yl1Var.j() && (ch == null || ch.charValue() != yl1Var.i())) {
            yl1Var.b();
            if (!yl1Var.j()) {
            }
            yl1Var.g = yl1Var.e;
            boolean k = yl1Var.k("#");
            int[] iArr2 = this.p;
            if (k) {
                boolean l = yl1Var.l("X");
                if (l) {
                    yl1Var.b();
                    int i6 = yl1Var.e;
                    while (true) {
                        i5 = yl1Var.e;
                        iArr = null;
                        if (i5 >= yl1Var.c) {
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
                        yl1Var.e = i5 + 1;
                    }
                    c6 = yl1.c(cArr, strArr, i6, i5 - i6);
                } else {
                    c5 = 0;
                    iArr = null;
                    yl1Var.b();
                    int i7 = yl1Var.e;
                    while (true) {
                        i3 = yl1Var.e;
                        if (i3 >= yl1Var.c || (c7 = cArr[i3]) < '0' || c7 > '9') {
                            break;
                        }
                        yl1Var.e = i3 + 1;
                    }
                    c6 = yl1.c(cArr, strArr, i7, i3 - i7);
                }
                if (c6.length() == 0) {
                    b("numeric reference with no numerals");
                    yl1Var.e = yl1Var.g;
                    return iArr;
                }
                if (!yl1Var.k(";")) {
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
            yl1Var.b();
            int i8 = yl1Var.e;
            while (true) {
                int i9 = yl1Var.e;
                if (i9 >= yl1Var.c || (((c4 = cArr[i9]) < 'A' || c4 > 'Z') && ((c4 < 'a' || c4 > 'z') && !Character.isLetter(c4)))) {
                    break;
                }
                yl1Var.e++;
            }
            while (true) {
                i = yl1Var.e;
                if (i >= yl1Var.c || (c3 = cArr[i]) < '0' || c3 > '9') {
                    break;
                }
                yl1Var.e = i + 1;
            }
            String c9 = yl1.c(cArr, strArr, i8, i - i8);
            boolean m = yl1Var.m(';');
            Map map = bp2.a;
            if (!map.containsKey(c9) || !m) {
                yl1Var.e = yl1Var.g;
                if (!m) {
                    return null;
                }
                b("invalid named referenece '" + c9 + "'");
                return null;
            }
            if (z && (yl1Var.o() || ((!yl1Var.j() && (c2 = cArr[yl1Var.e]) >= '0' && c2 <= '9') || yl1Var.n('=', '-', '_')))) {
                yl1Var.e = yl1Var.g;
                return null;
            }
            if (!yl1Var.k(";")) {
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
            ej6.j("Unexpected characters returned for ".concat(c9));
            return null;
        }
        return null;
    }

    public final bse d(boolean z) {
        bse bseVar;
        if (z) {
            bseVar = this.j;
            bseVar.s();
        } else {
            bseVar = this.k;
            bseVar.s();
        }
        this.i = bseVar;
        return bseVar;
    }

    public final void e() {
        k16.t(this.h);
    }

    public final void f(char c) {
        h(String.valueOf(c));
    }

    public final void g(k16 k16Var) {
        if (this.e) {
            ej6.j("There is an unread token pending!");
            return;
        }
        this.d = k16Var;
        this.e = true;
        int i = k16Var.b;
        if (i == 2) {
            this.o = ((ase) k16Var).e;
            return;
        }
        if (i != 3 || ((zre) k16Var).m == null) {
            return;
        }
        s88 s88Var = this.b;
        if (s88Var.size() < 0) {
            yl1 yl1Var = this.a;
            int i2 = yl1Var.f + yl1Var.e;
            ep5 ep5Var = new ep5();
            ep5Var.b = i2;
            ep5Var.c = "Attributes incorrectly present on end tag";
            s88Var.add(ep5Var);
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
        bse bseVar = this.i;
        if (bseVar.g != null) {
            bseVar.A();
        }
        g(this.i);
    }

    public final void l(wue wueVar) {
        s88 s88Var = this.b;
        if (s88Var.size() < 0) {
            yl1 yl1Var = this.a;
            s88Var.add(new ep5(yl1Var.f + yl1Var.e, "Unexpectedly reached end of file (EOF) in input state [%s]", new Object[]{wueVar}));
        }
    }

    public final void m(wue wueVar) {
        s88 s88Var = this.b;
        if (s88Var.size() < 0) {
            yl1 yl1Var = this.a;
            s88Var.add(new ep5(yl1Var.f + yl1Var.e, "Unexpected character '%s' in input state [%s]", new Object[]{Character.valueOf(yl1Var.i()), wueVar}));
        }
    }

    public final boolean n() {
        return this.o != null && this.i.z().equalsIgnoreCase(this.o);
    }
}
