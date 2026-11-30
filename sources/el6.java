// default package

import java.io.BufferedInputStream;
import java.io.ByteArrayInputStream;
import java.io.EOFException;
import java.io.FilterInputStream;
import java.util.logging.Level;
import java.util.logging.Logger;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class el6 extends g00 {
    public static final Logger r = Logger.getLogger(el6.class.getName());

    /* JADX WARN: Code restructure failed: missing block: B:101:0x0215, code lost:
    
        if (r0.f != false) goto L118;
     */
    /* JADX WARN: Code restructure failed: missing block: B:102:0x0217, code lost:
    
        r2 = r6.u(r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:104:0x021b, code lost:
    
        r15.d(r2);
     */
    /* JADX WARN: Code restructure failed: missing block: B:105:0x0246, code lost:
    
        r2.d.N(r2.a.e());
     */
    /* JADX WARN: Code restructure failed: missing block: B:108:0x021f, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:110:0x0224, code lost:
    
        if (r12.isLoggable(r5) != false) goto L113;
     */
    /* JADX WARN: Code restructure failed: missing block: B:111:0x0226, code lost:
    
        r12.log(r5, "ID3 exception occured in frame " + r10 + ": " + r0.getMessage());
     */
    /* JADX WARN: Code restructure failed: missing block: B:112:0x0252, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:113:0x0253, code lost:
    
        r2.d.N(r2.a.e());
     */
    /* JADX WARN: Code restructure failed: missing block: B:114:0x025e, code lost:
    
        throw r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:99:0x0211, code lost:
    
        if (r13 <= 0) goto L118;
     */
    /* JADX WARN: Removed duplicated region for block: B:121:0x0295  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x029a  */
    /* JADX WARN: Removed duplicated region for block: B:171:0x032c  */
    /* JADX WARN: Removed duplicated region for block: B:207:0x03be  */
    /* JADX WARN: Removed duplicated region for block: B:210:0x03c4  */
    /* JADX WARN: Removed duplicated region for block: B:213:0x03ca  */
    /* JADX WARN: Removed duplicated region for block: B:216:0x03d0  */
    /* JADX WARN: Removed duplicated region for block: B:219:0x03d6  */
    /* JADX WARN: Removed duplicated region for block: B:222:0x03dc  */
    /* JADX WARN: Removed duplicated region for block: B:225:0x03e2  */
    /* JADX WARN: Removed duplicated region for block: B:227:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:234:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:37:0x013a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public el6(BufferedInputStream bufferedInputStream, long j) {
        long j2;
        long j3;
        long j4;
        String str;
        String str2;
        String str3;
        String str4;
        short s;
        short s2;
        byte b;
        boolean z;
        byte b2;
        byte b3;
        int i;
        int i2;
        cn3 cn3Var;
        Logger logger;
        a69 a69Var;
        byte b4;
        Level level = Level.FINEST;
        this.a = "MP3";
        fl6 fl6Var = new fl6(bufferedInputStream);
        fl6Var.d = 0;
        if (ll5.b(fl6Var)) {
            Logger logger2 = ll5.s;
            ll5 ll5Var = new ll5();
            if (ll5.b(fl6Var)) {
                j51 j51Var = new j51((FilterInputStream) fl6Var);
                ml5 ml5Var = new ml5();
                ml5Var.a = 0;
                ml5Var.b = 0;
                ml5Var.c = (byte) 0;
                long j5 = j51Var.b;
                yj3 yj3Var = new yj3((Object) j51Var, (byte) 11);
                byte[] bArr = new byte[3];
                int i3 = 0;
                for (int i4 = 3; i3 < i4; i4 = 3) {
                    long j6 = j5;
                    int read = ((j51) yj3Var.b).read(bArr, i3, 3 - i3);
                    if (read <= 0) {
                        throw new EOFException();
                    }
                    i3 += read;
                    j5 = j6;
                }
                long j7 = j5;
                String str5 = new String(bArr, "ISO-8859-1");
                if (!"ID3".equals(str5)) {
                    throw new hl5("Invalid ID3 identifier: ".concat(str5));
                }
                byte H = yj3Var.H();
                ml5Var.a = H;
                if (H != 2 && H != 3 && H != 4) {
                    throw new hl5(jl9.j(H, "Unsupported ID3v2 version: "));
                }
                byte H2 = yj3Var.H();
                byte H3 = yj3Var.H();
                int M = yj3Var.M();
                int i5 = M + 10;
                ml5Var.b = i5;
                if (H == 2) {
                    boolean z2 = (H3 & 128) != 0;
                    ml5Var.d = (H3 & 64) != 0;
                    z = z2;
                    b2 = H2;
                } else {
                    boolean z3 = (H3 & 128) != 0;
                    if ((H3 & 64) != 0) {
                        z = z3;
                        if (H == 3) {
                            int K = yj3Var.K();
                            yj3Var.H();
                            yj3Var.H();
                            yj3Var.K();
                            b2 = H2;
                            b3 = H3;
                            yj3Var.N(K - 6);
                        } else {
                            b2 = H2;
                            b3 = H3;
                            yj3Var.N(yj3Var.M() - 4);
                        }
                    } else {
                        z = z3;
                        b2 = H2;
                        b3 = H3;
                    }
                    if (H >= 4 && (b3 & 16) != 0) {
                        ml5Var.c = (byte) 10;
                        int i6 = M + 20;
                        ml5Var.b = i6;
                        i = 10;
                        i2 = i6;
                        int i7 = (int) (j51Var.b - j7);
                        ll5Var.a = "ID3";
                        String.format("2.%d.%d", Integer.valueOf(H), Integer.valueOf(b2));
                        if (!ml5Var.d) {
                            throw new hl5("Tag compression is not supported");
                        }
                        if (H >= 4 || !z) {
                            ml5Var = ml5Var;
                            logger = logger2;
                            cn3Var = new cn3(fl6Var, i7, (i2 - i7) - i, ml5Var);
                        } else {
                            int i8 = i2 - i7;
                            byte[] bArr2 = new byte[i8];
                            int i9 = 0;
                            while (i9 < i8) {
                                int read2 = fl6Var.read(bArr2, i9, i8 - i9);
                                if (read2 <= 0) {
                                    throw new EOFException();
                                }
                                i9 += read2;
                            }
                            boolean z4 = false;
                            int i10 = 0;
                            for (int i11 = 0; i11 < i8; i11++) {
                                byte b5 = bArr2[i11];
                                if (!z4 || b5 != 0) {
                                    bArr2[i10] = b5;
                                    i10++;
                                }
                                z4 = b5 == -1;
                            }
                            cn3Var = new cn3(new ByteArrayInputStream(bArr2, 0, i10), i7, i10, ml5Var);
                            logger = logger2;
                        }
                        yj3 yj3Var2 = (yj3) cn3Var.d;
                        a69 a69Var2 = (a69) cn3Var.b;
                        while (true) {
                            try {
                                if (a69Var2.e() <= 10) {
                                    a69Var = a69Var2;
                                    break;
                                }
                                kl5 kl5Var = new kl5(cn3Var);
                                String str6 = kl5Var.a;
                                int i12 = kl5Var.c;
                                a69Var = a69Var2;
                                int i13 = 0;
                                while (true) {
                                    try {
                                        if (i13 >= str6.length()) {
                                            if (i12 == 0) {
                                                break;
                                            }
                                        } else if (str6.charAt(0) != 0) {
                                            break;
                                        } else {
                                            i13++;
                                        }
                                    } catch (hl5 e) {
                                        e = e;
                                        if (logger.isLoggable(level)) {
                                            logger.log(level, "ID3 exception occured: " + e.getMessage());
                                        }
                                        yj3Var2.N(a69Var.e());
                                        b4 = ml5Var.c;
                                        if (b4 > 0) {
                                        }
                                        this.f = ll5Var.f;
                                        this.e = ll5Var.e;
                                        this.d = ll5Var.d;
                                        this.i = ll5Var.i;
                                        this.o = ll5Var.o;
                                        this.p = ll5Var.p;
                                        this.m = ll5Var.m;
                                        this.l = ll5Var.l;
                                        this.k = ll5Var.k;
                                        this.b = ll5Var.b;
                                        this.h = ll5Var.h;
                                        this.n = ll5Var.n;
                                        this.c = ll5Var.c;
                                        this.j = ll5Var.j;
                                        this.g = ll5Var.g;
                                        j2 = this.b;
                                        if (j2 > 0) {
                                        }
                                        try {
                                            w11 w11Var = new w11();
                                            w11Var.a = j - 128;
                                            this.b = b(fl6Var, j, w11Var);
                                        } catch (bl6 e2) {
                                            Logger logger3 = r;
                                            if (logger3.isLoggable(level)) {
                                                logger3.log(level, "Could not determine MP3 duration", (Throwable) e2);
                                            }
                                        }
                                        if (this.c == null) {
                                        }
                                        j3 = fl6Var.b;
                                        j4 = j - 128;
                                        if (j3 <= j4) {
                                        }
                                    }
                                }
                                if (i12 <= a69Var.e()) {
                                    int i14 = 0;
                                    while (true) {
                                        if (i14 >= str6.length()) {
                                            break;
                                        }
                                        if ((str6.charAt(i14) < 'A' || str6.charAt(i14) > 'Z') && (str6.charAt(i14) < '0' || str6.charAt(i14) > '9')) {
                                            break;
                                        } else {
                                            i14++;
                                        }
                                    }
                                    yj3Var2.N(i12);
                                    a69Var2 = a69Var;
                                } else if (logger.isLoggable(level)) {
                                    logger.log(level, "ID3 frame claims to extend frames area");
                                }
                            } catch (hl5 e3) {
                                e = e3;
                                a69Var = a69Var2;
                            }
                        }
                        yj3Var2.N(a69Var.e());
                        b4 = ml5Var.c;
                        if (b4 > 0) {
                            fl6Var.skip(b4);
                        }
                    }
                }
                i2 = i5;
                i = 0;
                int i72 = (int) (j51Var.b - j7);
                ll5Var.a = "ID3";
                String.format("2.%d.%d", Integer.valueOf(H), Integer.valueOf(b2));
                if (!ml5Var.d) {
                }
            }
            this.f = ll5Var.f;
            this.e = ll5Var.e;
            this.d = ll5Var.d;
            this.i = ll5Var.i;
            this.o = ll5Var.o;
            this.p = ll5Var.p;
            this.m = ll5Var.m;
            this.l = ll5Var.l;
            this.k = ll5Var.k;
            this.b = ll5Var.b;
            this.h = ll5Var.h;
            this.n = ll5Var.n;
            this.c = ll5Var.c;
            this.j = ll5Var.j;
            this.g = ll5Var.g;
        }
        j2 = this.b;
        if (j2 > 0 || j2 >= 3600000) {
            w11 w11Var2 = new w11();
            w11Var2.a = j - 128;
            this.b = b(fl6Var, j, w11Var2);
        }
        if (this.c == null && this.f != null && this.d != null) {
            return;
        }
        j3 = fl6Var.b;
        j4 = j - 128;
        if (j3 <= j4) {
            return;
        }
        long j8 = j4 - j3;
        long j9 = 0;
        while (j9 < j8) {
            long skip = fl6Var.skip(j8 - j9);
            if (skip <= 0) {
                throw new EOFException();
            }
            j9 += skip;
        }
        if (!fl5.c(bufferedInputStream)) {
            return;
        }
        if (fl5.c(bufferedInputStream)) {
            byte[] bArr3 = new byte[128];
            int i15 = 0;
            while (i15 < 128) {
                int read3 = bufferedInputStream.read(bArr3, i15, 128 - i15);
                if (read3 <= 0) {
                    throw new EOFException();
                }
                i15 += read3;
            }
            str3 = fl5.b(3, 30, bArr3);
            str4 = fl5.b(33, 30, bArr3);
            String b6 = fl5.b(63, 30, bArr3);
            try {
                s = Short.parseShort(fl5.b(93, 4, bArr3));
            } catch (NumberFormatException unused) {
                s = 0;
            }
            str = fl5.b(97, 30, bArr3);
            int b7 = se4.b(bArr3[127]);
            r2 = b7 != 0 ? se4.d(b7) : null;
            if (bArr3[125] == 0 && (b = bArr3[126]) != 0) {
                s2 = (short) (b & 255);
                str2 = r2;
                r2 = b6;
                if (this.f == null) {
                    this.f = r2;
                }
                if (this.d == null) {
                    this.d = str4;
                }
                if (this.i == null) {
                    this.i = str;
                }
                if (this.h == null) {
                    this.h = str2;
                }
                if (this.c == null) {
                    this.c = str3;
                }
                if (this.j == 0) {
                    this.j = s2;
                }
                if (this.g != 0) {
                    this.g = s;
                    return;
                }
                return;
            }
            str2 = r2;
            r2 = b6;
        } else {
            str = null;
            str2 = null;
            str3 = null;
            str4 = null;
            s = 0;
        }
        s2 = 0;
        if (this.f == null) {
        }
        if (this.d == null) {
        }
        if (this.i == null) {
        }
        if (this.h == null) {
        }
        if (this.c == null) {
        }
        if (this.j == 0) {
        }
        if (this.g != 0) {
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:160:0x00dd, code lost:
    
        if ((((r7[4] & 255) << 8) | (r7[5] & 255)) != r13.a) goto L77;
     */
    /* JADX WARN: Code restructure failed: missing block: B:213:0x004f, code lost:
    
        r7 = 8;
        r22 = 1;
        r20 = 3;
        r21 = 5;
     */
    /* JADX WARN: Code restructure failed: missing block: B:216:0x0168, code lost:
    
        r24 = r4 ? 1 : 0;
        r19 = 2;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:103:0x0331  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x0327 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:148:0x0356  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0171  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static long b(fl6 fl6Var, long j, w11 w11Var) {
        int[][] iArr;
        byte b;
        int i;
        int i2;
        byte b2;
        int i3;
        char c;
        int i4;
        wn4 wn4Var;
        int i5;
        int i6;
        long j2;
        int i7;
        dl6 dl6Var;
        byte b3;
        int read;
        w11 w11Var2 = w11Var;
        int i8 = -1;
        int read2 = w11Var2.a(fl6Var) ? -1 : fl6Var.read();
        boolean z = 0;
        int i9 = 0;
        while (true) {
            iArr = dl6.m;
            b = 8;
            if (read2 == -1) {
                break;
            }
            if (i9 == 255 && (read2 & lq7.A3) == 224) {
                fl6Var.mark(2);
                int read3 = w11Var2.a(fl6Var) ? -1 : fl6Var.read();
                if (read3 == -1) {
                    break;
                }
                if (w11Var2.a(fl6Var)) {
                    i2 = 2;
                    read = -1;
                } else {
                    i2 = 2;
                    read = fl6Var.read();
                }
                if (read != -1) {
                    dl6 dl6Var2 = new dl6(read2, read3, read);
                    fl6Var.reset();
                    fl6Var.mark(dl6Var2.b() + 2);
                    int b4 = dl6Var2.b();
                    byte[] bArr = new byte[b4];
                    bArr[z ? 1 : 0] = -1;
                    c = 3;
                    bArr[1] = (byte) read2;
                    int i10 = b4 - 2;
                    int i11 = z ? 1 : 0;
                    while (i11 < i10) {
                        i4 = 5;
                        try {
                            int read4 = fl6Var.read(bArr, i2 + i11, i10 - i11);
                            if (read4 <= 0) {
                                throw new EOFException();
                            }
                            i11 += read4;
                        } catch (EOFException unused) {
                            i = z ? 1 : 0;
                            b2 = 8;
                            i3 = 1;
                            wn4Var = null;
                            if (wn4Var != null) {
                            }
                        }
                    }
                    i4 = 5;
                    wn4Var = new wn4(dl6Var2, bArr, z, b);
                    if (dl6Var2.g == 0 && dl6Var2.b == 1) {
                        cl6 cl6Var = new cl6();
                        cl6Var.a = (short) -1;
                        cl6Var.a(bArr[i2]);
                        cl6Var.a(bArr[3]);
                        i3 = 1;
                        int i12 = iArr[dl6Var2.e][dl6Var2.a];
                        int i13 = z ? 1 : 0;
                        int i14 = z;
                        while (i13 < i12) {
                            cl6Var.a(bArr[i13 + 6]);
                            i13++;
                            i14 = i14;
                        }
                        i = i14;
                    } else {
                        i = z ? 1 : 0;
                        i3 = 1;
                    }
                    int read5 = w11Var2.a(fl6Var) ? -1 : fl6Var.read();
                    int read6 = w11Var2.a(fl6Var) ? -1 : fl6Var.read();
                    if (read5 == -1 || read6 == -1) {
                        break;
                    }
                    if (read5 == 255 && (read6 & lq7.c4) == (read2 & lq7.c4)) {
                        int read7 = w11Var2.a(fl6Var) ? -1 : fl6Var.read();
                        int read8 = w11Var2.a(fl6Var) ? -1 : fl6Var.read();
                        if (read7 == -1 || read8 == -1) {
                            break;
                        }
                        if (new dl6(read6, read7, read8).d(dl6Var2)) {
                            fl6Var.reset();
                            long j3 = i10;
                            long j4 = 0;
                            while (j4 < j3) {
                                byte b5 = b;
                                long skip = fl6Var.skip(j3 - j4);
                                if (skip <= 0) {
                                    throw new EOFException();
                                }
                                j4 += skip;
                                b = b5;
                            }
                        }
                    }
                    fl6Var.reset();
                } else {
                    i = z ? 1 : 0;
                    break;
                }
            } else {
                i = z ? 1 : 0;
            }
            i9 = read2;
            read2 = w11Var2.a(fl6Var) ? -1 : fl6Var.read();
            z = i;
        }
        b2 = b;
        if (wn4Var != null) {
            throw new bl6("No audio frame");
        }
        byte[] bArr2 = (byte[]) wn4Var.b;
        dl6 dl6Var3 = (dl6) wn4Var.c;
        int i15 = iArr[dl6Var3.e][dl6Var3.a];
        int i16 = i15 + 4;
        if (bArr2.length < i15 + 16 || i16 < 0 || bArr2.length < i15 + 12 || !(((b3 = bArr2[i16]) == 88 && bArr2[i15 + 5] == 105 && bArr2[i15 + 6] == 110 && bArr2[i15 + 7] == 103) || (b3 == 73 && bArr2[i15 + 5] == 110 && bArr2[i15 + 6] == 102 && bArr2[i15 + 7] == 111))) {
            if (bArr2.length >= 62 && bArr2[36] == 86 && bArr2[37] == 66 && bArr2[38] == 82 && bArr2[39] == 73) {
                i5 = (bArr2[53] & 255) | ((bArr2[50] & 255) << 24) | ((bArr2[51] & 255) << 16) | ((bArr2[52] & 255) << b2);
            }
            i5 = -1;
        } else {
            if ((bArr2[i15 + 11] & 1) != 0) {
                i5 = ((bArr2[i15 + 12] & 255) << 24) | ((bArr2[i15 + 13] & 255) << 16) | ((bArr2[i15 + 14] & 255) << b2) | (bArr2[i15 + 15] & 255);
            }
            i5 = -1;
        }
        if (i5 > 0) {
            return dl6Var3.c(i5 * bArr2.length);
        }
        long length = fl6Var.b - bArr2.length;
        long length2 = bArr2.length;
        int a = dl6Var3.a();
        long j5 = a;
        int c2 = 10000 / ((int) dl6Var3.c(dl6Var3.b()));
        int i17 = i3;
        wn4 wn4Var2 = wn4Var;
        int i18 = i;
        while (true) {
            dl6 dl6Var4 = (dl6) wn4Var2.c;
            if (i17 == c2 && i18 == 0 && j > 0) {
                return dl6Var4.c(j - length);
            }
            fl6Var.mark(4);
            int i19 = i17;
            int read9 = w11Var2.a(fl6Var) ? i8 : fl6Var.read();
            int read10 = w11Var2.a(fl6Var) ? i8 : fl6Var.read();
            if (read9 == i8 || read10 == i8) {
                i6 = c2;
            } else {
                if (read9 == 255 && (read10 & lq7.A3) == 224) {
                    int read11 = w11Var2.a(fl6Var) ? -1 : fl6Var.read();
                    int read12 = w11Var2.a(fl6Var) ? -1 : fl6Var.read();
                    i6 = c2;
                    if (read11 != -1 && read12 != -1) {
                        try {
                            dl6Var = new dl6(read10, read11, read12);
                            j2 = j5;
                            i7 = i4;
                        } catch (bl6 e) {
                            int i20 = fl6Var.d + 1;
                            fl6Var.d = i20;
                            j2 = j5;
                            i7 = i4;
                            if (i20 > i7) {
                                throw e;
                            }
                            dl6Var = null;
                        }
                        if (dl6Var != null && dl6Var.d(dl6Var4)) {
                            int b6 = dl6Var.b();
                            byte[] bArr3 = new byte[b6];
                            bArr3[i] = (byte) read9;
                            bArr3[i3] = (byte) read10;
                            bArr3[i2] = (byte) read11;
                            bArr3[c] = (byte) read12;
                            int i21 = b6 - 4;
                            int i22 = i;
                            while (i22 < i21) {
                                try {
                                    int read13 = fl6Var.read(bArr3, 4 + i22, i21 - i22);
                                    if (read13 <= 0) {
                                        throw new EOFException();
                                    }
                                    i22 += read13;
                                } catch (EOFException unused2) {
                                }
                            }
                            wn4Var2 = new wn4(dl6Var, bArr3, i, (byte) 8);
                            if (wn4Var2 == null) {
                                return (((length2 * 1000) * i19) << c) / j2;
                            }
                            int a2 = ((dl6) wn4Var2.c).a();
                            if (a2 != a) {
                                i18 = i3;
                            }
                            length2 += ((byte[]) wn4Var2.b).length;
                            w11Var2 = w11Var;
                            i4 = i7;
                            j5 = j2 + a2;
                            c2 = i6;
                            i8 = -1;
                            i = 0;
                            i17 = i19 + 1;
                        }
                    }
                } else {
                    i6 = c2;
                    j2 = j5;
                    i7 = i4;
                }
                fl6Var.reset();
                wn4Var2 = null;
                if (wn4Var2 == null) {
                }
            }
            j2 = j5;
            i7 = i4;
            wn4Var2 = null;
            if (wn4Var2 == null) {
            }
        }
    }
}
