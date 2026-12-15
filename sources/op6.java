// default package

import java.io.BufferedInputStream;
import java.io.ByteArrayInputStream;
import java.io.EOFException;
import java.io.FilterInputStream;
import java.util.logging.Level;
import java.util.logging.Logger;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class op6 extends o10 {
    public static final Logger r = Logger.getLogger(op6.class.getName());

    /* JADX WARN: Code restructure failed: missing block: B:101:0x0215, code lost:
    
        if (r0.f != false) goto L118;
     */
    /* JADX WARN: Code restructure failed: missing block: B:102:0x0217, code lost:
    
        r2 = r6.t(r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:104:0x021b, code lost:
    
        r15.d(r2);
     */
    /* JADX WARN: Code restructure failed: missing block: B:105:0x0246, code lost:
    
        r2.d.P(r2.a.e());
     */
    /* JADX WARN: Code restructure failed: missing block: B:108:0x0252, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:109:0x0253, code lost:
    
        r2.d.P(r2.a.e());
     */
    /* JADX WARN: Code restructure failed: missing block: B:110:0x025e, code lost:
    
        throw r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:111:0x021f, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:113:0x0224, code lost:
    
        if (r12.isLoggable(r5) != false) goto L113;
     */
    /* JADX WARN: Code restructure failed: missing block: B:114:0x0226, code lost:
    
        r12.log(r5, "ID3 exception occured in frame " + r10 + ": " + r0.getMessage());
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
    public op6(BufferedInputStream bufferedInputStream, long j) {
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
        lp3 lp3Var;
        Logger logger;
        ob9 ob9Var;
        byte b4;
        Level level = Level.FINEST;
        this.a = "MP3";
        pp6 pp6Var = new pp6(bufferedInputStream);
        pp6Var.d = 0;
        if (rp5.b(pp6Var)) {
            Logger logger2 = rp5.s;
            rp5 rp5Var = new rp5();
            if (rp5.b(pp6Var)) {
                u61 u61Var = new u61((FilterInputStream) pp6Var);
                sp5 sp5Var = new sp5();
                sp5Var.a = 0;
                sp5Var.b = 0;
                sp5Var.c = (byte) 0;
                long j5 = u61Var.b;
                xl4 xl4Var = new xl4((Object) u61Var, (byte) 9);
                byte[] bArr = new byte[3];
                int i3 = 0;
                for (int i4 = 3; i3 < i4; i4 = 3) {
                    long j6 = j5;
                    int read = ((u61) xl4Var.b).read(bArr, i3, 3 - i3);
                    if (read <= 0) {
                        throw new EOFException();
                    }
                    i3 += read;
                    j5 = j6;
                }
                long j7 = j5;
                String str5 = new String(bArr, "ISO-8859-1");
                if (!"ID3".equals(str5)) {
                    throw new np5("Invalid ID3 identifier: ".concat(str5));
                }
                byte G = xl4Var.G();
                sp5Var.a = G;
                if (G != 2 && G != 3 && G != 4) {
                    throw new np5(ps9.j(G, "Unsupported ID3v2 version: "));
                }
                byte G2 = xl4Var.G();
                byte G3 = xl4Var.G();
                int N = xl4Var.N();
                int i5 = N + 10;
                sp5Var.b = i5;
                if (G == 2) {
                    boolean z2 = (G3 & 128) != 0;
                    sp5Var.d = (G3 & 64) != 0;
                    z = z2;
                    b2 = G2;
                } else {
                    boolean z3 = (G3 & 128) != 0;
                    if ((G3 & 64) != 0) {
                        z = z3;
                        if (G == 3) {
                            int M = xl4Var.M();
                            xl4Var.G();
                            xl4Var.G();
                            xl4Var.M();
                            b2 = G2;
                            b3 = G3;
                            xl4Var.P(M - 6);
                        } else {
                            b2 = G2;
                            b3 = G3;
                            xl4Var.P(xl4Var.N() - 4);
                        }
                    } else {
                        z = z3;
                        b2 = G2;
                        b3 = G3;
                    }
                    if (G >= 4 && (b3 & 16) != 0) {
                        sp5Var.c = (byte) 10;
                        int i6 = N + 20;
                        sp5Var.b = i6;
                        i = 10;
                        i2 = i6;
                        int i7 = (int) (u61Var.b - j7);
                        rp5Var.a = "ID3";
                        String.format("2.%d.%d", Integer.valueOf(G), Integer.valueOf(b2));
                        if (!sp5Var.d) {
                            throw new np5("Tag compression is not supported");
                        }
                        if (G >= 4 || !z) {
                            sp5Var = sp5Var;
                            logger = logger2;
                            lp3Var = new lp3(pp6Var, i7, (i2 - i7) - i, sp5Var);
                        } else {
                            int i8 = i2 - i7;
                            byte[] bArr2 = new byte[i8];
                            int i9 = 0;
                            while (i9 < i8) {
                                int read2 = pp6Var.read(bArr2, i9, i8 - i9);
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
                            lp3Var = new lp3(new ByteArrayInputStream(bArr2, 0, i10), i7, i10, sp5Var);
                            logger = logger2;
                        }
                        xl4 xl4Var2 = (xl4) lp3Var.d;
                        ob9 ob9Var2 = (ob9) lp3Var.b;
                        while (true) {
                            try {
                                if (ob9Var2.e() <= 10) {
                                    ob9Var = ob9Var2;
                                    break;
                                }
                                qp5 qp5Var = new qp5(lp3Var);
                                String str6 = qp5Var.a;
                                int i12 = qp5Var.c;
                                ob9Var = ob9Var2;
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
                                    } catch (np5 e) {
                                        e = e;
                                        if (logger.isLoggable(level)) {
                                            logger.log(level, "ID3 exception occured: " + e.getMessage());
                                        }
                                        xl4Var2.P(ob9Var.e());
                                        b4 = sp5Var.c;
                                        if (b4 > 0) {
                                        }
                                        this.f = rp5Var.f;
                                        this.e = rp5Var.e;
                                        this.d = rp5Var.d;
                                        this.i = rp5Var.i;
                                        this.o = rp5Var.o;
                                        this.p = rp5Var.p;
                                        this.m = rp5Var.m;
                                        this.l = rp5Var.l;
                                        this.k = rp5Var.k;
                                        this.b = rp5Var.b;
                                        this.h = rp5Var.h;
                                        this.n = rp5Var.n;
                                        this.c = rp5Var.c;
                                        this.j = rp5Var.j;
                                        this.g = rp5Var.g;
                                        j2 = this.b;
                                        if (j2 > 0) {
                                        }
                                        try {
                                            e31 e31Var = new e31();
                                            e31Var.a = j - 128;
                                            this.b = b(pp6Var, j, e31Var);
                                        } catch (lp6 e2) {
                                            Logger logger3 = r;
                                            if (logger3.isLoggable(level)) {
                                                logger3.log(level, "Could not determine MP3 duration", (Throwable) e2);
                                            }
                                        }
                                        if (this.c == null) {
                                        }
                                        j3 = pp6Var.b;
                                        j4 = j - 128;
                                        if (j3 <= j4) {
                                        }
                                    }
                                }
                                if (i12 <= ob9Var.e()) {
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
                                    xl4Var2.P(i12);
                                    ob9Var2 = ob9Var;
                                } else if (logger.isLoggable(level)) {
                                    logger.log(level, "ID3 frame claims to extend frames area");
                                }
                            } catch (np5 e3) {
                                e = e3;
                                ob9Var = ob9Var2;
                            }
                        }
                        xl4Var2.P(ob9Var.e());
                        b4 = sp5Var.c;
                        if (b4 > 0) {
                            pp6Var.skip(b4);
                        }
                    }
                }
                i2 = i5;
                i = 0;
                int i72 = (int) (u61Var.b - j7);
                rp5Var.a = "ID3";
                String.format("2.%d.%d", Integer.valueOf(G), Integer.valueOf(b2));
                if (!sp5Var.d) {
                }
            }
            this.f = rp5Var.f;
            this.e = rp5Var.e;
            this.d = rp5Var.d;
            this.i = rp5Var.i;
            this.o = rp5Var.o;
            this.p = rp5Var.p;
            this.m = rp5Var.m;
            this.l = rp5Var.l;
            this.k = rp5Var.k;
            this.b = rp5Var.b;
            this.h = rp5Var.h;
            this.n = rp5Var.n;
            this.c = rp5Var.c;
            this.j = rp5Var.j;
            this.g = rp5Var.g;
        }
        j2 = this.b;
        if (j2 > 0 || j2 >= 3600000) {
            e31 e31Var2 = new e31();
            e31Var2.a = j - 128;
            this.b = b(pp6Var, j, e31Var2);
        }
        if (this.c == null && this.f != null && this.d != null) {
            return;
        }
        j3 = pp6Var.b;
        j4 = j - 128;
        if (j3 <= j4) {
            return;
        }
        long j8 = j4 - j3;
        long j9 = 0;
        while (j9 < j8) {
            long skip = pp6Var.skip(j8 - j9);
            if (skip <= 0) {
                throw new EOFException();
            }
            j9 += skip;
        }
        if (!lp5.c(bufferedInputStream)) {
            return;
        }
        if (lp5.c(bufferedInputStream)) {
            byte[] bArr3 = new byte[128];
            int i15 = 0;
            while (i15 < 128) {
                int read3 = bufferedInputStream.read(bArr3, i15, 128 - i15);
                if (read3 <= 0) {
                    throw new EOFException();
                }
                i15 += read3;
            }
            str3 = lp5.b(3, 30, bArr3);
            str4 = lp5.b(33, 30, bArr3);
            String b6 = lp5.b(63, 30, bArr3);
            try {
                s = Short.parseShort(lp5.b(93, 4, bArr3));
            } catch (NumberFormatException unused) {
                s = 0;
            }
            str = lp5.b(97, 30, bArr3);
            int b7 = io4.b(bArr3[127]);
            r2 = b7 != 0 ? io4.e(b7) : null;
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

    /* JADX WARN: Code restructure failed: missing block: B:157:0x00db, code lost:
    
        if ((((r7[4] & 255) << 8) | (r7[5] & 255)) != r13.a) goto L77;
     */
    /* JADX WARN: Code restructure failed: missing block: B:209:0x004e, code lost:
    
        r22 = 1;
        r20 = 3;
        r21 = 5;
     */
    /* JADX WARN: Code restructure failed: missing block: B:212:0x0162, code lost:
    
        r24 = r4 ? 1 : 0;
        r19 = 2;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:101:0x031b  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x0312 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:145:0x0341  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x016b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static long b(pp6 pp6Var, long j, e31 e31Var) {
        int[][] iArr;
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        char c;
        int i6;
        xt4 xt4Var;
        int i7;
        int i8;
        int read;
        int i9;
        np6 np6Var;
        byte b;
        int read2;
        e31 e31Var2 = e31Var;
        int i10 = -1;
        int read3 = e31Var2.a(pp6Var) ? -1 : pp6Var.read();
        boolean z = 0;
        int i11 = 0;
        while (true) {
            iArr = np6.m;
            byte b2 = 6;
            i = 4;
            i2 = rv7.d4;
            if (read3 == -1) {
                break;
            }
            if (i11 == 255 && (read3 & rv7.A3) == 224) {
                pp6Var.mark(2);
                int read4 = e31Var2.a(pp6Var) ? -1 : pp6Var.read();
                if (read4 == -1) {
                    break;
                }
                if (e31Var2.a(pp6Var)) {
                    i4 = 2;
                    read2 = -1;
                } else {
                    i4 = 2;
                    read2 = pp6Var.read();
                }
                if (read2 != -1) {
                    np6 np6Var2 = new np6(read3, read4, read2);
                    pp6Var.reset();
                    pp6Var.mark(np6Var2.b() + 2);
                    int b3 = np6Var2.b();
                    byte[] bArr = new byte[b3];
                    bArr[z ? 1 : 0] = -1;
                    c = 3;
                    bArr[1] = (byte) read3;
                    int i12 = b3 - 2;
                    int i13 = z ? 1 : 0;
                    while (i13 < i12) {
                        i6 = 5;
                        try {
                            int read5 = pp6Var.read(bArr, i4 + i13, i12 - i13);
                            if (read5 <= 0) {
                                throw new EOFException();
                            }
                            i13 += read5;
                        } catch (EOFException unused) {
                            i3 = z ? 1 : 0;
                            i5 = 1;
                            xt4Var = null;
                            if (xt4Var != null) {
                            }
                        }
                    }
                    i6 = 5;
                    xt4Var = new xt4(np6Var2, bArr, z, b2);
                    if (np6Var2.g == 0 && np6Var2.b == 1) {
                        mp6 mp6Var = new mp6();
                        mp6Var.a = (short) -1;
                        mp6Var.a(bArr[i4]);
                        mp6Var.a(bArr[3]);
                        i5 = 1;
                        int i14 = iArr[np6Var2.e][np6Var2.a];
                        int i15 = z ? 1 : 0;
                        int i16 = z;
                        while (i15 < i14) {
                            mp6Var.a(bArr[i15 + 6]);
                            i15++;
                            i16 = i16;
                        }
                        i3 = i16;
                    } else {
                        i3 = z ? 1 : 0;
                        i5 = 1;
                    }
                    int read6 = e31Var2.a(pp6Var) ? -1 : pp6Var.read();
                    int read7 = e31Var2.a(pp6Var) ? -1 : pp6Var.read();
                    if (read6 == -1 || read7 == -1) {
                        break;
                    }
                    if (read6 == 255 && (read7 & rv7.c4) == (read3 & rv7.c4)) {
                        int read8 = e31Var2.a(pp6Var) ? -1 : pp6Var.read();
                        int read9 = e31Var2.a(pp6Var) ? -1 : pp6Var.read();
                        if (read8 == -1 || read9 == -1) {
                            break;
                        }
                        if (new np6(read7, read8, read9).d(np6Var2)) {
                            pp6Var.reset();
                            long j2 = i12;
                            long j3 = 0;
                            while (j3 < j2) {
                                long skip = pp6Var.skip(j2 - j3);
                                if (skip <= 0) {
                                    throw new EOFException();
                                }
                                j3 += skip;
                            }
                        }
                    }
                    pp6Var.reset();
                } else {
                    i3 = z ? 1 : 0;
                    break;
                }
            } else {
                i3 = z ? 1 : 0;
            }
            i11 = read3;
            read3 = e31Var2.a(pp6Var) ? -1 : pp6Var.read();
            z = i3;
        }
        if (xt4Var != null) {
            throw new lp6("No audio frame");
        }
        byte[] bArr2 = (byte[]) xt4Var.b;
        np6 np6Var3 = (np6) xt4Var.c;
        int i17 = iArr[np6Var3.e][np6Var3.a];
        int i18 = i17 + 4;
        if (bArr2.length < i17 + 16 || i18 < 0 || bArr2.length < i17 + 12 || !(((b = bArr2[i18]) == 88 && bArr2[i17 + 5] == 105 && bArr2[i17 + 6] == 110 && bArr2[i17 + 7] == 103) || (b == 73 && bArr2[i17 + 5] == 110 && bArr2[i17 + 6] == 102 && bArr2[i17 + 7] == 111))) {
            if (bArr2.length >= 62 && bArr2[36] == 86 && bArr2[37] == 66 && bArr2[38] == 82 && bArr2[39] == 73) {
                i7 = (bArr2[53] & 255) | ((bArr2[50] & 255) << 24) | ((bArr2[51] & 255) << 16) | ((bArr2[52] & 255) << 8);
            }
            i7 = -1;
        } else {
            if ((bArr2[i17 + 11] & 1) != 0) {
                i7 = ((bArr2[i17 + 12] & 255) << 24) | ((bArr2[i17 + 13] & 255) << 16) | ((bArr2[i17 + 14] & 255) << 8) | (bArr2[i17 + 15] & 255);
            }
            i7 = -1;
        }
        if (i7 > 0) {
            return np6Var3.c(i7 * bArr2.length);
        }
        long length = pp6Var.b - bArr2.length;
        long length2 = bArr2.length;
        int a = np6Var3.a();
        long j4 = a;
        int c2 = 10000 / ((int) np6Var3.c(np6Var3.b()));
        xt4 xt4Var2 = xt4Var;
        int i19 = i5;
        int i20 = i3;
        while (true) {
            np6 np6Var4 = (np6) xt4Var2.c;
            if (i19 == c2 && i20 == 0 && j > 0) {
                return np6Var4.c(j - length);
            }
            pp6Var.mark(i);
            if (e31Var2.a(pp6Var)) {
                i8 = i;
                read = i10;
            } else {
                i8 = i;
                read = pp6Var.read();
            }
            int read10 = e31Var2.a(pp6Var) ? i10 : pp6Var.read();
            if (read != i10 && read10 != i10) {
                if (read == i2 && (read10 & rv7.A3) == 224) {
                    int read11 = e31Var2.a(pp6Var) ? i10 : pp6Var.read();
                    int read12 = e31Var2.a(pp6Var) ? i10 : pp6Var.read();
                    if (read11 != i10 && read12 != i10) {
                        try {
                            np6Var = new np6(read10, read11, read12);
                            i9 = c2;
                        } catch (lp6 e) {
                            int i21 = pp6Var.d + 1;
                            pp6Var.d = i21;
                            i9 = c2;
                            if (i21 > i6) {
                                throw e;
                            }
                            np6Var = null;
                        }
                        if (np6Var != null && np6Var.d(np6Var4)) {
                            int b4 = np6Var.b();
                            byte[] bArr3 = new byte[b4];
                            bArr3[i3] = (byte) read;
                            bArr3[i5] = (byte) read10;
                            bArr3[i4] = (byte) read11;
                            bArr3[c] = (byte) read12;
                            int i22 = b4 - 4;
                            int i23 = i3;
                            while (i23 < i22) {
                                try {
                                    int read13 = pp6Var.read(bArr3, i8 + i23, i22 - i23);
                                    if (read13 <= 0) {
                                        throw new EOFException();
                                    }
                                    i23 += read13;
                                } catch (EOFException unused2) {
                                }
                            }
                            xt4Var2 = new xt4(np6Var, bArr3, i3, (byte) 6);
                            if (xt4Var2 == null) {
                                return (((length2 * 1000) * i19) << c) / j4;
                            }
                            int a2 = ((np6) xt4Var2.c).a();
                            if (a2 != a) {
                                i20 = i5;
                            }
                            j4 += a2;
                            length2 += ((byte[]) xt4Var2.b).length;
                            i19++;
                            e31Var2 = e31Var;
                            i = i8;
                            c2 = i9;
                            i10 = -1;
                            i2 = rv7.d4;
                            i6 = 5;
                            i3 = 0;
                        }
                    }
                } else {
                    i9 = c2;
                }
                pp6Var.reset();
                xt4Var2 = null;
                if (xt4Var2 == null) {
                }
            }
            i9 = c2;
            xt4Var2 = null;
            if (xt4Var2 == null) {
            }
        }
    }
}
