// default package

import java.util.Arrays;
import java.util.Map;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class swb {
    public static final char[] r;
    public static final int[] s = {8364, ep7.M1, 8218, 402, 8222, 8230, 8224, 8225, 710, 8240, ep7.W5, 8249, ep7.I5, ep7.W1, 381, ep7.Y1, ep7.Z1, 8216, 8217, 8220, 8221, 8226, 8211, 8212, 732, 8482, ep7.X5, 8250, ep7.J5, ep7.m2, 382, 376};
    public final kk1 a;
    public final c08 b;
    public jv5 d;
    public nwb i;
    public final mwb j;
    public final lwb k;
    public final hwb l;
    public final jwb m;
    public final iwb n;
    public String o;
    public final int[] p;
    public final int[] q;
    public izb c = izb.a;
    public boolean e = false;
    public String f = null;
    public final StringBuilder g = new StringBuilder(1024);
    public final StringBuilder h = new StringBuilder(1024);

    static {
        char[] cArr = {'\t', '\n', '\r', '\f', ' ', '<', '&'};
        r = cArr;
        Arrays.sort(cArr);
    }

    public swb(kk1 kk1Var, c08 c08Var) {
        mwb mwbVar = new mwb(2);
        mwbVar.m = new fy();
        this.j = mwbVar;
        this.k = new lwb(3);
        this.l = new hwb(5, (byte) 2);
        this.m = new jwb();
        this.n = new iwb();
        this.p = new int[1];
        this.q = new int[2];
        this.a = kk1Var;
        this.b = c08Var;
    }

    public final void a(izb izbVar) {
        this.a.a();
        this.c = izbVar;
    }

    public final void b(String str) {
        c08 c08Var = this.b;
        if (c08Var.size() < 0) {
            kk1 kk1Var = this.a;
            c08Var.add(new oj5(kk1Var.f + kk1Var.e, "Invalid character reference: %s", new Object[]{str}));
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:9:0x002d, code lost:
    
        if (java.util.Arrays.binarySearch(swb.r, r3[r1.e]) >= 0) goto L11;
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
        kk1 kk1Var = this.a;
        String[] strArr = kk1Var.h;
        char[] cArr = kk1Var.a;
        if (!kk1Var.j() && (ch == null || ch.charValue() != kk1Var.i())) {
            kk1Var.b();
            if (!kk1Var.j()) {
            }
            kk1Var.g = kk1Var.e;
            boolean k = kk1Var.k("#");
            int[] iArr2 = this.p;
            if (k) {
                boolean l = kk1Var.l("X");
                if (l) {
                    kk1Var.b();
                    int i6 = kk1Var.e;
                    while (true) {
                        i5 = kk1Var.e;
                        iArr = null;
                        if (i5 >= kk1Var.c) {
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
                        kk1Var.e = i5 + 1;
                    }
                    c6 = kk1.c(cArr, strArr, i6, i5 - i6);
                } else {
                    c5 = 0;
                    iArr = null;
                    kk1Var.b();
                    int i7 = kk1Var.e;
                    while (true) {
                        i3 = kk1Var.e;
                        if (i3 >= kk1Var.c || (c7 = cArr[i3]) < '0' || c7 > '9') {
                            break;
                        }
                        kk1Var.e = i3 + 1;
                    }
                    c6 = kk1.c(cArr, strArr, i7, i3 - i7);
                }
                if (c6.length() == 0) {
                    b("numeric reference with no numerals");
                    kk1Var.e = kk1Var.g;
                    return iArr;
                }
                if (!kk1Var.k(";")) {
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
            kk1Var.b();
            int i8 = kk1Var.e;
            while (true) {
                int i9 = kk1Var.e;
                if (i9 >= kk1Var.c || (((c4 = cArr[i9]) < 'A' || c4 > 'Z') && ((c4 < 'a' || c4 > 'z') && !Character.isLetter(c4)))) {
                    break;
                }
                kk1Var.e++;
            }
            while (true) {
                i = kk1Var.e;
                if (i >= kk1Var.c || (c3 = cArr[i]) < '0' || c3 > '9') {
                    break;
                }
                kk1Var.e = i + 1;
            }
            String c9 = kk1.c(cArr, strArr, i8, i - i8);
            boolean m = kk1Var.m(';');
            Map map = on2.a;
            if (!map.containsKey(c9) || !m) {
                kk1Var.e = kk1Var.g;
                if (!m) {
                    return null;
                }
                b("invalid named referenece '" + c9 + "'");
                return null;
            }
            if (z && (kk1Var.o() || ((!kk1Var.j() && (c2 = cArr[kk1Var.e]) >= '0' && c2 <= '9') || kk1Var.n('=', '-', '_')))) {
                kk1Var.e = kk1Var.g;
                return null;
            }
            if (!kk1Var.k(";")) {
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
            kr5.i("Unexpected characters returned for ".concat(c9));
            return null;
        }
        return null;
    }

    public final nwb d(boolean z) {
        nwb nwbVar;
        if (z) {
            nwbVar = this.j;
            nwbVar.s();
        } else {
            nwbVar = this.k;
            nwbVar.s();
        }
        this.i = nwbVar;
        return nwbVar;
    }

    public final void e() {
        jv5.t(this.h);
    }

    public final void f(char c) {
        h(String.valueOf(c));
    }

    public final void g(jv5 jv5Var) {
        if (this.e) {
            kr5.i("There is an unread token pending!");
            return;
        }
        this.d = jv5Var;
        this.e = true;
        int i = jv5Var.b;
        if (i == 2) {
            this.o = ((mwb) jv5Var).e;
            return;
        }
        if (i != 3 || ((lwb) jv5Var).m == null) {
            return;
        }
        c08 c08Var = this.b;
        if (c08Var.size() < 0) {
            kk1 kk1Var = this.a;
            int i2 = kk1Var.f + kk1Var.e;
            oj5 oj5Var = new oj5();
            oj5Var.b = i2;
            oj5Var.c = "Attributes incorrectly present on end tag";
            c08Var.add(oj5Var);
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
        nwb nwbVar = this.i;
        if (nwbVar.g != null) {
            nwbVar.A();
        }
        g(this.i);
    }

    public final void l(izb izbVar) {
        c08 c08Var = this.b;
        if (c08Var.size() < 0) {
            kk1 kk1Var = this.a;
            c08Var.add(new oj5(kk1Var.f + kk1Var.e, "Unexpectedly reached end of file (EOF) in input state [%s]", new Object[]{izbVar}));
        }
    }

    public final void m(izb izbVar) {
        c08 c08Var = this.b;
        if (c08Var.size() < 0) {
            kk1 kk1Var = this.a;
            c08Var.add(new oj5(kk1Var.f + kk1Var.e, "Unexpected character '%s' in input state [%s]", new Object[]{Character.valueOf(kk1Var.i()), izbVar}));
        }
    }

    public final boolean n() {
        return this.o != null && this.i.z().equalsIgnoreCase(this.o);
    }
}
