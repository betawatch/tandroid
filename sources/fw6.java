// default package

import java.io.BufferedInputStream;
import java.io.ByteArrayInputStream;
import java.io.EOFException;
import java.io.FilterInputStream;
import java.util.logging.Level;
import java.util.logging.Logger;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class fw6 extends y20 {
    public static final Logger r = Logger.getLogger(fw6.class.getName());

    /* JADX WARN: Code restructure failed: missing block: B:101:0x0215, code lost:
    
        if (r0.f != false) goto L118;
     */
    /* JADX WARN: Code restructure failed: missing block: B:102:0x0217, code lost:
    
        r2 = r6.p(r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:104:0x021b, code lost:
    
        r15.d(r2);
     */
    /* JADX WARN: Code restructure failed: missing block: B:105:0x0246, code lost:
    
        r2.d.O(r2.a.f());
     */
    /* JADX WARN: Code restructure failed: missing block: B:108:0x0252, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:109:0x0253, code lost:
    
        r2.d.O(r2.a.f());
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
    public fw6(BufferedInputStream bufferedInputStream, long j) {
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
        z63 z63Var;
        Logger logger;
        hj9 hj9Var;
        byte b4;
        Level level = Level.FINEST;
        this.a = "MP3";
        gw6 gw6Var = new gw6(bufferedInputStream);
        gw6Var.d = 0;
        if (pv5.b(gw6Var)) {
            Logger logger2 = pv5.s;
            pv5 pv5Var = new pv5();
            if (pv5.b(gw6Var)) {
                j81 j81Var = new j81((FilterInputStream) gw6Var);
                qv5 qv5Var = new qv5();
                qv5Var.a = 0;
                qv5Var.b = 0;
                qv5Var.c = (byte) 0;
                long j5 = j81Var.b;
                mo4 mo4Var = new mo4((Object) j81Var, (byte) 9);
                byte[] bArr = new byte[3];
                int i3 = 0;
                for (int i4 = 3; i3 < i4; i4 = 3) {
                    long j6 = j5;
                    int read = ((j81) mo4Var.b).read(bArr, i3, 3 - i3);
                    if (read <= 0) {
                        throw new EOFException();
                    }
                    i3 += read;
                    j5 = j6;
                }
                long j7 = j5;
                String str5 = new String(bArr, "ISO-8859-1");
                if (!"ID3".equals(str5)) {
                    throw new lv5("Invalid ID3 identifier: ".concat(str5));
                }
                byte H = mo4Var.H();
                qv5Var.a = H;
                if (H != 2 && H != 3 && H != 4) {
                    throw new lv5(bxb.i(H, "Unsupported ID3v2 version: "));
                }
                byte H2 = mo4Var.H();
                byte H3 = mo4Var.H();
                int M = mo4Var.M();
                int i5 = M + 10;
                qv5Var.b = i5;
                if (H == 2) {
                    boolean z2 = (H3 & 128) != 0;
                    qv5Var.d = (H3 & 64) != 0;
                    z = z2;
                    b2 = H2;
                } else {
                    boolean z3 = (H3 & 128) != 0;
                    if ((H3 & 64) != 0) {
                        z = z3;
                        if (H == 3) {
                            int K = mo4Var.K();
                            mo4Var.H();
                            mo4Var.H();
                            mo4Var.K();
                            b2 = H2;
                            b3 = H3;
                            mo4Var.O(K - 6);
                        } else {
                            b2 = H2;
                            b3 = H3;
                            mo4Var.O(mo4Var.M() - 4);
                        }
                    } else {
                        z = z3;
                        b2 = H2;
                        b3 = H3;
                    }
                    if (H >= 4 && (b3 & 16) != 0) {
                        qv5Var.c = (byte) 10;
                        int i6 = M + 20;
                        qv5Var.b = i6;
                        i = 10;
                        i2 = i6;
                        int i7 = (int) (j81Var.b - j7);
                        pv5Var.a = "ID3";
                        String.format("2.%d.%d", Integer.valueOf(H), Integer.valueOf(b2));
                        if (!qv5Var.d) {
                            throw new lv5("Tag compression is not supported");
                        }
                        if (H >= 4 || !z) {
                            qv5Var = qv5Var;
                            logger = logger2;
                            z63Var = new z63(gw6Var, i7, (i2 - i7) - i, qv5Var);
                        } else {
                            int i8 = i2 - i7;
                            byte[] bArr2 = new byte[i8];
                            int i9 = 0;
                            while (i9 < i8) {
                                int read2 = gw6Var.read(bArr2, i9, i8 - i9);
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
                            z63Var = new z63(new ByteArrayInputStream(bArr2, 0, i10), i7, i10, qv5Var);
                            logger = logger2;
                        }
                        mo4 mo4Var2 = (mo4) z63Var.d;
                        hj9 hj9Var2 = (hj9) z63Var.b;
                        while (true) {
                            try {
                                if (hj9Var2.f() <= 10) {
                                    hj9Var = hj9Var2;
                                    break;
                                }
                                ov5 ov5Var = new ov5(z63Var);
                                String str6 = ov5Var.a;
                                int i12 = ov5Var.c;
                                hj9Var = hj9Var2;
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
                                    } catch (lv5 e) {
                                        e = e;
                                        if (logger.isLoggable(level)) {
                                            logger.log(level, "ID3 exception occured: " + e.getMessage());
                                        }
                                        mo4Var2.O(hj9Var.f());
                                        b4 = qv5Var.c;
                                        if (b4 > 0) {
                                        }
                                        this.f = pv5Var.f;
                                        this.e = pv5Var.e;
                                        this.d = pv5Var.d;
                                        this.i = pv5Var.i;
                                        this.o = pv5Var.o;
                                        this.p = pv5Var.p;
                                        this.m = pv5Var.m;
                                        this.l = pv5Var.l;
                                        this.k = pv5Var.k;
                                        this.b = pv5Var.b;
                                        this.h = pv5Var.h;
                                        this.n = pv5Var.n;
                                        this.c = pv5Var.c;
                                        this.j = pv5Var.j;
                                        this.g = pv5Var.g;
                                        j2 = this.b;
                                        if (j2 > 0) {
                                        }
                                        try {
                                            u41 u41Var = new u41();
                                            u41Var.a = j - 128;
                                            this.b = b(gw6Var, j, u41Var);
                                        } catch (cw6 e2) {
                                            Logger logger3 = r;
                                            if (logger3.isLoggable(level)) {
                                                logger3.log(level, "Could not determine MP3 duration", (Throwable) e2);
                                            }
                                        }
                                        if (this.c == null) {
                                        }
                                        j3 = gw6Var.b;
                                        j4 = j - 128;
                                        if (j3 <= j4) {
                                        }
                                    }
                                }
                                if (i12 <= hj9Var.f()) {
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
                                    mo4Var2.O(i12);
                                    hj9Var2 = hj9Var;
                                } else if (logger.isLoggable(level)) {
                                    logger.log(level, "ID3 frame claims to extend frames area");
                                }
                            } catch (lv5 e3) {
                                e = e3;
                                hj9Var = hj9Var2;
                            }
                        }
                        mo4Var2.O(hj9Var.f());
                        b4 = qv5Var.c;
                        if (b4 > 0) {
                            gw6Var.skip(b4);
                        }
                    }
                }
                i2 = i5;
                i = 0;
                int i72 = (int) (j81Var.b - j7);
                pv5Var.a = "ID3";
                String.format("2.%d.%d", Integer.valueOf(H), Integer.valueOf(b2));
                if (!qv5Var.d) {
                }
            }
            this.f = pv5Var.f;
            this.e = pv5Var.e;
            this.d = pv5Var.d;
            this.i = pv5Var.i;
            this.o = pv5Var.o;
            this.p = pv5Var.p;
            this.m = pv5Var.m;
            this.l = pv5Var.l;
            this.k = pv5Var.k;
            this.b = pv5Var.b;
            this.h = pv5Var.h;
            this.n = pv5Var.n;
            this.c = pv5Var.c;
            this.j = pv5Var.j;
            this.g = pv5Var.g;
        }
        j2 = this.b;
        if (j2 > 0 || j2 >= 3600000) {
            u41 u41Var2 = new u41();
            u41Var2.a = j - 128;
            this.b = b(gw6Var, j, u41Var2);
        }
        if (this.c == null && this.f != null && this.d != null) {
            return;
        }
        j3 = gw6Var.b;
        j4 = j - 128;
        if (j3 <= j4) {
            return;
        }
        long j8 = j4 - j3;
        long j9 = 0;
        while (j9 < j8) {
            long skip = gw6Var.skip(j8 - j9);
            if (skip <= 0) {
                throw new EOFException();
            }
            j9 += skip;
        }
        if (!jv5.c(bufferedInputStream)) {
            return;
        }
        if (jv5.c(bufferedInputStream)) {
            byte[] bArr3 = new byte[128];
            int i15 = 0;
            while (i15 < 128) {
                int read3 = bufferedInputStream.read(bArr3, i15, 128 - i15);
                if (read3 <= 0) {
                    throw new EOFException();
                }
                i15 += read3;
            }
            str3 = jv5.b(3, 30, bArr3);
            str4 = jv5.b(33, 30, bArr3);
            String b6 = jv5.b(63, 30, bArr3);
            try {
                s = Short.parseShort(jv5.b(93, 4, bArr3));
            } catch (NumberFormatException unused) {
                s = 0;
            }
            str = jv5.b(97, 30, bArr3);
            int d = pl4.d(bArr3[127]);
            r2 = d != 0 ? pl4.g(d) : null;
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

    /* JADX WARN: Code restructure failed: missing block: B:160:0x00dc, code lost:
    
        if ((((r8[4] & 255) << 8) | (r8[5] & 255)) != r13.a) goto L77;
     */
    /* JADX WARN: Code restructure failed: missing block: B:212:0x004f, code lost:
    
        r22 = 1;
        r20 = 3;
        r21 = 5;
     */
    /* JADX WARN: Code restructure failed: missing block: B:215:0x0163, code lost:
    
        r24 = r4 ? 1 : 0;
        r19 = 2;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:103:0x0331  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x0328 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:148:0x0357  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x016c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static long b(gw6 gw6Var, long j, u41 u41Var) {
        int[][] iArr;
        int i;
        int i2;
        int i3;
        int i4;
        char c;
        int i5;
        yi4 yi4Var;
        int i6;
        int i7;
        int read;
        int i8;
        long j2;
        int i9;
        ew6 ew6Var;
        byte b;
        int read2;
        u41 u41Var2 = u41Var;
        int i10 = -1;
        int read3 = u41Var2.a(gw6Var) ? -1 : gw6Var.read();
        boolean z = 0;
        int i11 = 0;
        while (true) {
            byte b2 = 10;
            iArr = ew6.m;
            i = 4;
            if (read3 == -1) {
                break;
            }
            if (i11 == 255 && (read3 & v28.A3) == 224) {
                gw6Var.mark(2);
                int read4 = u41Var2.a(gw6Var) ? -1 : gw6Var.read();
                if (read4 == -1) {
                    break;
                }
                if (u41Var2.a(gw6Var)) {
                    i3 = 2;
                    read2 = -1;
                } else {
                    i3 = 2;
                    read2 = gw6Var.read();
                }
                if (read2 != -1) {
                    ew6 ew6Var2 = new ew6(read3, read4, read2);
                    gw6Var.reset();
                    gw6Var.mark(ew6Var2.b() + 2);
                    int b3 = ew6Var2.b();
                    byte[] bArr = new byte[b3];
                    bArr[z ? 1 : 0] = -1;
                    c = 3;
                    bArr[1] = (byte) read3;
                    int i12 = b3 - 2;
                    int i13 = z ? 1 : 0;
                    while (i13 < i12) {
                        i5 = 5;
                        try {
                            int read5 = gw6Var.read(bArr, i3 + i13, i12 - i13);
                            if (read5 <= 0) {
                                throw new EOFException();
                            }
                            i13 += read5;
                        } catch (EOFException unused) {
                            i2 = z ? 1 : 0;
                            i4 = 1;
                            yi4Var = null;
                            if (yi4Var != null) {
                            }
                        }
                    }
                    i5 = 5;
                    yi4Var = new yi4(ew6Var2, bArr, z, b2);
                    if (ew6Var2.g == 0 && ew6Var2.b == 1) {
                        dw6 dw6Var = new dw6();
                        dw6Var.a = (short) -1;
                        dw6Var.a(bArr[i3]);
                        dw6Var.a(bArr[3]);
                        i4 = 1;
                        int i14 = iArr[ew6Var2.e][ew6Var2.a];
                        int i15 = z ? 1 : 0;
                        int i16 = z;
                        while (i15 < i14) {
                            dw6Var.a(bArr[i15 + 6]);
                            i15++;
                            i16 = i16;
                        }
                        i2 = i16;
                    } else {
                        i2 = z ? 1 : 0;
                        i4 = 1;
                    }
                    int read6 = u41Var2.a(gw6Var) ? -1 : gw6Var.read();
                    int read7 = u41Var2.a(gw6Var) ? -1 : gw6Var.read();
                    if (read6 == -1 || read7 == -1) {
                        break;
                    }
                    if (read6 == 255 && (read7 & v28.c4) == (read3 & v28.c4)) {
                        int read8 = u41Var2.a(gw6Var) ? -1 : gw6Var.read();
                        int read9 = u41Var2.a(gw6Var) ? -1 : gw6Var.read();
                        if (read8 == -1 || read9 == -1) {
                            break;
                        }
                        if (new ew6(read7, read8, read9).d(ew6Var2)) {
                            gw6Var.reset();
                            long j3 = i12;
                            long j4 = 0;
                            while (j4 < j3) {
                                long skip = gw6Var.skip(j3 - j4);
                                if (skip <= 0) {
                                    throw new EOFException();
                                }
                                j4 += skip;
                            }
                        }
                    }
                    gw6Var.reset();
                } else {
                    i2 = z ? 1 : 0;
                    break;
                }
            } else {
                i2 = z ? 1 : 0;
            }
            i11 = read3;
            read3 = u41Var2.a(gw6Var) ? -1 : gw6Var.read();
            z = i2;
        }
        if (yi4Var != null) {
            throw new cw6("No audio frame");
        }
        byte[] bArr2 = (byte[]) yi4Var.b;
        ew6 ew6Var3 = (ew6) yi4Var.c;
        int i17 = iArr[ew6Var3.e][ew6Var3.a];
        int i18 = i17 + 4;
        if (bArr2.length < i17 + 16 || i18 < 0 || bArr2.length < i17 + 12 || !(((b = bArr2[i18]) == 88 && bArr2[i17 + 5] == 105 && bArr2[i17 + 6] == 110 && bArr2[i17 + 7] == 103) || (b == 73 && bArr2[i17 + 5] == 110 && bArr2[i17 + 6] == 102 && bArr2[i17 + 7] == 111))) {
            if (bArr2.length >= 62 && bArr2[36] == 86 && bArr2[37] == 66 && bArr2[38] == 82 && bArr2[39] == 73) {
                i6 = (bArr2[53] & 255) | ((bArr2[50] & 255) << 24) | ((bArr2[51] & 255) << 16) | ((bArr2[52] & 255) << 8);
            }
            i6 = -1;
        } else {
            if ((bArr2[i17 + 11] & 1) != 0) {
                i6 = ((bArr2[i17 + 12] & 255) << 24) | ((bArr2[i17 + 13] & 255) << 16) | ((bArr2[i17 + 14] & 255) << 8) | (bArr2[i17 + 15] & 255);
            }
            i6 = -1;
        }
        if (i6 > 0) {
            return ew6Var3.c(i6 * bArr2.length);
        }
        long length = gw6Var.b - bArr2.length;
        long length2 = bArr2.length;
        int a = ew6Var3.a();
        long j5 = a;
        int c2 = 10000 / ((int) ew6Var3.c(ew6Var3.b()));
        int i19 = i4;
        yi4 yi4Var2 = yi4Var;
        int i20 = i2;
        while (true) {
            ew6 ew6Var4 = (ew6) yi4Var2.c;
            if (i19 == c2 && i20 == 0 && j > 0) {
                return ew6Var4.c(j - length);
            }
            gw6Var.mark(i);
            if (u41Var2.a(gw6Var)) {
                i7 = i;
                read = i10;
            } else {
                i7 = i;
                read = gw6Var.read();
            }
            int read10 = u41Var2.a(gw6Var) ? i10 : gw6Var.read();
            if (read == i10 || read10 == i10) {
                i8 = c2;
            } else {
                if (read == 255 && (read10 & v28.A3) == 224) {
                    int read11 = u41Var2.a(gw6Var) ? -1 : gw6Var.read();
                    int read12 = u41Var2.a(gw6Var) ? -1 : gw6Var.read();
                    i8 = c2;
                    if (read11 != -1 && read12 != -1) {
                        try {
                            ew6Var = new ew6(read10, read11, read12);
                            j2 = length;
                            i9 = i5;
                        } catch (cw6 e) {
                            int i21 = gw6Var.d + 1;
                            gw6Var.d = i21;
                            j2 = length;
                            i9 = i5;
                            if (i21 > i9) {
                                throw e;
                            }
                            ew6Var = null;
                        }
                        if (ew6Var != null && ew6Var.d(ew6Var4)) {
                            int b4 = ew6Var.b();
                            byte[] bArr3 = new byte[b4];
                            bArr3[i2] = (byte) read;
                            bArr3[i4] = (byte) read10;
                            bArr3[i3] = (byte) read11;
                            bArr3[c] = (byte) read12;
                            int i22 = b4 - 4;
                            int i23 = i2;
                            while (i23 < i22) {
                                try {
                                    int read13 = gw6Var.read(bArr3, i7 + i23, i22 - i23);
                                    if (read13 <= 0) {
                                        throw new EOFException();
                                    }
                                    i23 += read13;
                                } catch (EOFException unused2) {
                                }
                            }
                            yi4Var2 = new yi4(ew6Var, bArr3, i2, (byte) 10);
                            if (yi4Var2 == null) {
                                return (((length2 * 1000) * i19) << c) / j5;
                            }
                            int a2 = ((ew6) yi4Var2.c).a();
                            if (a2 != a) {
                                i20 = i4;
                            }
                            j5 += a2;
                            length2 += ((byte[]) yi4Var2.b).length;
                            i19++;
                            u41Var2 = u41Var;
                            i5 = i9;
                            i = i7;
                            c2 = i8;
                            length = j2;
                            i10 = -1;
                            i2 = 0;
                        }
                    }
                } else {
                    i8 = c2;
                    j2 = length;
                    i9 = i5;
                }
                gw6Var.reset();
                yi4Var2 = null;
                if (yi4Var2 == null) {
                }
            }
            j2 = length;
            i9 = i5;
            yi4Var2 = null;
            if (yi4Var2 == null) {
            }
        }
    }
}
