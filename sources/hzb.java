// default package

import java.util.Arrays;
import java.util.Map;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes.dex */
public final class hzb {
    public static final char[] r;
    public static final int[] s = {8364, or7.M1, 8218, 402, 8222, 8230, 8224, 8225, 710, 8240, or7.W5, 8249, or7.I5, or7.W1, 381, or7.Y1, or7.Z1, 8216, 8217, 8220, 8221, 8226, 8211, 8212, 732, 8482, or7.X5, 8250, or7.J5, or7.m2, 382, 376};
    public final wk1 a;
    public final o28 b;
    public kx5 d;
    public czb i;
    public final bzb j;
    public final azb k;
    public final wyb l;
    public final yyb m;
    public final xyb n;
    public String o;
    public final int[] p;
    public final int[] q;
    public x1c c = x1c.a;
    public boolean e = false;
    public String f = null;
    public final StringBuilder g = new StringBuilder(1024);
    public final StringBuilder h = new StringBuilder(1024);

    static {
        char[] cArr = {'\t', '\n', '\r', '\f', ' ', '<', '&'};
        r = cArr;
        Arrays.sort(cArr);
    }

    public hzb(wk1 wk1Var, o28 o28Var) {
        bzb bzbVar = new bzb(2);
        bzbVar.m = new ry();
        this.j = bzbVar;
        this.k = new azb(3);
        this.l = new wyb(5, (byte) 2);
        this.m = new yyb();
        this.n = new xyb();
        this.p = new int[1];
        this.q = new int[2];
        this.a = wk1Var;
        this.b = o28Var;
    }

    public final void a(x1c x1cVar) {
        this.a.a();
        this.c = x1cVar;
    }

    public final void b(String str) {
        o28 o28Var = this.b;
        if (o28Var.size() < 0) {
            wk1 wk1Var = this.a;
            o28Var.add(new pl5(wk1Var.f + wk1Var.e, "Invalid character reference: %s", new Object[]{str}));
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:9:0x002d, code lost:
    
        if (java.util.Arrays.binarySearch(hzb.r, r3[r1.e]) >= 0) goto L11;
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
        wk1 wk1Var = this.a;
        String[] strArr = wk1Var.h;
        char[] cArr = wk1Var.a;
        if (!wk1Var.j() && (ch == null || ch.charValue() != wk1Var.i())) {
            wk1Var.b();
            if (!wk1Var.j()) {
            }
            wk1Var.g = wk1Var.e;
            boolean k = wk1Var.k("#");
            int[] iArr2 = this.p;
            if (k) {
                boolean l = wk1Var.l("X");
                if (l) {
                    wk1Var.b();
                    int i6 = wk1Var.e;
                    while (true) {
                        i5 = wk1Var.e;
                        iArr = null;
                        if (i5 >= wk1Var.c) {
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
                        wk1Var.e = i5 + 1;
                    }
                    c6 = wk1.c(cArr, strArr, i6, i5 - i6);
                } else {
                    c5 = 0;
                    iArr = null;
                    wk1Var.b();
                    int i7 = wk1Var.e;
                    while (true) {
                        i3 = wk1Var.e;
                        if (i3 >= wk1Var.c || (c7 = cArr[i3]) < '0' || c7 > '9') {
                            break;
                        }
                        wk1Var.e = i3 + 1;
                    }
                    c6 = wk1.c(cArr, strArr, i7, i3 - i7);
                }
                if (c6.length() == 0) {
                    b("numeric reference with no numerals");
                    wk1Var.e = wk1Var.g;
                    return iArr;
                }
                if (!wk1Var.k(";")) {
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
            wk1Var.b();
            int i8 = wk1Var.e;
            while (true) {
                int i9 = wk1Var.e;
                if (i9 >= wk1Var.c || (((c4 = cArr[i9]) < 'A' || c4 > 'Z') && ((c4 < 'a' || c4 > 'z') && !Character.isLetter(c4)))) {
                    break;
                }
                wk1Var.e++;
            }
            while (true) {
                i = wk1Var.e;
                if (i >= wk1Var.c || (c3 = cArr[i]) < '0' || c3 > '9') {
                    break;
                }
                wk1Var.e = i + 1;
            }
            String c9 = wk1.c(cArr, strArr, i8, i - i8);
            boolean m = wk1Var.m(';');
            Map map = ho2.a;
            if (!map.containsKey(c9) || !m) {
                wk1Var.e = wk1Var.g;
                if (!m) {
                    return null;
                }
                b("invalid named referenece '" + c9 + "'");
                return null;
            }
            if (z && (wk1Var.o() || ((!wk1Var.j() && (c2 = cArr[wk1Var.e]) >= '0' && c2 <= '9') || wk1Var.n('=', '-', '_')))) {
                wk1Var.e = wk1Var.g;
                return null;
            }
            if (!wk1Var.k(";")) {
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
            te6.i("Unexpected characters returned for ".concat(c9));
            return null;
        }
        return null;
    }

    public final czb d(boolean z) {
        czb czbVar;
        if (z) {
            czbVar = this.j;
            czbVar.s();
        } else {
            czbVar = this.k;
            czbVar.s();
        }
        this.i = czbVar;
        return czbVar;
    }

    public final void e() {
        kx5.t(this.h);
    }

    public final void f(char c) {
        h(String.valueOf(c));
    }

    public final void g(kx5 kx5Var) {
        if (this.e) {
            te6.i("There is an unread token pending!");
            return;
        }
        this.d = kx5Var;
        this.e = true;
        int i = kx5Var.b;
        if (i == 2) {
            this.o = ((bzb) kx5Var).e;
            return;
        }
        if (i != 3 || ((azb) kx5Var).m == null) {
            return;
        }
        o28 o28Var = this.b;
        if (o28Var.size() < 0) {
            wk1 wk1Var = this.a;
            int i2 = wk1Var.f + wk1Var.e;
            pl5 pl5Var = new pl5();
            pl5Var.b = i2;
            pl5Var.c = "Attributes incorrectly present on end tag";
            o28Var.add(pl5Var);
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
        czb czbVar = this.i;
        if (czbVar.g != null) {
            czbVar.A();
        }
        g(this.i);
    }

    public final void l(x1c x1cVar) {
        o28 o28Var = this.b;
        if (o28Var.size() < 0) {
            wk1 wk1Var = this.a;
            o28Var.add(new pl5(wk1Var.f + wk1Var.e, "Unexpectedly reached end of file (EOF) in input state [%s]", new Object[]{x1cVar}));
        }
    }

    public final void m(x1c x1cVar) {
        o28 o28Var = this.b;
        if (o28Var.size() < 0) {
            wk1 wk1Var = this.a;
            o28Var.add(new pl5(wk1Var.f + wk1Var.e, "Unexpected character '%s' in input state [%s]", new Object[]{Character.valueOf(wk1Var.i()), x1cVar}));
        }
    }

    public final boolean n() {
        return this.o != null && this.i.z().equalsIgnoreCase(this.o);
    }
}
