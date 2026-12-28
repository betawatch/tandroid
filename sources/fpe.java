// default package

import java.util.Arrays;
import java.util.Map;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class fpe {
    public static final char[] r;
    public static final int[] s = {8364, yv7.M1, 8218, 402, 8222, 8230, 8224, 8225, 710, 8240, yv7.W5, 8249, yv7.I5, yv7.W1, 381, yv7.Y1, yv7.Z1, 8216, 8217, 8220, 8221, 8226, 8211, 8212, 732, 8482, yv7.X5, 8250, yv7.J5, yv7.m2, 382, 376};
    public final xl1 a;
    public final a78 b;
    public j16 d;
    public ape i;
    public final zoe j;
    public final yoe k;
    public final uoe l;
    public final woe m;
    public final voe n;
    public String o;
    public final int[] p;
    public final int[] q;
    public vre c = vre.a;
    public boolean e = false;
    public String f = null;
    public final StringBuilder g = new StringBuilder(1024);
    public final StringBuilder h = new StringBuilder(1024);

    static {
        char[] cArr = {'\t', '\n', '\r', '\f', ' ', '<', '&'};
        r = cArr;
        Arrays.sort(cArr);
    }

    public fpe(xl1 xl1Var, a78 a78Var) {
        zoe zoeVar = new zoe(2);
        zoeVar.m = new f00();
        this.j = zoeVar;
        this.k = new yoe(3);
        this.l = new uoe(5, (byte) 2);
        this.m = new woe();
        this.n = new voe();
        this.p = new int[1];
        this.q = new int[2];
        this.a = xl1Var;
        this.b = a78Var;
    }

    public final void a(vre vreVar) {
        this.a.a();
        this.c = vreVar;
    }

    public final void b(String str) {
        a78 a78Var = this.b;
        if (a78Var.size() < 0) {
            xl1 xl1Var = this.a;
            a78Var.add(new cp5(xl1Var.f + xl1Var.e, "Invalid character reference: %s", new Object[]{str}));
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:9:0x002d, code lost:
    
        if (java.util.Arrays.binarySearch(fpe.r, r3[r1.e]) >= 0) goto L11;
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
        xl1 xl1Var = this.a;
        String[] strArr = xl1Var.h;
        char[] cArr = xl1Var.a;
        if (!xl1Var.j() && (ch == null || ch.charValue() != xl1Var.i())) {
            xl1Var.b();
            if (!xl1Var.j()) {
            }
            xl1Var.g = xl1Var.e;
            boolean k = xl1Var.k("#");
            int[] iArr2 = this.p;
            if (k) {
                boolean l = xl1Var.l("X");
                if (l) {
                    xl1Var.b();
                    int i6 = xl1Var.e;
                    while (true) {
                        i5 = xl1Var.e;
                        iArr = null;
                        if (i5 >= xl1Var.c) {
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
                        xl1Var.e = i5 + 1;
                    }
                    c6 = xl1.c(cArr, strArr, i6, i5 - i6);
                } else {
                    c5 = 0;
                    iArr = null;
                    xl1Var.b();
                    int i7 = xl1Var.e;
                    while (true) {
                        i3 = xl1Var.e;
                        if (i3 >= xl1Var.c || (c7 = cArr[i3]) < '0' || c7 > '9') {
                            break;
                        }
                        xl1Var.e = i3 + 1;
                    }
                    c6 = xl1.c(cArr, strArr, i7, i3 - i7);
                }
                if (c6.length() == 0) {
                    b("numeric reference with no numerals");
                    xl1Var.e = xl1Var.g;
                    return iArr;
                }
                if (!xl1Var.k(";")) {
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
            xl1Var.b();
            int i8 = xl1Var.e;
            while (true) {
                int i9 = xl1Var.e;
                if (i9 >= xl1Var.c || (((c4 = cArr[i9]) < 'A' || c4 > 'Z') && ((c4 < 'a' || c4 > 'z') && !Character.isLetter(c4)))) {
                    break;
                }
                xl1Var.e++;
            }
            while (true) {
                i = xl1Var.e;
                if (i >= xl1Var.c || (c3 = cArr[i]) < '0' || c3 > '9') {
                    break;
                }
                xl1Var.e = i + 1;
            }
            String c9 = xl1.c(cArr, strArr, i8, i - i8);
            boolean m = xl1Var.m(';');
            Map map = ap2.a;
            if (!map.containsKey(c9) || !m) {
                xl1Var.e = xl1Var.g;
                if (!m) {
                    return null;
                }
                b("invalid named referenece '" + c9 + "'");
                return null;
            }
            if (z && (xl1Var.o() || ((!xl1Var.j() && (c2 = cArr[xl1Var.e]) >= '0' && c2 <= '9') || xl1Var.n('=', '-', '_')))) {
                xl1Var.e = xl1Var.g;
                return null;
            }
            if (!xl1Var.k(";")) {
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
            ji6.l("Unexpected characters returned for ".concat(c9));
            return null;
        }
        return null;
    }

    public final ape d(boolean z) {
        ape apeVar;
        if (z) {
            apeVar = this.j;
            apeVar.s();
        } else {
            apeVar = this.k;
            apeVar.s();
        }
        this.i = apeVar;
        return apeVar;
    }

    public final void e() {
        j16.t(this.h);
    }

    public final void f(char c) {
        h(String.valueOf(c));
    }

    public final void g(j16 j16Var) {
        if (this.e) {
            ji6.l("There is an unread token pending!");
            return;
        }
        this.d = j16Var;
        this.e = true;
        int i = j16Var.b;
        if (i == 2) {
            this.o = ((zoe) j16Var).e;
            return;
        }
        if (i != 3 || ((yoe) j16Var).m == null) {
            return;
        }
        a78 a78Var = this.b;
        if (a78Var.size() < 0) {
            xl1 xl1Var = this.a;
            int i2 = xl1Var.f + xl1Var.e;
            cp5 cp5Var = new cp5();
            cp5Var.b = i2;
            cp5Var.c = "Attributes incorrectly present on end tag";
            a78Var.add(cp5Var);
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
        ape apeVar = this.i;
        if (apeVar.g != null) {
            apeVar.A();
        }
        g(this.i);
    }

    public final void l(vre vreVar) {
        a78 a78Var = this.b;
        if (a78Var.size() < 0) {
            xl1 xl1Var = this.a;
            a78Var.add(new cp5(xl1Var.f + xl1Var.e, "Unexpectedly reached end of file (EOF) in input state [%s]", new Object[]{vreVar}));
        }
    }

    public final void m(vre vreVar) {
        a78 a78Var = this.b;
        if (a78Var.size() < 0) {
            xl1 xl1Var = this.a;
            a78Var.add(new cp5(xl1Var.f + xl1Var.e, "Unexpected character '%s' in input state [%s]", new Object[]{Character.valueOf(xl1Var.i()), vreVar}));
        }
    }

    public final boolean n() {
        return this.o != null && this.i.z().equalsIgnoreCase(this.o);
    }
}
