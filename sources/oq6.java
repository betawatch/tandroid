// default package

import java.io.BufferedInputStream;
import java.io.ByteArrayInputStream;
import java.io.EOFException;
import java.io.FilterInputStream;
import java.util.logging.Level;
import java.util.logging.Logger;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class oq6 extends h20 {
    public static final Logger r = Logger.getLogger(oq6.class.getName());

    /* JADX WARN: Code restructure failed: missing block: B:101:0x0213, code lost:
    
        if (r0.f != false) goto L118;
     */
    /* JADX WARN: Code restructure failed: missing block: B:102:0x0215, code lost:
    
        r2 = r6.r(r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:104:0x0219, code lost:
    
        r15.d(r2);
     */
    /* JADX WARN: Code restructure failed: missing block: B:105:0x0244, code lost:
    
        r2.d.n2(r2.a.f());
     */
    /* JADX WARN: Code restructure failed: missing block: B:108:0x0250, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:109:0x0251, code lost:
    
        r2.d.n2(r2.a.f());
     */
    /* JADX WARN: Code restructure failed: missing block: B:110:0x025c, code lost:
    
        throw r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:111:0x021d, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:113:0x0222, code lost:
    
        if (r12.isLoggable(r5) != false) goto L113;
     */
    /* JADX WARN: Code restructure failed: missing block: B:114:0x0224, code lost:
    
        r12.log(r5, "ID3 exception occured in frame " + r10 + ": " + r0.getMessage());
     */
    /* JADX WARN: Code restructure failed: missing block: B:99:0x020f, code lost:
    
        if (r13 <= 0) goto L118;
     */
    /* JADX WARN: Removed duplicated region for block: B:121:0x0293  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x0298  */
    /* JADX WARN: Removed duplicated region for block: B:171:0x032a  */
    /* JADX WARN: Removed duplicated region for block: B:207:0x03bc  */
    /* JADX WARN: Removed duplicated region for block: B:210:0x03c2  */
    /* JADX WARN: Removed duplicated region for block: B:213:0x03c8  */
    /* JADX WARN: Removed duplicated region for block: B:216:0x03ce  */
    /* JADX WARN: Removed duplicated region for block: B:219:0x03d4  */
    /* JADX WARN: Removed duplicated region for block: B:222:0x03da  */
    /* JADX WARN: Removed duplicated region for block: B:225:0x03e0  */
    /* JADX WARN: Removed duplicated region for block: B:227:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:234:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0138  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public oq6(BufferedInputStream bufferedInputStream, long j) {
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
        cl2 cl2Var;
        Logger logger;
        uc9 uc9Var;
        byte b4;
        Level level = Level.FINEST;
        this.a = "MP3";
        pq6 pq6Var = new pq6(bufferedInputStream);
        pq6Var.d = 0;
        if (xp5.b(pq6Var)) {
            Logger logger2 = xp5.s;
            xp5 xp5Var = new xp5();
            if (xp5.b(pq6Var)) {
                c71 c71Var = new c71((FilterInputStream) pq6Var);
                yp5 yp5Var = new yp5();
                yp5Var.a = 0;
                yp5Var.b = 0;
                yp5Var.c = (byte) 0;
                long j5 = c71Var.b;
                nk4 nk4Var = new nk4(c71Var);
                byte[] bArr = new byte[3];
                int i3 = 0;
                for (int i4 = 3; i3 < i4; i4 = 3) {
                    long j6 = j5;
                    int read = ((c71) nk4Var.a).read(bArr, i3, 3 - i3);
                    if (read <= 0) {
                        throw new EOFException();
                    }
                    i3 += read;
                    j5 = j6;
                }
                long j7 = j5;
                String str5 = new String(bArr, "ISO-8859-1");
                if (!"ID3".equals(str5)) {
                    throw new tp5("Invalid ID3 identifier: ".concat(str5));
                }
                byte c2 = nk4Var.c2();
                yp5Var.a = c2;
                if (c2 != 2 && c2 != 3 && c2 != 4) {
                    throw new tp5(mob.j(c2, "Unsupported ID3v2 version: "));
                }
                byte c22 = nk4Var.c2();
                byte c23 = nk4Var.c2();
                int m2 = nk4Var.m2();
                int i5 = m2 + 10;
                yp5Var.b = i5;
                if (c2 == 2) {
                    boolean z2 = (c23 & 128) != 0;
                    yp5Var.d = (c23 & 64) != 0;
                    z = z2;
                    b2 = c22;
                } else {
                    boolean z3 = (c23 & 128) != 0;
                    if ((c23 & 64) != 0) {
                        z = z3;
                        if (c2 == 3) {
                            int j22 = nk4Var.j2();
                            nk4Var.c2();
                            nk4Var.c2();
                            nk4Var.j2();
                            b2 = c22;
                            b3 = c23;
                            nk4Var.n2(j22 - 6);
                        } else {
                            b2 = c22;
                            b3 = c23;
                            nk4Var.n2(nk4Var.m2() - 4);
                        }
                    } else {
                        z = z3;
                        b2 = c22;
                        b3 = c23;
                    }
                    if (c2 >= 4 && (b3 & 16) != 0) {
                        yp5Var.c = (byte) 10;
                        int i6 = m2 + 20;
                        yp5Var.b = i6;
                        i = 10;
                        i2 = i6;
                        int i7 = (int) (c71Var.b - j7);
                        xp5Var.a = "ID3";
                        String.format("2.%d.%d", Integer.valueOf(c2), Integer.valueOf(b2));
                        if (!yp5Var.d) {
                            throw new tp5("Tag compression is not supported");
                        }
                        if (c2 >= 4 || !z) {
                            yp5Var = yp5Var;
                            logger = logger2;
                            cl2Var = new cl2(pq6Var, i7, (i2 - i7) - i, yp5Var);
                        } else {
                            int i8 = i2 - i7;
                            byte[] bArr2 = new byte[i8];
                            int i9 = 0;
                            while (i9 < i8) {
                                int read2 = pq6Var.read(bArr2, i9, i8 - i9);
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
                            cl2Var = new cl2(new ByteArrayInputStream(bArr2, 0, i10), i7, i10, yp5Var);
                            logger = logger2;
                        }
                        nk4 nk4Var2 = (nk4) cl2Var.d;
                        uc9 uc9Var2 = (uc9) cl2Var.b;
                        while (true) {
                            try {
                                if (uc9Var2.f() <= 10) {
                                    uc9Var = uc9Var2;
                                    break;
                                }
                                wp5 wp5Var = new wp5(cl2Var);
                                String str6 = wp5Var.a;
                                int i12 = wp5Var.c;
                                uc9Var = uc9Var2;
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
                                    } catch (tp5 e) {
                                        e = e;
                                        if (logger.isLoggable(level)) {
                                            logger.log(level, "ID3 exception occured: " + e.getMessage());
                                        }
                                        nk4Var2.n2(uc9Var.f());
                                        b4 = yp5Var.c;
                                        if (b4 > 0) {
                                        }
                                        this.f = xp5Var.f;
                                        this.e = xp5Var.e;
                                        this.d = xp5Var.d;
                                        this.i = xp5Var.i;
                                        this.o = xp5Var.o;
                                        this.p = xp5Var.p;
                                        this.m = xp5Var.m;
                                        this.l = xp5Var.l;
                                        this.k = xp5Var.k;
                                        this.b = xp5Var.b;
                                        this.h = xp5Var.h;
                                        this.n = xp5Var.n;
                                        this.c = xp5Var.c;
                                        this.j = xp5Var.j;
                                        this.g = xp5Var.g;
                                        j2 = this.b;
                                        if (j2 > 0) {
                                        }
                                        try {
                                            p31 p31Var = new p31();
                                            p31Var.a = j - 128;
                                            this.b = b(pq6Var, j, p31Var);
                                        } catch (lq6 e2) {
                                            Logger logger3 = r;
                                            if (logger3.isLoggable(level)) {
                                                logger3.log(level, "Could not determine MP3 duration", (Throwable) e2);
                                            }
                                        }
                                        if (this.c == null) {
                                        }
                                        j3 = pq6Var.b;
                                        j4 = j - 128;
                                        if (j3 <= j4) {
                                        }
                                    }
                                }
                                if (i12 <= uc9Var.f()) {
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
                                    nk4Var2.n2(i12);
                                    uc9Var2 = uc9Var;
                                } else if (logger.isLoggable(level)) {
                                    logger.log(level, "ID3 frame claims to extend frames area");
                                }
                            } catch (tp5 e3) {
                                e = e3;
                                uc9Var = uc9Var2;
                            }
                        }
                        nk4Var2.n2(uc9Var.f());
                        b4 = yp5Var.c;
                        if (b4 > 0) {
                            pq6Var.skip(b4);
                        }
                    }
                }
                i2 = i5;
                i = 0;
                int i72 = (int) (c71Var.b - j7);
                xp5Var.a = "ID3";
                String.format("2.%d.%d", Integer.valueOf(c2), Integer.valueOf(b2));
                if (!yp5Var.d) {
                }
            }
            this.f = xp5Var.f;
            this.e = xp5Var.e;
            this.d = xp5Var.d;
            this.i = xp5Var.i;
            this.o = xp5Var.o;
            this.p = xp5Var.p;
            this.m = xp5Var.m;
            this.l = xp5Var.l;
            this.k = xp5Var.k;
            this.b = xp5Var.b;
            this.h = xp5Var.h;
            this.n = xp5Var.n;
            this.c = xp5Var.c;
            this.j = xp5Var.j;
            this.g = xp5Var.g;
        }
        j2 = this.b;
        if (j2 > 0 || j2 >= 3600000) {
            p31 p31Var2 = new p31();
            p31Var2.a = j - 128;
            this.b = b(pq6Var, j, p31Var2);
        }
        if (this.c == null && this.f != null && this.d != null) {
            return;
        }
        j3 = pq6Var.b;
        j4 = j - 128;
        if (j3 <= j4) {
            return;
        }
        long j8 = j4 - j3;
        long j9 = 0;
        while (j9 < j8) {
            long skip = pq6Var.skip(j8 - j9);
            if (skip <= 0) {
                throw new EOFException();
            }
            j9 += skip;
        }
        if (!rp5.c(bufferedInputStream)) {
            return;
        }
        if (rp5.c(bufferedInputStream)) {
            byte[] bArr3 = new byte[128];
            int i15 = 0;
            while (i15 < 128) {
                int read3 = bufferedInputStream.read(bArr3, i15, 128 - i15);
                if (read3 <= 0) {
                    throw new EOFException();
                }
                i15 += read3;
            }
            str3 = rp5.b(3, 30, bArr3);
            str4 = rp5.b(33, 30, bArr3);
            String b6 = rp5.b(63, 30, bArr3);
            try {
                s = Short.parseShort(rp5.b(93, 4, bArr3));
            } catch (NumberFormatException unused) {
                s = 0;
            }
            str = rp5.b(97, 30, bArr3);
            int d = sh4.d(bArr3[127]);
            r2 = d != 0 ? sh4.g(d) : null;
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
    public static long b(pq6 pq6Var, long j, p31 p31Var) {
        int[][] iArr;
        int i;
        int i2;
        int i3;
        int i4;
        char c;
        int i5;
        ey3 ey3Var;
        int i6;
        int i7;
        int read;
        int i8;
        long j2;
        int i9;
        nq6 nq6Var;
        byte b;
        int read2;
        p31 p31Var2 = p31Var;
        int i10 = -1;
        int read3 = p31Var2.a(pq6Var) ? -1 : pq6Var.read();
        boolean z = 0;
        int i11 = 0;
        while (true) {
            byte b2 = 14;
            iArr = nq6.m;
            i = 4;
            if (read3 == -1) {
                break;
            }
            if (i11 == 255 && (read3 & ex7.A3) == 224) {
                pq6Var.mark(2);
                int read4 = p31Var2.a(pq6Var) ? -1 : pq6Var.read();
                if (read4 == -1) {
                    break;
                }
                if (p31Var2.a(pq6Var)) {
                    i3 = 2;
                    read2 = -1;
                } else {
                    i3 = 2;
                    read2 = pq6Var.read();
                }
                if (read2 != -1) {
                    nq6 nq6Var2 = new nq6(read3, read4, read2);
                    pq6Var.reset();
                    pq6Var.mark(nq6Var2.b() + 2);
                    int b3 = nq6Var2.b();
                    byte[] bArr = new byte[b3];
                    bArr[z ? 1 : 0] = -1;
                    c = 3;
                    bArr[1] = (byte) read3;
                    int i12 = b3 - 2;
                    int i13 = z ? 1 : 0;
                    while (i13 < i12) {
                        i5 = 5;
                        try {
                            int read5 = pq6Var.read(bArr, i3 + i13, i12 - i13);
                            if (read5 <= 0) {
                                throw new EOFException();
                            }
                            i13 += read5;
                        } catch (EOFException unused) {
                            i2 = z ? 1 : 0;
                            i4 = 1;
                            ey3Var = null;
                            if (ey3Var != null) {
                            }
                        }
                    }
                    i5 = 5;
                    ey3Var = new ey3(nq6Var2, bArr, z, b2);
                    if (nq6Var2.g == 0 && nq6Var2.b == 1) {
                        mq6 mq6Var = new mq6();
                        mq6Var.a = (short) -1;
                        mq6Var.a(bArr[i3]);
                        mq6Var.a(bArr[3]);
                        i4 = 1;
                        int i14 = iArr[nq6Var2.e][nq6Var2.a];
                        int i15 = z ? 1 : 0;
                        int i16 = z;
                        while (i15 < i14) {
                            mq6Var.a(bArr[i15 + 6]);
                            i15++;
                            i16 = i16;
                        }
                        i2 = i16;
                    } else {
                        i2 = z ? 1 : 0;
                        i4 = 1;
                    }
                    int read6 = p31Var2.a(pq6Var) ? -1 : pq6Var.read();
                    int read7 = p31Var2.a(pq6Var) ? -1 : pq6Var.read();
                    if (read6 == -1 || read7 == -1) {
                        break;
                    }
                    if (read6 == 255 && (read7 & ex7.c4) == (read3 & ex7.c4)) {
                        int read8 = p31Var2.a(pq6Var) ? -1 : pq6Var.read();
                        int read9 = p31Var2.a(pq6Var) ? -1 : pq6Var.read();
                        if (read8 == -1 || read9 == -1) {
                            break;
                        }
                        if (new nq6(read7, read8, read9).d(nq6Var2)) {
                            pq6Var.reset();
                            long j3 = i12;
                            long j4 = 0;
                            while (j4 < j3) {
                                long skip = pq6Var.skip(j3 - j4);
                                if (skip <= 0) {
                                    throw new EOFException();
                                }
                                j4 += skip;
                            }
                        }
                    }
                    pq6Var.reset();
                } else {
                    i2 = z ? 1 : 0;
                    break;
                }
            } else {
                i2 = z ? 1 : 0;
            }
            i11 = read3;
            read3 = p31Var2.a(pq6Var) ? -1 : pq6Var.read();
            z = i2;
        }
        if (ey3Var != null) {
            throw new lq6("No audio frame");
        }
        byte[] bArr2 = (byte[]) ey3Var.b;
        nq6 nq6Var3 = (nq6) ey3Var.c;
        int i17 = iArr[nq6Var3.e][nq6Var3.a];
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
            return nq6Var3.c(i6 * bArr2.length);
        }
        long length = pq6Var.b - bArr2.length;
        long length2 = bArr2.length;
        int a = nq6Var3.a();
        long j5 = a;
        int c2 = 10000 / ((int) nq6Var3.c(nq6Var3.b()));
        int i19 = i4;
        ey3 ey3Var2 = ey3Var;
        int i20 = i2;
        while (true) {
            nq6 nq6Var4 = (nq6) ey3Var2.c;
            if (i19 == c2 && i20 == 0 && j > 0) {
                return nq6Var4.c(j - length);
            }
            pq6Var.mark(i);
            if (p31Var2.a(pq6Var)) {
                i7 = i;
                read = i10;
            } else {
                i7 = i;
                read = pq6Var.read();
            }
            int read10 = p31Var2.a(pq6Var) ? i10 : pq6Var.read();
            if (read == i10 || read10 == i10) {
                i8 = c2;
            } else {
                if (read == 255 && (read10 & ex7.A3) == 224) {
                    int read11 = p31Var2.a(pq6Var) ? -1 : pq6Var.read();
                    int read12 = p31Var2.a(pq6Var) ? -1 : pq6Var.read();
                    i8 = c2;
                    if (read11 != -1 && read12 != -1) {
                        try {
                            nq6Var = new nq6(read10, read11, read12);
                            j2 = length;
                            i9 = i5;
                        } catch (lq6 e) {
                            int i21 = pq6Var.d + 1;
                            pq6Var.d = i21;
                            j2 = length;
                            i9 = i5;
                            if (i21 > i9) {
                                throw e;
                            }
                            nq6Var = null;
                        }
                        if (nq6Var != null && nq6Var.d(nq6Var4)) {
                            int b4 = nq6Var.b();
                            byte[] bArr3 = new byte[b4];
                            bArr3[i2] = (byte) read;
                            bArr3[i4] = (byte) read10;
                            bArr3[i3] = (byte) read11;
                            bArr3[c] = (byte) read12;
                            int i22 = b4 - 4;
                            int i23 = i2;
                            while (i23 < i22) {
                                try {
                                    int read13 = pq6Var.read(bArr3, i7 + i23, i22 - i23);
                                    if (read13 <= 0) {
                                        throw new EOFException();
                                    }
                                    i23 += read13;
                                } catch (EOFException unused2) {
                                }
                            }
                            ey3Var2 = new ey3(nq6Var, bArr3, i2, (byte) 14);
                            if (ey3Var2 == null) {
                                return (((length2 * 1000) * i19) << c) / j5;
                            }
                            int a2 = ((nq6) ey3Var2.c).a();
                            if (a2 != a) {
                                i20 = i4;
                            }
                            j5 += a2;
                            length2 += ((byte[]) ey3Var2.b).length;
                            i19++;
                            p31Var2 = p31Var;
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
                pq6Var.reset();
                ey3Var2 = null;
                if (ey3Var2 == null) {
                }
            }
            j2 = length;
            i9 = i5;
            ey3Var2 = null;
            if (ey3Var2 == null) {
            }
        }
    }
}
