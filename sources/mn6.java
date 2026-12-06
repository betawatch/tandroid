// default package

import java.io.BufferedInputStream;
import java.io.ByteArrayInputStream;
import java.io.EOFException;
import java.io.FilterInputStream;
import java.util.logging.Level;
import java.util.logging.Logger;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class mn6 extends k10 {
    public static final Logger r = Logger.getLogger(mn6.class.getName());

    /* JADX WARN: Code restructure failed: missing block: B:101:0x0214, code lost:
    
        if (r0.f != false) goto L118;
     */
    /* JADX WARN: Code restructure failed: missing block: B:102:0x0216, code lost:
    
        r2 = r6.u(r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:104:0x021a, code lost:
    
        r15.d(r2);
     */
    /* JADX WARN: Code restructure failed: missing block: B:105:0x0245, code lost:
    
        r2.d.X(r2.a.e());
     */
    /* JADX WARN: Code restructure failed: missing block: B:108:0x0251, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:109:0x0252, code lost:
    
        r2.d.X(r2.a.e());
     */
    /* JADX WARN: Code restructure failed: missing block: B:110:0x025d, code lost:
    
        throw r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:111:0x021e, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:113:0x0223, code lost:
    
        if (r12.isLoggable(r5) != false) goto L113;
     */
    /* JADX WARN: Code restructure failed: missing block: B:114:0x0225, code lost:
    
        r12.log(r5, "ID3 exception occured in frame " + r10 + ": " + r0.getMessage());
     */
    /* JADX WARN: Code restructure failed: missing block: B:99:0x0210, code lost:
    
        if (r13 <= 0) goto L118;
     */
    /* JADX WARN: Removed duplicated region for block: B:121:0x0294  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x0299  */
    /* JADX WARN: Removed duplicated region for block: B:171:0x032b  */
    /* JADX WARN: Removed duplicated region for block: B:207:0x03bd  */
    /* JADX WARN: Removed duplicated region for block: B:210:0x03c3  */
    /* JADX WARN: Removed duplicated region for block: B:213:0x03c9  */
    /* JADX WARN: Removed duplicated region for block: B:216:0x03cf  */
    /* JADX WARN: Removed duplicated region for block: B:219:0x03d5  */
    /* JADX WARN: Removed duplicated region for block: B:222:0x03db  */
    /* JADX WARN: Removed duplicated region for block: B:225:0x03e1  */
    /* JADX WARN: Removed duplicated region for block: B:227:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:234:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0139  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public mn6(BufferedInputStream bufferedInputStream, long j) {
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
        uo3 uo3Var;
        Logger logger;
        o99 o99Var;
        byte b4;
        Level level = Level.FINEST;
        this.a = "MP3";
        nn6 nn6Var = new nn6(bufferedInputStream);
        nn6Var.d = 0;
        if (rn5.b(nn6Var)) {
            Logger logger2 = rn5.s;
            rn5 rn5Var = new rn5();
            if (rn5.b(nn6Var)) {
                m61 m61Var = new m61((FilterInputStream) nn6Var);
                sn5 sn5Var = new sn5();
                sn5Var.a = 0;
                sn5Var.b = 0;
                sn5Var.c = (byte) 0;
                long j5 = m61Var.b;
                xu4 xu4Var = new xu4((Object) m61Var, (byte) 5);
                byte[] bArr = new byte[3];
                int i3 = 0;
                for (int i4 = 3; i3 < i4; i4 = 3) {
                    long j6 = j5;
                    int read = ((m61) xu4Var.b).read(bArr, i3, 3 - i3);
                    if (read <= 0) {
                        throw new EOFException();
                    }
                    i3 += read;
                    j5 = j6;
                }
                long j7 = j5;
                String str5 = new String(bArr, "ISO-8859-1");
                if (!"ID3".equals(str5)) {
                    throw new nn5("Invalid ID3 identifier: ".concat(str5));
                }
                byte T = xu4Var.T();
                sn5Var.a = T;
                if (T != 2 && T != 3 && T != 4) {
                    throw new nn5(to9.k(T, "Unsupported ID3v2 version: "));
                }
                byte T2 = xu4Var.T();
                byte T3 = xu4Var.T();
                int W = xu4Var.W();
                int i5 = W + 10;
                sn5Var.b = i5;
                if (T == 2) {
                    boolean z2 = (T3 & 128) != 0;
                    sn5Var.d = (T3 & 64) != 0;
                    z = z2;
                    b2 = T2;
                } else {
                    boolean z3 = (T3 & 128) != 0;
                    if ((T3 & 64) != 0) {
                        z = z3;
                        if (T == 3) {
                            int V = xu4Var.V();
                            xu4Var.T();
                            xu4Var.T();
                            xu4Var.V();
                            b2 = T2;
                            b3 = T3;
                            xu4Var.X(V - 6);
                        } else {
                            b2 = T2;
                            b3 = T3;
                            xu4Var.X(xu4Var.W() - 4);
                        }
                    } else {
                        z = z3;
                        b2 = T2;
                        b3 = T3;
                    }
                    if (T >= 4 && (b3 & 16) != 0) {
                        sn5Var.c = (byte) 10;
                        int i6 = W + 20;
                        sn5Var.b = i6;
                        i = 10;
                        i2 = i6;
                        int i7 = (int) (m61Var.b - j7);
                        rn5Var.a = "ID3";
                        String.format("2.%d.%d", Integer.valueOf(T), Integer.valueOf(b2));
                        if (!sn5Var.d) {
                            throw new nn5("Tag compression is not supported");
                        }
                        if (T >= 4 || !z) {
                            sn5Var = sn5Var;
                            logger = logger2;
                            uo3Var = new uo3(nn6Var, i7, (i2 - i7) - i, sn5Var);
                        } else {
                            int i8 = i2 - i7;
                            byte[] bArr2 = new byte[i8];
                            int i9 = 0;
                            while (i9 < i8) {
                                int read2 = nn6Var.read(bArr2, i9, i8 - i9);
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
                            uo3Var = new uo3(new ByteArrayInputStream(bArr2, 0, i10), i7, i10, sn5Var);
                            logger = logger2;
                        }
                        xu4 xu4Var2 = (xu4) uo3Var.d;
                        o99 o99Var2 = (o99) uo3Var.b;
                        while (true) {
                            try {
                                if (o99Var2.e() <= 10) {
                                    o99Var = o99Var2;
                                    break;
                                }
                                qn5 qn5Var = new qn5(uo3Var);
                                String str6 = qn5Var.a;
                                int i12 = qn5Var.c;
                                o99Var = o99Var2;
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
                                    } catch (nn5 e) {
                                        e = e;
                                        if (logger.isLoggable(level)) {
                                            logger.log(level, "ID3 exception occured: " + e.getMessage());
                                        }
                                        xu4Var2.X(o99Var.e());
                                        b4 = sn5Var.c;
                                        if (b4 > 0) {
                                        }
                                        this.f = rn5Var.f;
                                        this.e = rn5Var.e;
                                        this.d = rn5Var.d;
                                        this.i = rn5Var.i;
                                        this.o = rn5Var.o;
                                        this.p = rn5Var.p;
                                        this.m = rn5Var.m;
                                        this.l = rn5Var.l;
                                        this.k = rn5Var.k;
                                        this.b = rn5Var.b;
                                        this.h = rn5Var.h;
                                        this.n = rn5Var.n;
                                        this.c = rn5Var.c;
                                        this.j = rn5Var.j;
                                        this.g = rn5Var.g;
                                        j2 = this.b;
                                        if (j2 > 0) {
                                        }
                                        try {
                                            z21 z21Var = new z21();
                                            z21Var.a = j - 128;
                                            this.b = b(nn6Var, j, z21Var);
                                        } catch (jn6 e2) {
                                            Logger logger3 = r;
                                            if (logger3.isLoggable(level)) {
                                                logger3.log(level, "Could not determine MP3 duration", (Throwable) e2);
                                            }
                                        }
                                        if (this.c == null) {
                                        }
                                        j3 = nn6Var.b;
                                        j4 = j - 128;
                                        if (j3 <= j4) {
                                        }
                                    }
                                }
                                if (i12 <= o99Var.e()) {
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
                                    xu4Var2.X(i12);
                                    o99Var2 = o99Var;
                                } else if (logger.isLoggable(level)) {
                                    logger.log(level, "ID3 frame claims to extend frames area");
                                }
                            } catch (nn5 e3) {
                                e = e3;
                                o99Var = o99Var2;
                            }
                        }
                        xu4Var2.X(o99Var.e());
                        b4 = sn5Var.c;
                        if (b4 > 0) {
                            nn6Var.skip(b4);
                        }
                    }
                }
                i2 = i5;
                i = 0;
                int i72 = (int) (m61Var.b - j7);
                rn5Var.a = "ID3";
                String.format("2.%d.%d", Integer.valueOf(T), Integer.valueOf(b2));
                if (!sn5Var.d) {
                }
            }
            this.f = rn5Var.f;
            this.e = rn5Var.e;
            this.d = rn5Var.d;
            this.i = rn5Var.i;
            this.o = rn5Var.o;
            this.p = rn5Var.p;
            this.m = rn5Var.m;
            this.l = rn5Var.l;
            this.k = rn5Var.k;
            this.b = rn5Var.b;
            this.h = rn5Var.h;
            this.n = rn5Var.n;
            this.c = rn5Var.c;
            this.j = rn5Var.j;
            this.g = rn5Var.g;
        }
        j2 = this.b;
        if (j2 > 0 || j2 >= 3600000) {
            z21 z21Var2 = new z21();
            z21Var2.a = j - 128;
            this.b = b(nn6Var, j, z21Var2);
        }
        if (this.c == null && this.f != null && this.d != null) {
            return;
        }
        j3 = nn6Var.b;
        j4 = j - 128;
        if (j3 <= j4) {
            return;
        }
        long j8 = j4 - j3;
        long j9 = 0;
        while (j9 < j8) {
            long skip = nn6Var.skip(j8 - j9);
            if (skip <= 0) {
                throw new EOFException();
            }
            j9 += skip;
        }
        if (!ln5.c(bufferedInputStream)) {
            return;
        }
        if (ln5.c(bufferedInputStream)) {
            byte[] bArr3 = new byte[128];
            int i15 = 0;
            while (i15 < 128) {
                int read3 = bufferedInputStream.read(bArr3, i15, 128 - i15);
                if (read3 <= 0) {
                    throw new EOFException();
                }
                i15 += read3;
            }
            str3 = ln5.b(3, 30, bArr3);
            str4 = ln5.b(33, 30, bArr3);
            String b6 = ln5.b(63, 30, bArr3);
            try {
                s = Short.parseShort(ln5.b(93, 4, bArr3));
            } catch (NumberFormatException unused) {
                s = 0;
            }
            str = ln5.b(97, 30, bArr3);
            int b7 = xg4.b(bArr3[127]);
            r2 = b7 != 0 ? xg4.d(b7) : null;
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
    public static long b(nn6 nn6Var, long j, z21 z21Var) {
        int[][] iArr;
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        char c;
        int i6;
        et4 et4Var;
        int i7;
        int i8;
        int read;
        int i9;
        ln6 ln6Var;
        byte b;
        int read2;
        z21 z21Var2 = z21Var;
        int i10 = -1;
        int read3 = z21Var2.a(nn6Var) ? -1 : nn6Var.read();
        boolean z = 0;
        int i11 = 0;
        while (true) {
            iArr = ln6.m;
            byte b2 = 6;
            i = 4;
            i2 = yt7.d4;
            if (read3 == -1) {
                break;
            }
            if (i11 == 255 && (read3 & yt7.A3) == 224) {
                nn6Var.mark(2);
                int read4 = z21Var2.a(nn6Var) ? -1 : nn6Var.read();
                if (read4 == -1) {
                    break;
                }
                if (z21Var2.a(nn6Var)) {
                    i4 = 2;
                    read2 = -1;
                } else {
                    i4 = 2;
                    read2 = nn6Var.read();
                }
                if (read2 != -1) {
                    ln6 ln6Var2 = new ln6(read3, read4, read2);
                    nn6Var.reset();
                    nn6Var.mark(ln6Var2.b() + 2);
                    int b3 = ln6Var2.b();
                    byte[] bArr = new byte[b3];
                    bArr[z ? 1 : 0] = -1;
                    c = 3;
                    bArr[1] = (byte) read3;
                    int i12 = b3 - 2;
                    int i13 = z ? 1 : 0;
                    while (i13 < i12) {
                        i6 = 5;
                        try {
                            int read5 = nn6Var.read(bArr, i4 + i13, i12 - i13);
                            if (read5 <= 0) {
                                throw new EOFException();
                            }
                            i13 += read5;
                        } catch (EOFException unused) {
                            i3 = z ? 1 : 0;
                            i5 = 1;
                            et4Var = null;
                            if (et4Var != null) {
                            }
                        }
                    }
                    i6 = 5;
                    et4Var = new et4(ln6Var2, bArr, z, b2);
                    if (ln6Var2.g == 0 && ln6Var2.b == 1) {
                        kn6 kn6Var = new kn6();
                        kn6Var.a = (short) -1;
                        kn6Var.a(bArr[i4]);
                        kn6Var.a(bArr[3]);
                        i5 = 1;
                        int i14 = iArr[ln6Var2.e][ln6Var2.a];
                        int i15 = z ? 1 : 0;
                        int i16 = z;
                        while (i15 < i14) {
                            kn6Var.a(bArr[i15 + 6]);
                            i15++;
                            i16 = i16;
                        }
                        i3 = i16;
                    } else {
                        i3 = z ? 1 : 0;
                        i5 = 1;
                    }
                    int read6 = z21Var2.a(nn6Var) ? -1 : nn6Var.read();
                    int read7 = z21Var2.a(nn6Var) ? -1 : nn6Var.read();
                    if (read6 == -1 || read7 == -1) {
                        break;
                    }
                    if (read6 == 255 && (read7 & yt7.c4) == (read3 & yt7.c4)) {
                        int read8 = z21Var2.a(nn6Var) ? -1 : nn6Var.read();
                        int read9 = z21Var2.a(nn6Var) ? -1 : nn6Var.read();
                        if (read8 == -1 || read9 == -1) {
                            break;
                        }
                        if (new ln6(read7, read8, read9).d(ln6Var2)) {
                            nn6Var.reset();
                            long j2 = i12;
                            long j3 = 0;
                            while (j3 < j2) {
                                long skip = nn6Var.skip(j2 - j3);
                                if (skip <= 0) {
                                    throw new EOFException();
                                }
                                j3 += skip;
                            }
                        }
                    }
                    nn6Var.reset();
                } else {
                    i3 = z ? 1 : 0;
                    break;
                }
            } else {
                i3 = z ? 1 : 0;
            }
            i11 = read3;
            read3 = z21Var2.a(nn6Var) ? -1 : nn6Var.read();
            z = i3;
        }
        if (et4Var != null) {
            throw new jn6("No audio frame");
        }
        byte[] bArr2 = (byte[]) et4Var.b;
        ln6 ln6Var3 = (ln6) et4Var.c;
        int i17 = iArr[ln6Var3.e][ln6Var3.a];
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
            return ln6Var3.c(i7 * bArr2.length);
        }
        long length = nn6Var.b - bArr2.length;
        long length2 = bArr2.length;
        int a = ln6Var3.a();
        long j4 = a;
        int c2 = 10000 / ((int) ln6Var3.c(ln6Var3.b()));
        et4 et4Var2 = et4Var;
        int i19 = i5;
        int i20 = i3;
        while (true) {
            ln6 ln6Var4 = (ln6) et4Var2.c;
            if (i19 == c2 && i20 == 0 && j > 0) {
                return ln6Var4.c(j - length);
            }
            nn6Var.mark(i);
            if (z21Var2.a(nn6Var)) {
                i8 = i;
                read = i10;
            } else {
                i8 = i;
                read = nn6Var.read();
            }
            int read10 = z21Var2.a(nn6Var) ? i10 : nn6Var.read();
            if (read != i10 && read10 != i10) {
                if (read == i2 && (read10 & yt7.A3) == 224) {
                    int read11 = z21Var2.a(nn6Var) ? i10 : nn6Var.read();
                    int read12 = z21Var2.a(nn6Var) ? i10 : nn6Var.read();
                    if (read11 != i10 && read12 != i10) {
                        try {
                            ln6Var = new ln6(read10, read11, read12);
                            i9 = c2;
                        } catch (jn6 e) {
                            int i21 = nn6Var.d + 1;
                            nn6Var.d = i21;
                            i9 = c2;
                            if (i21 > i6) {
                                throw e;
                            }
                            ln6Var = null;
                        }
                        if (ln6Var != null && ln6Var.d(ln6Var4)) {
                            int b4 = ln6Var.b();
                            byte[] bArr3 = new byte[b4];
                            bArr3[i3] = (byte) read;
                            bArr3[i5] = (byte) read10;
                            bArr3[i4] = (byte) read11;
                            bArr3[c] = (byte) read12;
                            int i22 = b4 - 4;
                            int i23 = i3;
                            while (i23 < i22) {
                                try {
                                    int read13 = nn6Var.read(bArr3, i8 + i23, i22 - i23);
                                    if (read13 <= 0) {
                                        throw new EOFException();
                                    }
                                    i23 += read13;
                                } catch (EOFException unused2) {
                                }
                            }
                            et4Var2 = new et4(ln6Var, bArr3, i3, (byte) 6);
                            if (et4Var2 == null) {
                                return (((length2 * 1000) * i19) << c) / j4;
                            }
                            int a2 = ((ln6) et4Var2.c).a();
                            if (a2 != a) {
                                i20 = i5;
                            }
                            j4 += a2;
                            length2 += ((byte[]) et4Var2.b).length;
                            i19++;
                            z21Var2 = z21Var;
                            i = i8;
                            c2 = i9;
                            i10 = -1;
                            i2 = yt7.d4;
                            i6 = 5;
                            i3 = 0;
                        }
                    }
                } else {
                    i9 = c2;
                }
                nn6Var.reset();
                et4Var2 = null;
                if (et4Var2 == null) {
                }
            }
            i9 = c2;
            et4Var2 = null;
            if (et4Var2 == null) {
            }
        }
    }
}
