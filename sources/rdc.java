// default package

import java.util.Arrays;
import java.util.Map;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class rdc {
    public static final char[] r;
    public static final int[] s = {8364, v28.M1, 8218, 402, 8222, 8230, 8224, 8225, 710, 8240, v28.W5, 8249, v28.I5, v28.W1, 381, v28.Y1, v28.Z1, 8216, 8217, 8220, 8221, 8226, 8211, 8212, 732, 8482, v28.X5, 8250, v28.J5, v28.m2, 382, 376};
    public final mn1 a;
    public final zd8 b;
    public g76 d;
    public mdc i;
    public final ldc j;
    public final kdc k;
    public final gdc l;
    public final idc m;
    public final hdc n;
    public String o;
    public final int[] p;
    public final int[] q;
    public hgc c = hgc.a;
    public boolean e = false;
    public String f = null;
    public final StringBuilder g = new StringBuilder(1024);
    public final StringBuilder h = new StringBuilder(1024);

    static {
        char[] cArr = {'\t', '\n', '\r', '\f', ' ', '<', '&'};
        r = cArr;
        Arrays.sort(cArr);
    }

    public rdc(mn1 mn1Var, zd8 zd8Var) {
        ldc ldcVar = new ldc(2);
        ldcVar.m = new w00();
        this.j = ldcVar;
        this.k = new kdc(3);
        this.l = new gdc(5, (byte) 2);
        this.m = new idc();
        this.n = new hdc();
        this.p = new int[1];
        this.q = new int[2];
        this.a = mn1Var;
        this.b = zd8Var;
    }

    public final void a(hgc hgcVar) {
        this.a.a();
        this.c = hgcVar;
    }

    public final void b(String str) {
        zd8 zd8Var = this.b;
        if (zd8Var.size() < 0) {
            mn1 mn1Var = this.a;
            zd8Var.add(new wu5(mn1Var.f + mn1Var.e, "Invalid character reference: %s", new Object[]{str}));
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:9:0x002d, code lost:
    
        if (java.util.Arrays.binarySearch(rdc.r, r3[r1.e]) >= 0) goto L11;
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
        mn1 mn1Var = this.a;
        String[] strArr = mn1Var.h;
        char[] cArr = mn1Var.a;
        if (!mn1Var.j() && (ch == null || ch.charValue() != mn1Var.i())) {
            mn1Var.b();
            if (!mn1Var.j()) {
            }
            mn1Var.g = mn1Var.e;
            boolean k = mn1Var.k("#");
            int[] iArr2 = this.p;
            if (k) {
                boolean l = mn1Var.l("X");
                if (l) {
                    mn1Var.b();
                    int i6 = mn1Var.e;
                    while (true) {
                        i5 = mn1Var.e;
                        iArr = null;
                        if (i5 >= mn1Var.c) {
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
                        mn1Var.e = i5 + 1;
                    }
                    c6 = mn1.c(cArr, strArr, i6, i5 - i6);
                } else {
                    c5 = 0;
                    iArr = null;
                    mn1Var.b();
                    int i7 = mn1Var.e;
                    while (true) {
                        i3 = mn1Var.e;
                        if (i3 >= mn1Var.c || (c7 = cArr[i3]) < '0' || c7 > '9') {
                            break;
                        }
                        mn1Var.e = i3 + 1;
                    }
                    c6 = mn1.c(cArr, strArr, i7, i3 - i7);
                }
                if (c6.length() == 0) {
                    b("numeric reference with no numerals");
                    mn1Var.e = mn1Var.g;
                    return iArr;
                }
                if (!mn1Var.k(";")) {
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
            mn1Var.b();
            int i8 = mn1Var.e;
            while (true) {
                int i9 = mn1Var.e;
                if (i9 >= mn1Var.c || (((c4 = cArr[i9]) < 'A' || c4 > 'Z') && ((c4 < 'a' || c4 > 'z') && !Character.isLetter(c4)))) {
                    break;
                }
                mn1Var.e++;
            }
            while (true) {
                i = mn1Var.e;
                if (i >= mn1Var.c || (c3 = cArr[i]) < '0' || c3 > '9') {
                    break;
                }
                mn1Var.e = i + 1;
            }
            String c9 = mn1.c(cArr, strArr, i8, i - i8);
            boolean m = mn1Var.m(';');
            Map map = vr2.a;
            if (!map.containsKey(c9) || !m) {
                mn1Var.e = mn1Var.g;
                if (!m) {
                    return null;
                }
                b("invalid named referenece '" + c9 + "'");
                return null;
            }
            if (z && (mn1Var.o() || ((!mn1Var.j() && (c2 = cArr[mn1Var.e]) >= '0' && c2 <= '9') || mn1Var.n('=', '-', '_')))) {
                mn1Var.e = mn1Var.g;
                return null;
            }
            if (!mn1Var.k(";")) {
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
            to6.k("Unexpected characters returned for ".concat(c9));
            return null;
        }
        return null;
    }

    public final mdc d(boolean z) {
        mdc mdcVar;
        if (z) {
            mdcVar = this.j;
            mdcVar.s();
        } else {
            mdcVar = this.k;
            mdcVar.s();
        }
        this.i = mdcVar;
        return mdcVar;
    }

    public final void e() {
        g76.t(this.h);
    }

    public final void f(char c) {
        h(String.valueOf(c));
    }

    public final void g(g76 g76Var) {
        if (this.e) {
            to6.k("There is an unread token pending!");
            return;
        }
        this.d = g76Var;
        this.e = true;
        int i = g76Var.b;
        if (i == 2) {
            this.o = ((ldc) g76Var).e;
            return;
        }
        if (i != 3 || ((kdc) g76Var).m == null) {
            return;
        }
        zd8 zd8Var = this.b;
        if (zd8Var.size() < 0) {
            mn1 mn1Var = this.a;
            int i2 = mn1Var.f + mn1Var.e;
            wu5 wu5Var = new wu5();
            wu5Var.b = i2;
            wu5Var.c = "Attributes incorrectly present on end tag";
            zd8Var.add(wu5Var);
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
        mdc mdcVar = this.i;
        if (mdcVar.g != null) {
            mdcVar.A();
        }
        g(this.i);
    }

    public final void l(hgc hgcVar) {
        zd8 zd8Var = this.b;
        if (zd8Var.size() < 0) {
            mn1 mn1Var = this.a;
            zd8Var.add(new wu5(mn1Var.f + mn1Var.e, "Unexpectedly reached end of file (EOF) in input state [%s]", new Object[]{hgcVar}));
        }
    }

    public final void m(hgc hgcVar) {
        zd8 zd8Var = this.b;
        if (zd8Var.size() < 0) {
            mn1 mn1Var = this.a;
            zd8Var.add(new wu5(mn1Var.f + mn1Var.e, "Unexpected character '%s' in input state [%s]", new Object[]{Character.valueOf(mn1Var.i()), hgcVar}));
        }
    }

    public final boolean n() {
        return this.o != null && this.i.z().equalsIgnoreCase(this.o);
    }
}
