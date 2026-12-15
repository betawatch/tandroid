// default package

import java.util.Arrays;
import java.util.Map;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class o4c {
    public static final char[] r;
    public static final int[] s = {8364, uv7.M1, 8218, 402, 8222, 8230, 8224, 8225, 710, 8240, uv7.W5, 8249, uv7.I5, uv7.W1, 381, uv7.Y1, uv7.Z1, 8216, 8217, 8220, 8221, 8226, 8211, 8212, 732, 8482, uv7.X5, 8250, uv7.J5, uv7.m2, 382, 376};
    public final ul1 a;
    public final w68 b;
    public y06 d;
    public i4c i;
    public final h4c j;
    public final g4c k;
    public final c4c l;
    public final e4c m;
    public final d4c n;
    public String o;
    public final int[] p;
    public final int[] q;
    public e7c c = e7c.a;
    public boolean e = false;
    public String f = null;
    public final StringBuilder g = new StringBuilder(1024);
    public final StringBuilder h = new StringBuilder(1024);

    static {
        char[] cArr = {'\t', '\n', '\r', '\f', ' ', '<', '&'};
        r = cArr;
        Arrays.sort(cArr);
    }

    public o4c(ul1 ul1Var, w68 w68Var) {
        h4c h4cVar = new h4c(2);
        h4cVar.m = new pz();
        this.j = h4cVar;
        this.k = new g4c(3);
        this.l = new c4c(5, (byte) 2);
        this.m = new e4c();
        this.n = new d4c();
        this.p = new int[1];
        this.q = new int[2];
        this.a = ul1Var;
        this.b = w68Var;
    }

    public final void a(e7c e7cVar) {
        this.a.a();
        this.c = e7cVar;
    }

    public final void b(String str) {
        w68 w68Var = this.b;
        if (w68Var.size() < 0) {
            ul1 ul1Var = this.a;
            w68Var.add(new bp5(ul1Var.f + ul1Var.e, "Invalid character reference: %s", new Object[]{str}));
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:9:0x002d, code lost:
    
        if (java.util.Arrays.binarySearch(o4c.r, r3[r1.e]) >= 0) goto L11;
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
            Map map = qp2.a;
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
            ji6.j("Unexpected characters returned for ".concat(c9));
            return null;
        }
        return null;
    }

    public final i4c d(boolean z) {
        i4c i4cVar;
        if (z) {
            i4cVar = this.j;
            i4cVar.s();
        } else {
            i4cVar = this.k;
            i4cVar.s();
        }
        this.i = i4cVar;
        return i4cVar;
    }

    public final void e() {
        y06.t(this.h);
    }

    public final void f(char c) {
        h(String.valueOf(c));
    }

    public final void g(y06 y06Var) {
        if (this.e) {
            ji6.j("There is an unread token pending!");
            return;
        }
        this.d = y06Var;
        this.e = true;
        int i = y06Var.b;
        if (i == 2) {
            this.o = ((h4c) y06Var).e;
            return;
        }
        if (i != 3 || ((g4c) y06Var).m == null) {
            return;
        }
        w68 w68Var = this.b;
        if (w68Var.size() < 0) {
            ul1 ul1Var = this.a;
            int i2 = ul1Var.f + ul1Var.e;
            bp5 bp5Var = new bp5();
            bp5Var.b = i2;
            bp5Var.c = "Attributes incorrectly present on end tag";
            w68Var.add(bp5Var);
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
        i4c i4cVar = this.i;
        if (i4cVar.g != null) {
            i4cVar.A();
        }
        g(this.i);
    }

    public final void l(e7c e7cVar) {
        w68 w68Var = this.b;
        if (w68Var.size() < 0) {
            ul1 ul1Var = this.a;
            w68Var.add(new bp5(ul1Var.f + ul1Var.e, "Unexpectedly reached end of file (EOF) in input state [%s]", new Object[]{e7cVar}));
        }
    }

    public final void m(e7c e7cVar) {
        w68 w68Var = this.b;
        if (w68Var.size() < 0) {
            ul1 ul1Var = this.a;
            w68Var.add(new bp5(ul1Var.f + ul1Var.e, "Unexpected character '%s' in input state [%s]", new Object[]{Character.valueOf(ul1Var.i()), e7cVar}));
        }
    }

    public final boolean n() {
        return this.o != null && this.i.z().equalsIgnoreCase(this.o);
    }
}
