// default package

import java.io.BufferedInputStream;
import java.io.ByteArrayInputStream;
import java.io.EOFException;
import java.io.FilterInputStream;
import java.util.logging.Level;
import java.util.logging.Logger;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class cm6 extends r00 {
    public static final Logger r = Logger.getLogger(cm6.class.getName());

    /* JADX WARN: Code restructure failed: missing block: B:101:0x0215, code lost:
    
        if (r0.f != false) goto L118;
     */
    /* JADX WARN: Code restructure failed: missing block: B:102:0x0217, code lost:
    
        r2 = r6.v(r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:104:0x021b, code lost:
    
        r15.d(r2);
     */
    /* JADX WARN: Code restructure failed: missing block: B:105:0x0246, code lost:
    
        r2.d.S(r2.a.e());
     */
    /* JADX WARN: Code restructure failed: missing block: B:108:0x0252, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:109:0x0253, code lost:
    
        r2.d.S(r2.a.e());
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
    public cm6(BufferedInputStream bufferedInputStream, long j) {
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
        vn3 vn3Var;
        Logger logger;
        c79 c79Var;
        byte b4;
        Level level = Level.FINEST;
        this.a = "MP3";
        dm6 dm6Var = new dm6(bufferedInputStream);
        dm6Var.d = 0;
        if (jm5.b(dm6Var)) {
            Logger logger2 = jm5.s;
            jm5 jm5Var = new jm5();
            if (jm5.b(dm6Var)) {
                u51 u51Var = new u51((FilterInputStream) dm6Var);
                km5 km5Var = new km5();
                km5Var.a = 0;
                km5Var.b = 0;
                km5Var.c = (byte) 0;
                long j5 = u51Var.b;
                mi4 mi4Var = new mi4((Object) u51Var, (byte) 8);
                byte[] bArr = new byte[3];
                int i3 = 0;
                for (int i4 = 3; i3 < i4; i4 = 3) {
                    long j6 = j5;
                    int read = ((u51) mi4Var.b).read(bArr, i3, 3 - i3);
                    if (read <= 0) {
                        throw new EOFException();
                    }
                    i3 += read;
                    j5 = j6;
                }
                long j7 = j5;
                String str5 = new String(bArr, "ISO-8859-1");
                if (!"ID3".equals(str5)) {
                    throw new fm5("Invalid ID3 identifier: ".concat(str5));
                }
                byte P = mi4Var.P();
                km5Var.a = P;
                if (P != 2 && P != 3 && P != 4) {
                    throw new fm5(mm9.j(P, "Unsupported ID3v2 version: "));
                }
                byte P2 = mi4Var.P();
                byte P3 = mi4Var.P();
                int R = mi4Var.R();
                int i5 = R + 10;
                km5Var.b = i5;
                if (P == 2) {
                    boolean z2 = (P3 & 128) != 0;
                    km5Var.d = (P3 & 64) != 0;
                    z = z2;
                    b2 = P2;
                } else {
                    boolean z3 = (P3 & 128) != 0;
                    if ((P3 & 64) != 0) {
                        z = z3;
                        if (P == 3) {
                            int Q = mi4Var.Q();
                            mi4Var.P();
                            mi4Var.P();
                            mi4Var.Q();
                            b2 = P2;
                            b3 = P3;
                            mi4Var.S(Q - 6);
                        } else {
                            b2 = P2;
                            b3 = P3;
                            mi4Var.S(mi4Var.R() - 4);
                        }
                    } else {
                        z = z3;
                        b2 = P2;
                        b3 = P3;
                    }
                    if (P >= 4 && (b3 & 16) != 0) {
                        km5Var.c = (byte) 10;
                        int i6 = R + 20;
                        km5Var.b = i6;
                        i = 10;
                        i2 = i6;
                        int i7 = (int) (u51Var.b - j7);
                        jm5Var.a = "ID3";
                        String.format("2.%d.%d", Integer.valueOf(P), Integer.valueOf(b2));
                        if (!km5Var.d) {
                            throw new fm5("Tag compression is not supported");
                        }
                        if (P >= 4 || !z) {
                            km5Var = km5Var;
                            logger = logger2;
                            vn3Var = new vn3(dm6Var, i7, (i2 - i7) - i, km5Var);
                        } else {
                            int i8 = i2 - i7;
                            byte[] bArr2 = new byte[i8];
                            int i9 = 0;
                            while (i9 < i8) {
                                int read2 = dm6Var.read(bArr2, i9, i8 - i9);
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
                            vn3Var = new vn3(new ByteArrayInputStream(bArr2, 0, i10), i7, i10, km5Var);
                            logger = logger2;
                        }
                        mi4 mi4Var2 = (mi4) vn3Var.d;
                        c79 c79Var2 = (c79) vn3Var.b;
                        while (true) {
                            try {
                                if (c79Var2.e() <= 10) {
                                    c79Var = c79Var2;
                                    break;
                                }
                                im5 im5Var = new im5(vn3Var);
                                String str6 = im5Var.a;
                                int i12 = im5Var.c;
                                c79Var = c79Var2;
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
                                    } catch (fm5 e) {
                                        e = e;
                                        if (logger.isLoggable(level)) {
                                            logger.log(level, "ID3 exception occured: " + e.getMessage());
                                        }
                                        mi4Var2.S(c79Var.e());
                                        b4 = km5Var.c;
                                        if (b4 > 0) {
                                        }
                                        this.f = jm5Var.f;
                                        this.e = jm5Var.e;
                                        this.d = jm5Var.d;
                                        this.i = jm5Var.i;
                                        this.o = jm5Var.o;
                                        this.p = jm5Var.p;
                                        this.m = jm5Var.m;
                                        this.l = jm5Var.l;
                                        this.k = jm5Var.k;
                                        this.b = jm5Var.b;
                                        this.h = jm5Var.h;
                                        this.n = jm5Var.n;
                                        this.c = jm5Var.c;
                                        this.j = jm5Var.j;
                                        this.g = jm5Var.g;
                                        j2 = this.b;
                                        if (j2 > 0) {
                                        }
                                        try {
                                            h21 h21Var = new h21();
                                            h21Var.a = j - 128;
                                            this.b = b(dm6Var, j, h21Var);
                                        } catch (zl6 e2) {
                                            Logger logger3 = r;
                                            if (logger3.isLoggable(level)) {
                                                logger3.log(level, "Could not determine MP3 duration", (Throwable) e2);
                                            }
                                        }
                                        if (this.c == null) {
                                        }
                                        j3 = dm6Var.b;
                                        j4 = j - 128;
                                        if (j3 <= j4) {
                                        }
                                    }
                                }
                                if (i12 <= c79Var.e()) {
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
                                    mi4Var2.S(i12);
                                    c79Var2 = c79Var;
                                } else if (logger.isLoggable(level)) {
                                    logger.log(level, "ID3 frame claims to extend frames area");
                                }
                            } catch (fm5 e3) {
                                e = e3;
                                c79Var = c79Var2;
                            }
                        }
                        mi4Var2.S(c79Var.e());
                        b4 = km5Var.c;
                        if (b4 > 0) {
                            dm6Var.skip(b4);
                        }
                    }
                }
                i2 = i5;
                i = 0;
                int i72 = (int) (u51Var.b - j7);
                jm5Var.a = "ID3";
                String.format("2.%d.%d", Integer.valueOf(P), Integer.valueOf(b2));
                if (!km5Var.d) {
                }
            }
            this.f = jm5Var.f;
            this.e = jm5Var.e;
            this.d = jm5Var.d;
            this.i = jm5Var.i;
            this.o = jm5Var.o;
            this.p = jm5Var.p;
            this.m = jm5Var.m;
            this.l = jm5Var.l;
            this.k = jm5Var.k;
            this.b = jm5Var.b;
            this.h = jm5Var.h;
            this.n = jm5Var.n;
            this.c = jm5Var.c;
            this.j = jm5Var.j;
            this.g = jm5Var.g;
        }
        j2 = this.b;
        if (j2 > 0 || j2 >= 3600000) {
            h21 h21Var2 = new h21();
            h21Var2.a = j - 128;
            this.b = b(dm6Var, j, h21Var2);
        }
        if (this.c == null && this.f != null && this.d != null) {
            return;
        }
        j3 = dm6Var.b;
        j4 = j - 128;
        if (j3 <= j4) {
            return;
        }
        long j8 = j4 - j3;
        long j9 = 0;
        while (j9 < j8) {
            long skip = dm6Var.skip(j8 - j9);
            if (skip <= 0) {
                throw new EOFException();
            }
            j9 += skip;
        }
        if (!dm5.c(bufferedInputStream)) {
            return;
        }
        if (dm5.c(bufferedInputStream)) {
            byte[] bArr3 = new byte[128];
            int i15 = 0;
            while (i15 < 128) {
                int read3 = bufferedInputStream.read(bArr3, i15, 128 - i15);
                if (read3 <= 0) {
                    throw new EOFException();
                }
                i15 += read3;
            }
            str3 = dm5.b(3, 30, bArr3);
            str4 = dm5.b(33, 30, bArr3);
            String b6 = dm5.b(63, 30, bArr3);
            try {
                s = Short.parseShort(dm5.b(93, 4, bArr3));
            } catch (NumberFormatException unused) {
                s = 0;
            }
            str = dm5.b(97, 30, bArr3);
            int b7 = of4.b(bArr3[127]);
            r2 = b7 != 0 ? of4.d(b7) : null;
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

    /* JADX WARN: Code restructure failed: missing block: B:160:0x00db, code lost:
    
        if ((((r8[4] & 255) << 8) | (r8[5] & 255)) != r13.a) goto L77;
     */
    /* JADX WARN: Code restructure failed: missing block: B:212:0x004e, code lost:
    
        r22 = 1;
        r20 = 3;
        r21 = 5;
     */
    /* JADX WARN: Code restructure failed: missing block: B:215:0x0162, code lost:
    
        r24 = r4 ? 1 : 0;
        r19 = 2;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:103:0x032f  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x0326 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:148:0x0355  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x016b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static long b(dm6 dm6Var, long j, h21 h21Var) {
        int[][] iArr;
        int i;
        int i2;
        int i3;
        int i4;
        char c;
        int i5;
        ap4 ap4Var;
        int i6;
        int i7;
        int read;
        int i8;
        long j2;
        int i9;
        bm6 bm6Var;
        byte b;
        int read2;
        h21 h21Var2 = h21Var;
        int i10 = -1;
        int read3 = h21Var2.a(dm6Var) ? -1 : dm6Var.read();
        boolean z = 0;
        int i11 = 0;
        while (true) {
            byte b2 = 7;
            iArr = bm6.m;
            i = 4;
            if (read3 == -1) {
                break;
            }
            if (i11 == 255 && (read3 & nr7.A3) == 224) {
                dm6Var.mark(2);
                int read4 = h21Var2.a(dm6Var) ? -1 : dm6Var.read();
                if (read4 == -1) {
                    break;
                }
                if (h21Var2.a(dm6Var)) {
                    i3 = 2;
                    read2 = -1;
                } else {
                    i3 = 2;
                    read2 = dm6Var.read();
                }
                if (read2 != -1) {
                    bm6 bm6Var2 = new bm6(read3, read4, read2);
                    dm6Var.reset();
                    dm6Var.mark(bm6Var2.b() + 2);
                    int b3 = bm6Var2.b();
                    byte[] bArr = new byte[b3];
                    bArr[z ? 1 : 0] = -1;
                    c = 3;
                    bArr[1] = (byte) read3;
                    int i12 = b3 - 2;
                    int i13 = z ? 1 : 0;
                    while (i13 < i12) {
                        i5 = 5;
                        try {
                            int read5 = dm6Var.read(bArr, i3 + i13, i12 - i13);
                            if (read5 <= 0) {
                                throw new EOFException();
                            }
                            i13 += read5;
                        } catch (EOFException unused) {
                            i2 = z ? 1 : 0;
                            i4 = 1;
                            ap4Var = null;
                            if (ap4Var != null) {
                            }
                        }
                    }
                    i5 = 5;
                    ap4Var = new ap4(bm6Var2, bArr, z, b2);
                    if (bm6Var2.g == 0 && bm6Var2.b == 1) {
                        am6 am6Var = new am6();
                        am6Var.a = (short) -1;
                        am6Var.a(bArr[i3]);
                        am6Var.a(bArr[3]);
                        i4 = 1;
                        int i14 = iArr[bm6Var2.e][bm6Var2.a];
                        int i15 = z ? 1 : 0;
                        int i16 = z;
                        while (i15 < i14) {
                            am6Var.a(bArr[i15 + 6]);
                            i15++;
                            i16 = i16;
                        }
                        i2 = i16;
                    } else {
                        i2 = z ? 1 : 0;
                        i4 = 1;
                    }
                    int read6 = h21Var2.a(dm6Var) ? -1 : dm6Var.read();
                    int read7 = h21Var2.a(dm6Var) ? -1 : dm6Var.read();
                    if (read6 == -1 || read7 == -1) {
                        break;
                    }
                    if (read6 == 255 && (read7 & nr7.c4) == (read3 & nr7.c4)) {
                        int read8 = h21Var2.a(dm6Var) ? -1 : dm6Var.read();
                        int read9 = h21Var2.a(dm6Var) ? -1 : dm6Var.read();
                        if (read8 == -1 || read9 == -1) {
                            break;
                        }
                        if (new bm6(read7, read8, read9).d(bm6Var2)) {
                            dm6Var.reset();
                            long j3 = i12;
                            long j4 = 0;
                            while (j4 < j3) {
                                long skip = dm6Var.skip(j3 - j4);
                                if (skip <= 0) {
                                    throw new EOFException();
                                }
                                j4 += skip;
                            }
                        }
                    }
                    dm6Var.reset();
                } else {
                    i2 = z ? 1 : 0;
                    break;
                }
            } else {
                i2 = z ? 1 : 0;
            }
            i11 = read3;
            read3 = h21Var2.a(dm6Var) ? -1 : dm6Var.read();
            z = i2;
        }
        if (ap4Var != null) {
            throw new zl6("No audio frame");
        }
        byte[] bArr2 = (byte[]) ap4Var.b;
        bm6 bm6Var3 = (bm6) ap4Var.c;
        int i17 = iArr[bm6Var3.e][bm6Var3.a];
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
            return bm6Var3.c(i6 * bArr2.length);
        }
        long length = dm6Var.b - bArr2.length;
        long length2 = bArr2.length;
        int a = bm6Var3.a();
        long j5 = a;
        int c2 = 10000 / ((int) bm6Var3.c(bm6Var3.b()));
        int i19 = i4;
        ap4 ap4Var2 = ap4Var;
        int i20 = i2;
        while (true) {
            bm6 bm6Var4 = (bm6) ap4Var2.c;
            if (i19 == c2 && i20 == 0 && j > 0) {
                return bm6Var4.c(j - length);
            }
            dm6Var.mark(i);
            if (h21Var2.a(dm6Var)) {
                i7 = i;
                read = i10;
            } else {
                i7 = i;
                read = dm6Var.read();
            }
            int read10 = h21Var2.a(dm6Var) ? i10 : dm6Var.read();
            if (read == i10 || read10 == i10) {
                i8 = c2;
            } else {
                if (read == 255 && (read10 & nr7.A3) == 224) {
                    int read11 = h21Var2.a(dm6Var) ? -1 : dm6Var.read();
                    int read12 = h21Var2.a(dm6Var) ? -1 : dm6Var.read();
                    i8 = c2;
                    if (read11 != -1 && read12 != -1) {
                        try {
                            bm6Var = new bm6(read10, read11, read12);
                            j2 = length;
                            i9 = i5;
                        } catch (zl6 e) {
                            int i21 = dm6Var.d + 1;
                            dm6Var.d = i21;
                            j2 = length;
                            i9 = i5;
                            if (i21 > i9) {
                                throw e;
                            }
                            bm6Var = null;
                        }
                        if (bm6Var != null && bm6Var.d(bm6Var4)) {
                            int b4 = bm6Var.b();
                            byte[] bArr3 = new byte[b4];
                            bArr3[i2] = (byte) read;
                            bArr3[i4] = (byte) read10;
                            bArr3[i3] = (byte) read11;
                            bArr3[c] = (byte) read12;
                            int i22 = b4 - 4;
                            int i23 = i2;
                            while (i23 < i22) {
                                try {
                                    int read13 = dm6Var.read(bArr3, i7 + i23, i22 - i23);
                                    if (read13 <= 0) {
                                        throw new EOFException();
                                    }
                                    i23 += read13;
                                } catch (EOFException unused2) {
                                }
                            }
                            ap4Var2 = new ap4(bm6Var, bArr3, i2, (byte) 7);
                            if (ap4Var2 == null) {
                                return (((length2 * 1000) * i19) << c) / j5;
                            }
                            int a2 = ((bm6) ap4Var2.c).a();
                            if (a2 != a) {
                                i20 = i4;
                            }
                            j5 += a2;
                            length2 += ((byte[]) ap4Var2.b).length;
                            i19++;
                            h21Var2 = h21Var;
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
                dm6Var.reset();
                ap4Var2 = null;
                if (ap4Var2 == null) {
                }
            }
            j2 = length;
            i9 = i5;
            ap4Var2 = null;
            if (ap4Var2 == null) {
            }
        }
    }
}
