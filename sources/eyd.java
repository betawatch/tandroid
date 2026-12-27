// default package

import java.util.Arrays;
import java.util.Map;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class eyd {
    public static final char[] r;
    public static final int[] s = {8364, e38.M1, 8218, 402, 8222, 8230, 8224, 8225, 710, 8240, e38.W5, 8249, e38.I5, e38.W1, 381, e38.Y1, e38.Z1, 8216, 8217, 8220, 8221, 8226, 8211, 8212, 732, 8482, e38.X5, 8250, e38.J5, e38.m2, 382, 376};
    public final in1 a;
    public final ue8 b;
    public b76 d;
    public zxd i;
    public final yxd j;
    public final xxd k;
    public final txd l;
    public final vxd m;
    public final uxd n;
    public String o;
    public final int[] p;
    public final int[] q;
    public u0e c = u0e.a;
    public boolean e = false;
    public String f = null;
    public final StringBuilder g = new StringBuilder(1024);
    public final StringBuilder h = new StringBuilder(1024);

    static {
        char[] cArr = {'\t', '\n', '\r', '\f', ' ', '<', '&'};
        r = cArr;
        Arrays.sort(cArr);
    }

    public eyd(in1 in1Var, ue8 ue8Var) {
        yxd yxdVar = new yxd(2);
        yxdVar.m = new u00();
        this.j = yxdVar;
        this.k = new xxd(3);
        this.l = new txd(5, (byte) 2);
        this.m = new vxd();
        this.n = new uxd();
        this.p = new int[1];
        this.q = new int[2];
        this.a = in1Var;
        this.b = ue8Var;
    }

    public final void a(u0e u0eVar) {
        this.a.a();
        this.c = u0eVar;
    }

    public final void b(String str) {
        ue8 ue8Var = this.b;
        if (ue8Var.size() < 0) {
            in1 in1Var = this.a;
            ue8Var.add(new ru5(in1Var.f + in1Var.e, "Invalid character reference: %s", new Object[]{str}));
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:9:0x002d, code lost:
    
        if (java.util.Arrays.binarySearch(eyd.r, r3[r1.e]) >= 0) goto L11;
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
        in1 in1Var = this.a;
        String[] strArr = in1Var.h;
        char[] cArr = in1Var.a;
        if (!in1Var.j() && (ch == null || ch.charValue() != in1Var.i())) {
            in1Var.b();
            if (!in1Var.j()) {
            }
            in1Var.g = in1Var.e;
            boolean k = in1Var.k("#");
            int[] iArr2 = this.p;
            if (k) {
                boolean l = in1Var.l("X");
                if (l) {
                    in1Var.b();
                    int i6 = in1Var.e;
                    while (true) {
                        i5 = in1Var.e;
                        iArr = null;
                        if (i5 >= in1Var.c) {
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
                        in1Var.e = i5 + 1;
                    }
                    c6 = in1.c(cArr, strArr, i6, i5 - i6);
                } else {
                    c5 = 0;
                    iArr = null;
                    in1Var.b();
                    int i7 = in1Var.e;
                    while (true) {
                        i3 = in1Var.e;
                        if (i3 >= in1Var.c || (c7 = cArr[i3]) < '0' || c7 > '9') {
                            break;
                        }
                        in1Var.e = i3 + 1;
                    }
                    c6 = in1.c(cArr, strArr, i7, i3 - i7);
                }
                if (c6.length() == 0) {
                    b("numeric reference with no numerals");
                    in1Var.e = in1Var.g;
                    return iArr;
                }
                if (!in1Var.k(";")) {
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
            in1Var.b();
            int i8 = in1Var.e;
            while (true) {
                int i9 = in1Var.e;
                if (i9 >= in1Var.c || (((c4 = cArr[i9]) < 'A' || c4 > 'Z') && ((c4 < 'a' || c4 > 'z') && !Character.isLetter(c4)))) {
                    break;
                }
                in1Var.e++;
            }
            while (true) {
                i = in1Var.e;
                if (i >= in1Var.c || (c3 = cArr[i]) < '0' || c3 > '9') {
                    break;
                }
                in1Var.e = i + 1;
            }
            String c9 = in1.c(cArr, strArr, i8, i - i8);
            boolean m = in1Var.m(';');
            Map map = pr2.a;
            if (!map.containsKey(c9) || !m) {
                in1Var.e = in1Var.g;
                if (!m) {
                    return null;
                }
                b("invalid named referenece '" + c9 + "'");
                return null;
            }
            if (z && (in1Var.o() || ((!in1Var.j() && (c2 = cArr[in1Var.e]) >= '0' && c2 <= '9') || in1Var.n('=', '-', '_')))) {
                in1Var.e = in1Var.g;
                return null;
            }
            if (!in1Var.k(";")) {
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
            po6.j("Unexpected characters returned for ".concat(c9));
            return null;
        }
        return null;
    }

    public final zxd d(boolean z) {
        zxd zxdVar;
        if (z) {
            zxdVar = this.j;
            zxdVar.s();
        } else {
            zxdVar = this.k;
            zxdVar.s();
        }
        this.i = zxdVar;
        return zxdVar;
    }

    public final void e() {
        b76.t(this.h);
    }

    public final void f(char c) {
        h(String.valueOf(c));
    }

    public final void g(b76 b76Var) {
        if (this.e) {
            po6.j("There is an unread token pending!");
            return;
        }
        this.d = b76Var;
        this.e = true;
        int i = b76Var.b;
        if (i == 2) {
            this.o = ((yxd) b76Var).e;
            return;
        }
        if (i != 3 || ((xxd) b76Var).m == null) {
            return;
        }
        ue8 ue8Var = this.b;
        if (ue8Var.size() < 0) {
            in1 in1Var = this.a;
            int i2 = in1Var.f + in1Var.e;
            ru5 ru5Var = new ru5();
            ru5Var.b = i2;
            ru5Var.c = "Attributes incorrectly present on end tag";
            ue8Var.add(ru5Var);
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
        zxd zxdVar = this.i;
        if (zxdVar.g != null) {
            zxdVar.A();
        }
        g(this.i);
    }

    public final void l(u0e u0eVar) {
        ue8 ue8Var = this.b;
        if (ue8Var.size() < 0) {
            in1 in1Var = this.a;
            ue8Var.add(new ru5(in1Var.f + in1Var.e, "Unexpectedly reached end of file (EOF) in input state [%s]", new Object[]{u0eVar}));
        }
    }

    public final void m(u0e u0eVar) {
        ue8 ue8Var = this.b;
        if (ue8Var.size() < 0) {
            in1 in1Var = this.a;
            ue8Var.add(new ru5(in1Var.f + in1Var.e, "Unexpected character '%s' in input state [%s]", new Object[]{Character.valueOf(in1Var.i()), u0eVar}));
        }
    }

    public final boolean n() {
        return this.o != null && this.i.z().equalsIgnoreCase(this.o);
    }
}
