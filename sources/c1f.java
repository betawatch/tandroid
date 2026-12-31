// default package

import java.util.Arrays;
import java.util.Map;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class c1f {
    public static final char[] r;
    public static final int[] s = {8364, ws7.M1, 8218, 402, 8222, 8230, 8224, 8225, 710, 8240, ws7.W5, 8249, ws7.I5, ws7.W1, 381, ws7.Y1, ws7.Z1, 8216, 8217, 8220, 8221, 8226, 8211, 8212, 732, 8482, ws7.X5, 8250, ws7.J5, ws7.m2, 382, 376};
    public final fl1 a;
    public final i48 b;
    public zx5 d;
    public x0f i;
    public final w0f j;
    public final v0f k;
    public final r0f l;
    public final t0f m;
    public final s0f n;
    public String o;
    public final int[] p;
    public final int[] q;
    public s3f c = s3f.a;
    public boolean e = false;
    public String f = null;
    public final StringBuilder g = new StringBuilder(1024);
    public final StringBuilder h = new StringBuilder(1024);

    static {
        char[] cArr = {'\t', '\n', '\r', '\f', ' ', '<', '&'};
        r = cArr;
        Arrays.sort(cArr);
    }

    public c1f(fl1 fl1Var, i48 i48Var) {
        w0f w0fVar = new w0f(2);
        w0fVar.m = new b00();
        this.j = w0fVar;
        this.k = new v0f(3);
        this.l = new r0f(5, (byte) 2);
        this.m = new t0f();
        this.n = new s0f();
        this.p = new int[1];
        this.q = new int[2];
        this.a = fl1Var;
        this.b = i48Var;
    }

    public final void a(s3f s3fVar) {
        this.a.a();
        this.c = s3fVar;
    }

    public final void b(String str) {
        i48 i48Var = this.b;
        if (i48Var.size() < 0) {
            fl1 fl1Var = this.a;
            i48Var.add(new am5(fl1Var.f + fl1Var.e, "Invalid character reference: %s", new Object[]{str}));
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:9:0x002d, code lost:
    
        if (java.util.Arrays.binarySearch(c1f.r, r3[r1.e]) >= 0) goto L11;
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
        fl1 fl1Var = this.a;
        String[] strArr = fl1Var.h;
        char[] cArr = fl1Var.a;
        if (!fl1Var.j() && (ch == null || ch.charValue() != fl1Var.i())) {
            fl1Var.b();
            if (!fl1Var.j()) {
            }
            fl1Var.g = fl1Var.e;
            boolean k = fl1Var.k("#");
            int[] iArr2 = this.p;
            if (k) {
                boolean l = fl1Var.l("X");
                if (l) {
                    fl1Var.b();
                    int i6 = fl1Var.e;
                    while (true) {
                        i5 = fl1Var.e;
                        iArr = null;
                        if (i5 >= fl1Var.c) {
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
                        fl1Var.e = i5 + 1;
                    }
                    c6 = fl1.c(cArr, strArr, i6, i5 - i6);
                } else {
                    c5 = 0;
                    iArr = null;
                    fl1Var.b();
                    int i7 = fl1Var.e;
                    while (true) {
                        i3 = fl1Var.e;
                        if (i3 >= fl1Var.c || (c7 = cArr[i3]) < '0' || c7 > '9') {
                            break;
                        }
                        fl1Var.e = i3 + 1;
                    }
                    c6 = fl1.c(cArr, strArr, i7, i3 - i7);
                }
                if (c6.length() == 0) {
                    b("numeric reference with no numerals");
                    fl1Var.e = fl1Var.g;
                    return iArr;
                }
                if (!fl1Var.k(";")) {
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
            fl1Var.b();
            int i8 = fl1Var.e;
            while (true) {
                int i9 = fl1Var.e;
                if (i9 >= fl1Var.c || (((c4 = cArr[i9]) < 'A' || c4 > 'Z') && ((c4 < 'a' || c4 > 'z') && !Character.isLetter(c4)))) {
                    break;
                }
                fl1Var.e++;
            }
            while (true) {
                i = fl1Var.e;
                if (i >= fl1Var.c || (c3 = cArr[i]) < '0' || c3 > '9') {
                    break;
                }
                fl1Var.e = i + 1;
            }
            String c9 = fl1.c(cArr, strArr, i8, i - i8);
            boolean m = fl1Var.m(';');
            Map map = nn2.a;
            if (!map.containsKey(c9) || !m) {
                fl1Var.e = fl1Var.g;
                if (!m) {
                    return null;
                }
                b("invalid named referenece '" + c9 + "'");
                return null;
            }
            if (z && (fl1Var.o() || ((!fl1Var.j() && (c2 = cArr[fl1Var.e]) >= '0' && c2 <= '9') || fl1Var.n('=', '-', '_')))) {
                fl1Var.e = fl1Var.g;
                return null;
            }
            if (!fl1Var.k(";")) {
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
            qf6.j("Unexpected characters returned for ".concat(c9));
            return null;
        }
        return null;
    }

    public final x0f d(boolean z) {
        x0f x0fVar;
        if (z) {
            x0fVar = this.j;
            x0fVar.s();
        } else {
            x0fVar = this.k;
            x0fVar.s();
        }
        this.i = x0fVar;
        return x0fVar;
    }

    public final void e() {
        zx5.t(this.h);
    }

    public final void f(char c) {
        h(String.valueOf(c));
    }

    public final void g(zx5 zx5Var) {
        if (this.e) {
            qf6.j("There is an unread token pending!");
            return;
        }
        this.d = zx5Var;
        this.e = true;
        int i = zx5Var.b;
        if (i == 2) {
            this.o = ((w0f) zx5Var).e;
            return;
        }
        if (i != 3 || ((v0f) zx5Var).m == null) {
            return;
        }
        i48 i48Var = this.b;
        if (i48Var.size() < 0) {
            fl1 fl1Var = this.a;
            int i2 = fl1Var.f + fl1Var.e;
            am5 am5Var = new am5();
            am5Var.b = i2;
            am5Var.c = "Attributes incorrectly present on end tag";
            i48Var.add(am5Var);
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
        x0f x0fVar = this.i;
        if (x0fVar.g != null) {
            x0fVar.A();
        }
        g(this.i);
    }

    public final void l(s3f s3fVar) {
        i48 i48Var = this.b;
        if (i48Var.size() < 0) {
            fl1 fl1Var = this.a;
            i48Var.add(new am5(fl1Var.f + fl1Var.e, "Unexpectedly reached end of file (EOF) in input state [%s]", new Object[]{s3fVar}));
        }
    }

    public final void m(s3f s3fVar) {
        i48 i48Var = this.b;
        if (i48Var.size() < 0) {
            fl1 fl1Var = this.a;
            i48Var.add(new am5(fl1Var.f + fl1Var.e, "Unexpected character '%s' in input state [%s]", new Object[]{Character.valueOf(fl1Var.i()), s3fVar}));
        }
    }

    public final boolean n() {
        return this.o != null && this.i.z().equalsIgnoreCase(this.o);
    }
}
