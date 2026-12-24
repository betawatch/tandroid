// default package

import java.util.Arrays;
import java.util.Map;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class bfc {
    public static final char[] r;
    public static final int[] s = {8364, j38.M1, 8218, 402, 8222, 8230, 8224, 8225, 710, 8240, j38.W5, 8249, j38.I5, j38.W1, 381, j38.Y1, j38.Z1, 8216, 8217, 8220, 8221, 8226, 8211, 8212, 732, 8482, j38.X5, 8250, j38.J5, j38.m2, 382, 376};
    public final on1 a;
    public final ze8 b;
    public j76 d;
    public wec i;
    public final vec j;
    public final uec k;
    public final qec l;
    public final sec m;
    public final rec n;
    public String o;
    public final int[] p;
    public final int[] q;
    public rhc c = rhc.a;
    public boolean e = false;
    public String f = null;
    public final StringBuilder g = new StringBuilder(1024);
    public final StringBuilder h = new StringBuilder(1024);

    static {
        char[] cArr = {'\t', '\n', '\r', '\f', ' ', '<', '&'};
        r = cArr;
        Arrays.sort(cArr);
    }

    public bfc(on1 on1Var, ze8 ze8Var) {
        vec vecVar = new vec(2);
        vecVar.m = new w00();
        this.j = vecVar;
        this.k = new uec(3);
        this.l = new qec(5, (byte) 2);
        this.m = new sec();
        this.n = new rec();
        this.p = new int[1];
        this.q = new int[2];
        this.a = on1Var;
        this.b = ze8Var;
    }

    public final void a(rhc rhcVar) {
        this.a.a();
        this.c = rhcVar;
    }

    public final void b(String str) {
        ze8 ze8Var = this.b;
        if (ze8Var.size() < 0) {
            on1 on1Var = this.a;
            ze8Var.add(new av5(on1Var.f + on1Var.e, "Invalid character reference: %s", new Object[]{str}));
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:9:0x002d, code lost:
    
        if (java.util.Arrays.binarySearch(bfc.r, r3[r1.e]) >= 0) goto L11;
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
        on1 on1Var = this.a;
        String[] strArr = on1Var.h;
        char[] cArr = on1Var.a;
        if (!on1Var.j() && (ch == null || ch.charValue() != on1Var.i())) {
            on1Var.b();
            if (!on1Var.j()) {
            }
            on1Var.g = on1Var.e;
            boolean k = on1Var.k("#");
            int[] iArr2 = this.p;
            if (k) {
                boolean l = on1Var.l("X");
                if (l) {
                    on1Var.b();
                    int i6 = on1Var.e;
                    while (true) {
                        i5 = on1Var.e;
                        iArr = null;
                        if (i5 >= on1Var.c) {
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
                        on1Var.e = i5 + 1;
                    }
                    c6 = on1.c(cArr, strArr, i6, i5 - i6);
                } else {
                    c5 = 0;
                    iArr = null;
                    on1Var.b();
                    int i7 = on1Var.e;
                    while (true) {
                        i3 = on1Var.e;
                        if (i3 >= on1Var.c || (c7 = cArr[i3]) < '0' || c7 > '9') {
                            break;
                        }
                        on1Var.e = i3 + 1;
                    }
                    c6 = on1.c(cArr, strArr, i7, i3 - i7);
                }
                if (c6.length() == 0) {
                    b("numeric reference with no numerals");
                    on1Var.e = on1Var.g;
                    return iArr;
                }
                if (!on1Var.k(";")) {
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
            on1Var.b();
            int i8 = on1Var.e;
            while (true) {
                int i9 = on1Var.e;
                if (i9 >= on1Var.c || (((c4 = cArr[i9]) < 'A' || c4 > 'Z') && ((c4 < 'a' || c4 > 'z') && !Character.isLetter(c4)))) {
                    break;
                }
                on1Var.e++;
            }
            while (true) {
                i = on1Var.e;
                if (i >= on1Var.c || (c3 = cArr[i]) < '0' || c3 > '9') {
                    break;
                }
                on1Var.e = i + 1;
            }
            String c9 = on1.c(cArr, strArr, i8, i - i8);
            boolean m = on1Var.m(';');
            Map map = xr2.a;
            if (!map.containsKey(c9) || !m) {
                on1Var.e = on1Var.g;
                if (!m) {
                    return null;
                }
                b("invalid named referenece '" + c9 + "'");
                return null;
            }
            if (z && (on1Var.o() || ((!on1Var.j() && (c2 = cArr[on1Var.e]) >= '0' && c2 <= '9') || on1Var.n('=', '-', '_')))) {
                on1Var.e = on1Var.g;
                return null;
            }
            if (!on1Var.k(";")) {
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
            wo6.j("Unexpected characters returned for ".concat(c9));
            return null;
        }
        return null;
    }

    public final wec d(boolean z) {
        wec wecVar;
        if (z) {
            wecVar = this.j;
            wecVar.s();
        } else {
            wecVar = this.k;
            wecVar.s();
        }
        this.i = wecVar;
        return wecVar;
    }

    public final void e() {
        j76.t(this.h);
    }

    public final void f(char c) {
        h(String.valueOf(c));
    }

    public final void g(j76 j76Var) {
        if (this.e) {
            wo6.j("There is an unread token pending!");
            return;
        }
        this.d = j76Var;
        this.e = true;
        int i = j76Var.b;
        if (i == 2) {
            this.o = ((vec) j76Var).e;
            return;
        }
        if (i != 3 || ((uec) j76Var).m == null) {
            return;
        }
        ze8 ze8Var = this.b;
        if (ze8Var.size() < 0) {
            on1 on1Var = this.a;
            int i2 = on1Var.f + on1Var.e;
            av5 av5Var = new av5();
            av5Var.b = i2;
            av5Var.c = "Attributes incorrectly present on end tag";
            ze8Var.add(av5Var);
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
        wec wecVar = this.i;
        if (wecVar.g != null) {
            wecVar.A();
        }
        g(this.i);
    }

    public final void l(rhc rhcVar) {
        ze8 ze8Var = this.b;
        if (ze8Var.size() < 0) {
            on1 on1Var = this.a;
            ze8Var.add(new av5(on1Var.f + on1Var.e, "Unexpectedly reached end of file (EOF) in input state [%s]", new Object[]{rhcVar}));
        }
    }

    public final void m(rhc rhcVar) {
        ze8 ze8Var = this.b;
        if (ze8Var.size() < 0) {
            on1 on1Var = this.a;
            ze8Var.add(new av5(on1Var.f + on1Var.e, "Unexpected character '%s' in input state [%s]", new Object[]{Character.valueOf(on1Var.i()), rhcVar}));
        }
    }

    public final boolean n() {
        return this.o != null && this.i.z().equalsIgnoreCase(this.o);
    }
}
