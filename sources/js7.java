// default package

import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public abstract class js7 {
    public static final char[] a = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'A', 'B', 'C', 'D', 'E', 'F', 'G', 'H', 'I', 'J', 'K', 'L', 'M', 'N', 'O', 'P', 'Q', 'R', 'S', 'T', 'U', 'V', 'W', 'X', 'Y', 'Z', ' ', '$', '%', '*', '+', '-', '.', '/', ':'};

    public static void a(jl0 jl0Var, StringBuilder sb, int i, boolean z) {
        while (i > 1) {
            if (jl0Var.a() < 11) {
                throw rq4.a();
            }
            int d = jl0Var.d(11);
            sb.append(f(d / 45));
            sb.append(f(d % 45));
            i -= 2;
        }
        if (i == 1) {
            if (jl0Var.a() < 6) {
                throw rq4.a();
            }
            sb.append(f(jl0Var.d(6)));
        }
        if (z) {
            for (int length = sb.length(); length < sb.length(); length++) {
                if (sb.charAt(length) == '%') {
                    if (length < sb.length() - 1) {
                        int i2 = length + 1;
                        if (sb.charAt(i2) == '%') {
                            sb.deleteCharAt(i2);
                        }
                    }
                    sb.setCharAt(length, (char) 29);
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:132:0x011b A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:81:0x00b3  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x00d0  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void b(jl0 jl0Var, StringBuilder sb, int i, gl1 gl1Var, ArrayList arrayList) {
        Charset charset;
        byte b;
        if ((i << 3) > jl0Var.a()) {
            throw rq4.a();
        }
        byte[] bArr = new byte[i];
        int i2 = 0;
        for (int i3 = 0; i3 < i; i3++) {
            bArr[i3] = (byte) jl0Var.d(8);
        }
        if (gl1Var == null) {
            Charset charset2 = xfb.b;
            boolean z = true;
            if (i <= 2 || !(((b = bArr[0]) == -2 && bArr[1] == -1) || (b == -1 && bArr[1] == -2))) {
                boolean z2 = charset2 != null;
                boolean z3 = i > 3 && bArr[0] == -17 && bArr[1] == -69 && bArr[2] == -65;
                int i4 = 0;
                int i5 = 0;
                int i6 = 0;
                int i7 = 0;
                int i8 = 0;
                int i9 = 0;
                int i10 = 0;
                int i11 = 0;
                int i12 = 0;
                int i13 = 0;
                int i14 = 0;
                boolean z4 = z2;
                boolean z5 = true;
                while (i6 < i && (z || z4 || z5)) {
                    Charset charset3 = charset2;
                    byte b2 = bArr[i6];
                    boolean z6 = z;
                    int i15 = b2 & 255;
                    boolean z7 = z5;
                    if (z7) {
                        if (i7 > 0) {
                            if ((b2 & 192) == 128) {
                                i7--;
                            }
                            z5 = false;
                        } else if ((b2 & 128) != 0) {
                            if ((b2 & 64) != 0) {
                                int i16 = i7 + 1;
                                if ((b2 & 32) == 0) {
                                    i9++;
                                } else {
                                    i16 = i7 + 2;
                                    if ((b2 & 16) == 0) {
                                        i10++;
                                    } else {
                                        i7 += 3;
                                        if ((b2 & 8) == 0) {
                                            i11++;
                                        }
                                    }
                                }
                                i7 = i16;
                            }
                            z5 = false;
                        }
                        if (z6) {
                            if (i15 > 127 && i15 < 160) {
                                z6 = false;
                            } else if (i15 > 159 && (i15 < 192 || i15 == 215 || i15 == 247)) {
                                i12++;
                            }
                        }
                        if (z4) {
                            if (i8 > 0) {
                                if (i15 >= 64 && i15 != 127 && i15 <= 252) {
                                    i8--;
                                }
                                z4 = false;
                            } else {
                                if (i15 != 128 && i15 != 160 && i15 <= 239) {
                                    if (i15 <= 160 || i15 >= 224) {
                                        if (i15 > 127) {
                                            i8++;
                                            int i17 = i13 + 1;
                                            if (i17 > i4) {
                                                i4 = i17;
                                                i13 = i4;
                                            } else {
                                                i13 = i17;
                                            }
                                        } else {
                                            i13 = 0;
                                        }
                                        i14 = 0;
                                    } else {
                                        i5++;
                                        int i18 = i14 + 1;
                                        if (i18 > i2) {
                                            i2 = i18;
                                            i14 = i2;
                                        } else {
                                            i14 = i18;
                                        }
                                        i13 = 0;
                                    }
                                }
                                z4 = false;
                            }
                        }
                        i6++;
                        charset2 = charset3;
                        z = z6;
                    }
                    z5 = z7;
                    if (z6) {
                    }
                    if (z4) {
                    }
                    i6++;
                    charset2 = charset3;
                    z = z6;
                }
                Charset charset4 = charset2;
                boolean z8 = z;
                boolean z9 = z5;
                boolean z10 = (!z9 || i7 <= 0) ? z9 : false;
                boolean z11 = (!z4 || i8 <= 0) ? z4 : false;
                if (!z10 || (!z3 && i9 + i10 + i11 <= 0)) {
                    if (!z11 || (!xfb.d && i2 < 3 && i4 < 3)) {
                        if (z8) {
                            if (!z11) {
                                charset = StandardCharsets.ISO_8859_1;
                            } else if ((i2 != 2 || i5 != 2) && i12 * 10 < i) {
                                charset = StandardCharsets.ISO_8859_1;
                            }
                        } else if (!z11) {
                            charset = z10 ? StandardCharsets.UTF_8 : xfb.a;
                        }
                    }
                    charset = charset4;
                } else {
                    charset = StandardCharsets.UTF_8;
                }
            } else {
                charset = StandardCharsets.UTF_16;
            }
        } else {
            Charset charset5 = gl1Var.b;
            if (charset5 == null) {
                charset5 = Charset.forName(gl1Var.name());
            }
            charset = charset5;
        }
        sb.append(new String(bArr, charset));
        arrayList.add(bArr);
    }

    public static void c(jl0 jl0Var, StringBuilder sb, int i) {
        if (xfb.c == null) {
            throw rq4.a();
        }
        if (i * 13 > jl0Var.a()) {
            throw rq4.a();
        }
        byte[] bArr = new byte[i << 1];
        int i2 = 0;
        while (i > 0) {
            int d = jl0Var.d(13);
            int i3 = d / 96;
            int i4 = d % 96;
            if (i3 > 84 || i4 > 93) {
                throw rq4.a();
            }
            bArr[i2] = (byte) (i3 + (i3 < 10 ? ws7.q2 : ws7.v2));
            bArr[i2 + 1] = (byte) (i4 + ws7.q2);
            i2 += 2;
            i--;
        }
        sb.append(new String(bArr, xfb.c));
    }

    public static void d(jl0 jl0Var, StringBuilder sb, int i) {
        if (xfb.b == null) {
            throw rq4.a();
        }
        if (i * 13 > jl0Var.a()) {
            throw rq4.a();
        }
        byte[] bArr = new byte[i << 1];
        int i2 = 0;
        while (i > 0) {
            int d = jl0Var.d(13);
            int i3 = d / ws7.V2;
            int i4 = (d % ws7.V2) + 64;
            if (i4 == 127 || i4 > 252) {
                throw rq4.a();
            }
            bArr[i2] = (byte) (i3 + (i3 < 31 ? ws7.M1 : ws7.W2));
            bArr[i2 + 1] = (byte) i4;
            i2 += 2;
            i--;
        }
        sb.append(new String(bArr, xfb.b));
    }

    public static void e(jl0 jl0Var, StringBuilder sb, int i) {
        while (i >= 3) {
            if (jl0Var.a() < 10) {
                throw rq4.a();
            }
            int d = jl0Var.d(10);
            if (d >= 1000) {
                throw rq4.a();
            }
            sb.append(f(d / 100));
            sb.append(f((d / 10) % 10));
            sb.append(f(d % 10));
            i -= 3;
        }
        if (i == 2) {
            if (jl0Var.a() < 7) {
                throw rq4.a();
            }
            int d2 = jl0Var.d(7);
            if (d2 >= 100) {
                throw rq4.a();
            }
            sb.append(f(d2 / 10));
            sb.append(f(d2 % 10));
            return;
        }
        if (i == 1) {
            if (jl0Var.a() < 4) {
                throw rq4.a();
            }
            int d3 = jl0Var.d(4);
            if (d3 >= 10) {
                throw rq4.a();
            }
            sb.append(f(d3));
        }
    }

    public static char f(int i) {
        if (i < 45) {
            return a[i];
        }
        throw rq4.a();
    }
}
