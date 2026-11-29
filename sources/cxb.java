// default package

import java.util.Arrays;
import java.util.Map;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class cxb {
    public static final char[] r;
    public static final int[] s = {8364, op7.M1, 8218, 402, 8222, 8230, 8224, 8225, 710, 8240, op7.W5, 8249, op7.I5, op7.W1, 381, op7.Y1, op7.Z1, 8216, 8217, 8220, 8221, 8226, 8211, 8212, 732, 8482, op7.X5, 8250, op7.J5, op7.m2, 382, 376};
    public final il1 a;
    public final o08 b;
    public ew5 d;
    public xwb i;
    public final wwb j;
    public final vwb k;
    public final rwb l;
    public final twb m;
    public final swb n;
    public String o;
    public final int[] p;
    public final int[] q;
    public szb c = szb.a;
    public boolean e = false;
    public String f = null;
    public final StringBuilder g = new StringBuilder(1024);
    public final StringBuilder h = new StringBuilder(1024);

    static {
        char[] cArr = {'\t', '\n', '\r', '\f', ' ', '<', '&'};
        r = cArr;
        Arrays.sort(cArr);
    }

    public cxb(il1 il1Var, o08 o08Var) {
        wwb wwbVar = new wwb(2);
        wwbVar.m = new fz();
        this.j = wwbVar;
        this.k = new vwb(3);
        this.l = new rwb(5, (byte) 2);
        this.m = new twb();
        this.n = new swb();
        this.p = new int[1];
        this.q = new int[2];
        this.a = il1Var;
        this.b = o08Var;
    }

    public final void a(szb szbVar) {
        this.a.a();
        this.c = szbVar;
    }

    public final void b(String str) {
        o08 o08Var = this.b;
        if (o08Var.size() < 0) {
            il1 il1Var = this.a;
            o08Var.add(new jk5(il1Var.f + il1Var.e, "Invalid character reference: %s", new Object[]{str}));
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:9:0x002d, code lost:
    
        if (java.util.Arrays.binarySearch(cxb.r, r3[r1.e]) >= 0) goto L11;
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
        il1 il1Var = this.a;
        String[] strArr = il1Var.h;
        char[] cArr = il1Var.a;
        if (!il1Var.j() && (ch == null || ch.charValue() != il1Var.i())) {
            il1Var.b();
            if (!il1Var.j()) {
            }
            il1Var.g = il1Var.e;
            boolean k = il1Var.k("#");
            int[] iArr2 = this.p;
            if (k) {
                boolean l = il1Var.l("X");
                if (l) {
                    il1Var.b();
                    int i6 = il1Var.e;
                    while (true) {
                        i5 = il1Var.e;
                        iArr = null;
                        if (i5 >= il1Var.c) {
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
                        il1Var.e = i5 + 1;
                    }
                    c6 = il1.c(cArr, strArr, i6, i5 - i6);
                } else {
                    c5 = 0;
                    iArr = null;
                    il1Var.b();
                    int i7 = il1Var.e;
                    while (true) {
                        i3 = il1Var.e;
                        if (i3 >= il1Var.c || (c7 = cArr[i3]) < '0' || c7 > '9') {
                            break;
                        }
                        il1Var.e = i3 + 1;
                    }
                    c6 = il1.c(cArr, strArr, i7, i3 - i7);
                }
                if (c6.length() == 0) {
                    b("numeric reference with no numerals");
                    il1Var.e = il1Var.g;
                    return iArr;
                }
                if (!il1Var.k(";")) {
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
            il1Var.b();
            int i8 = il1Var.e;
            while (true) {
                int i9 = il1Var.e;
                if (i9 >= il1Var.c || (((c4 = cArr[i9]) < 'A' || c4 > 'Z') && ((c4 < 'a' || c4 > 'z') && !Character.isLetter(c4)))) {
                    break;
                }
                il1Var.e++;
            }
            while (true) {
                i = il1Var.e;
                if (i >= il1Var.c || (c3 = cArr[i]) < '0' || c3 > '9') {
                    break;
                }
                il1Var.e = i + 1;
            }
            String c9 = il1.c(cArr, strArr, i8, i - i8);
            boolean m = il1Var.m(';');
            Map map = lo2.a;
            if (!map.containsKey(c9) || !m) {
                il1Var.e = il1Var.g;
                if (!m) {
                    return null;
                }
                b("invalid named referenece '" + c9 + "'");
                return null;
            }
            if (z && (il1Var.o() || ((!il1Var.j() && (c2 = cArr[il1Var.e]) >= '0' && c2 <= '9') || il1Var.n('=', '-', '_')))) {
                il1Var.e = il1Var.g;
                return null;
            }
            if (!il1Var.k(";")) {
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
            no5.i("Unexpected characters returned for ".concat(c9));
            return null;
        }
        return null;
    }

    public final xwb d(boolean z) {
        xwb xwbVar;
        if (z) {
            xwbVar = this.j;
            xwbVar.s();
        } else {
            xwbVar = this.k;
            xwbVar.s();
        }
        this.i = xwbVar;
        return xwbVar;
    }

    public final void e() {
        ew5.t(this.h);
    }

    public final void f(char c) {
        h(String.valueOf(c));
    }

    public final void g(ew5 ew5Var) {
        if (this.e) {
            no5.i("There is an unread token pending!");
            return;
        }
        this.d = ew5Var;
        this.e = true;
        int i = ew5Var.b;
        if (i == 2) {
            this.o = ((wwb) ew5Var).e;
            return;
        }
        if (i != 3 || ((vwb) ew5Var).m == null) {
            return;
        }
        o08 o08Var = this.b;
        if (o08Var.size() < 0) {
            il1 il1Var = this.a;
            int i2 = il1Var.f + il1Var.e;
            jk5 jk5Var = new jk5();
            jk5Var.b = i2;
            jk5Var.c = "Attributes incorrectly present on end tag";
            o08Var.add(jk5Var);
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
        xwb xwbVar = this.i;
        if (xwbVar.g != null) {
            xwbVar.A();
        }
        g(this.i);
    }

    public final void l(szb szbVar) {
        o08 o08Var = this.b;
        if (o08Var.size() < 0) {
            il1 il1Var = this.a;
            o08Var.add(new jk5(il1Var.f + il1Var.e, "Unexpectedly reached end of file (EOF) in input state [%s]", new Object[]{szbVar}));
        }
    }

    public final void m(szb szbVar) {
        o08 o08Var = this.b;
        if (o08Var.size() < 0) {
            il1 il1Var = this.a;
            o08Var.add(new jk5(il1Var.f + il1Var.e, "Unexpected character '%s' in input state [%s]", new Object[]{Character.valueOf(il1Var.i()), szbVar}));
        }
    }

    public final boolean n() {
        return this.o != null && this.i.z().equalsIgnoreCase(this.o);
    }
}
