// default package

import java.io.BufferedInputStream;
import java.io.ByteArrayInputStream;
import java.io.EOFException;
import java.io.FilterInputStream;
import java.util.logging.Level;
import java.util.logging.Logger;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class tp6 extends h20 {
    public static final Logger r = Logger.getLogger(tp6.class.getName());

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
    public tp6(BufferedInputStream bufferedInputStream, long j) {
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
        bl2 bl2Var;
        Logger logger;
        bb9 bb9Var;
        byte b4;
        Level level = Level.FINEST;
        this.a = "MP3";
        up6 up6Var = new up6(bufferedInputStream);
        up6Var.d = 0;
        if (vp5.b(up6Var)) {
            Logger logger2 = vp5.s;
            vp5 vp5Var = new vp5();
            if (vp5.b(up6Var)) {
                b71 b71Var = new b71((FilterInputStream) up6Var);
                wp5 wp5Var = new wp5();
                wp5Var.a = 0;
                wp5Var.b = 0;
                wp5Var.c = (byte) 0;
                long j5 = b71Var.b;
                mk4 mk4Var = new mk4(b71Var);
                byte[] bArr = new byte[3];
                int i3 = 0;
                for (int i4 = 3; i3 < i4; i4 = 3) {
                    long j6 = j5;
                    int read = ((b71) mk4Var.a).read(bArr, i3, 3 - i3);
                    if (read <= 0) {
                        throw new EOFException();
                    }
                    i3 += read;
                    j5 = j6;
                }
                long j7 = j5;
                String str5 = new String(bArr, "ISO-8859-1");
                if (!"ID3".equals(str5)) {
                    throw new rp5("Invalid ID3 identifier: ".concat(str5));
                }
                byte c2 = mk4Var.c2();
                wp5Var.a = c2;
                if (c2 != 2 && c2 != 3 && c2 != 4) {
                    throw new rp5(emb.j(c2, "Unsupported ID3v2 version: "));
                }
                byte c22 = mk4Var.c2();
                byte c23 = mk4Var.c2();
                int m2 = mk4Var.m2();
                int i5 = m2 + 10;
                wp5Var.b = i5;
                if (c2 == 2) {
                    boolean z2 = (c23 & 128) != 0;
                    wp5Var.d = (c23 & 64) != 0;
                    z = z2;
                    b2 = c22;
                } else {
                    boolean z3 = (c23 & 128) != 0;
                    if ((c23 & 64) != 0) {
                        z = z3;
                        if (c2 == 3) {
                            int j22 = mk4Var.j2();
                            mk4Var.c2();
                            mk4Var.c2();
                            mk4Var.j2();
                            b2 = c22;
                            b3 = c23;
                            mk4Var.n2(j22 - 6);
                        } else {
                            b2 = c22;
                            b3 = c23;
                            mk4Var.n2(mk4Var.m2() - 4);
                        }
                    } else {
                        z = z3;
                        b2 = c22;
                        b3 = c23;
                    }
                    if (c2 >= 4 && (b3 & 16) != 0) {
                        wp5Var.c = (byte) 10;
                        int i6 = m2 + 20;
                        wp5Var.b = i6;
                        i = 10;
                        i2 = i6;
                        int i7 = (int) (b71Var.b - j7);
                        vp5Var.a = "ID3";
                        String.format("2.%d.%d", Integer.valueOf(c2), Integer.valueOf(b2));
                        if (!wp5Var.d) {
                            throw new rp5("Tag compression is not supported");
                        }
                        if (c2 >= 4 || !z) {
                            wp5Var = wp5Var;
                            logger = logger2;
                            bl2Var = new bl2(up6Var, i7, (i2 - i7) - i, wp5Var);
                        } else {
                            int i8 = i2 - i7;
                            byte[] bArr2 = new byte[i8];
                            int i9 = 0;
                            while (i9 < i8) {
                                int read2 = up6Var.read(bArr2, i9, i8 - i9);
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
                            bl2Var = new bl2(new ByteArrayInputStream(bArr2, 0, i10), i7, i10, wp5Var);
                            logger = logger2;
                        }
                        mk4 mk4Var2 = (mk4) bl2Var.d;
                        bb9 bb9Var2 = (bb9) bl2Var.b;
                        while (true) {
                            try {
                                if (bb9Var2.f() <= 10) {
                                    bb9Var = bb9Var2;
                                    break;
                                }
                                up5 up5Var = new up5(bl2Var);
                                String str6 = up5Var.a;
                                int i12 = up5Var.c;
                                bb9Var = bb9Var2;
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
                                    } catch (rp5 e) {
                                        e = e;
                                        if (logger.isLoggable(level)) {
                                            logger.log(level, "ID3 exception occured: " + e.getMessage());
                                        }
                                        mk4Var2.n2(bb9Var.f());
                                        b4 = wp5Var.c;
                                        if (b4 > 0) {
                                        }
                                        this.f = vp5Var.f;
                                        this.e = vp5Var.e;
                                        this.d = vp5Var.d;
                                        this.i = vp5Var.i;
                                        this.o = vp5Var.o;
                                        this.p = vp5Var.p;
                                        this.m = vp5Var.m;
                                        this.l = vp5Var.l;
                                        this.k = vp5Var.k;
                                        this.b = vp5Var.b;
                                        this.h = vp5Var.h;
                                        this.n = vp5Var.n;
                                        this.c = vp5Var.c;
                                        this.j = vp5Var.j;
                                        this.g = vp5Var.g;
                                        j2 = this.b;
                                        if (j2 > 0) {
                                        }
                                        try {
                                            o31 o31Var = new o31();
                                            o31Var.a = j - 128;
                                            this.b = b(up6Var, j, o31Var);
                                        } catch (qp6 e2) {
                                            Logger logger3 = r;
                                            if (logger3.isLoggable(level)) {
                                                logger3.log(level, "Could not determine MP3 duration", (Throwable) e2);
                                            }
                                        }
                                        if (this.c == null) {
                                        }
                                        j3 = up6Var.b;
                                        j4 = j - 128;
                                        if (j3 <= j4) {
                                        }
                                    }
                                }
                                if (i12 <= bb9Var.f()) {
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
                                    mk4Var2.n2(i12);
                                    bb9Var2 = bb9Var;
                                } else if (logger.isLoggable(level)) {
                                    logger.log(level, "ID3 frame claims to extend frames area");
                                }
                            } catch (rp5 e3) {
                                e = e3;
                                bb9Var = bb9Var2;
                            }
                        }
                        mk4Var2.n2(bb9Var.f());
                        b4 = wp5Var.c;
                        if (b4 > 0) {
                            up6Var.skip(b4);
                        }
                    }
                }
                i2 = i5;
                i = 0;
                int i72 = (int) (b71Var.b - j7);
                vp5Var.a = "ID3";
                String.format("2.%d.%d", Integer.valueOf(c2), Integer.valueOf(b2));
                if (!wp5Var.d) {
                }
            }
            this.f = vp5Var.f;
            this.e = vp5Var.e;
            this.d = vp5Var.d;
            this.i = vp5Var.i;
            this.o = vp5Var.o;
            this.p = vp5Var.p;
            this.m = vp5Var.m;
            this.l = vp5Var.l;
            this.k = vp5Var.k;
            this.b = vp5Var.b;
            this.h = vp5Var.h;
            this.n = vp5Var.n;
            this.c = vp5Var.c;
            this.j = vp5Var.j;
            this.g = vp5Var.g;
        }
        j2 = this.b;
        if (j2 > 0 || j2 >= 3600000) {
            o31 o31Var2 = new o31();
            o31Var2.a = j - 128;
            this.b = b(up6Var, j, o31Var2);
        }
        if (this.c == null && this.f != null && this.d != null) {
            return;
        }
        j3 = up6Var.b;
        j4 = j - 128;
        if (j3 <= j4) {
            return;
        }
        long j8 = j4 - j3;
        long j9 = 0;
        while (j9 < j8) {
            long skip = up6Var.skip(j8 - j9);
            if (skip <= 0) {
                throw new EOFException();
            }
            j9 += skip;
        }
        if (!pp5.c(bufferedInputStream)) {
            return;
        }
        if (pp5.c(bufferedInputStream)) {
            byte[] bArr3 = new byte[128];
            int i15 = 0;
            while (i15 < 128) {
                int read3 = bufferedInputStream.read(bArr3, i15, 128 - i15);
                if (read3 <= 0) {
                    throw new EOFException();
                }
                i15 += read3;
            }
            str3 = pp5.b(3, 30, bArr3);
            str4 = pp5.b(33, 30, bArr3);
            String b6 = pp5.b(63, 30, bArr3);
            try {
                s = Short.parseShort(pp5.b(93, 4, bArr3));
            } catch (NumberFormatException unused) {
                s = 0;
            }
            str = pp5.b(97, 30, bArr3);
            int d = rh4.d(bArr3[127]);
            r2 = d != 0 ? rh4.g(d) : null;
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
    public static long b(up6 up6Var, long j, o31 o31Var) {
        int[][] iArr;
        int i;
        int i2;
        int i3;
        int i4;
        char c;
        int i5;
        dy3 dy3Var;
        int i6;
        int i7;
        int read;
        int i8;
        long j2;
        int i9;
        sp6 sp6Var;
        byte b;
        int read2;
        o31 o31Var2 = o31Var;
        int i10 = -1;
        int read3 = o31Var2.a(up6Var) ? -1 : up6Var.read();
        boolean z = 0;
        int i11 = 0;
        while (true) {
            byte b2 = 14;
            iArr = sp6.m;
            i = 4;
            if (read3 == -1) {
                break;
            }
            if (i11 == 255 && (read3 & yv7.A3) == 224) {
                up6Var.mark(2);
                int read4 = o31Var2.a(up6Var) ? -1 : up6Var.read();
                if (read4 == -1) {
                    break;
                }
                if (o31Var2.a(up6Var)) {
                    i3 = 2;
                    read2 = -1;
                } else {
                    i3 = 2;
                    read2 = up6Var.read();
                }
                if (read2 != -1) {
                    sp6 sp6Var2 = new sp6(read3, read4, read2);
                    up6Var.reset();
                    up6Var.mark(sp6Var2.b() + 2);
                    int b3 = sp6Var2.b();
                    byte[] bArr = new byte[b3];
                    bArr[z ? 1 : 0] = -1;
                    c = 3;
                    bArr[1] = (byte) read3;
                    int i12 = b3 - 2;
                    int i13 = z ? 1 : 0;
                    while (i13 < i12) {
                        i5 = 5;
                        try {
                            int read5 = up6Var.read(bArr, i3 + i13, i12 - i13);
                            if (read5 <= 0) {
                                throw new EOFException();
                            }
                            i13 += read5;
                        } catch (EOFException unused) {
                            i2 = z ? 1 : 0;
                            i4 = 1;
                            dy3Var = null;
                            if (dy3Var != null) {
                            }
                        }
                    }
                    i5 = 5;
                    dy3Var = new dy3(sp6Var2, bArr, z, b2);
                    if (sp6Var2.g == 0 && sp6Var2.b == 1) {
                        rp6 rp6Var = new rp6();
                        rp6Var.a = (short) -1;
                        rp6Var.a(bArr[i3]);
                        rp6Var.a(bArr[3]);
                        i4 = 1;
                        int i14 = iArr[sp6Var2.e][sp6Var2.a];
                        int i15 = z ? 1 : 0;
                        int i16 = z;
                        while (i15 < i14) {
                            rp6Var.a(bArr[i15 + 6]);
                            i15++;
                            i16 = i16;
                        }
                        i2 = i16;
                    } else {
                        i2 = z ? 1 : 0;
                        i4 = 1;
                    }
                    int read6 = o31Var2.a(up6Var) ? -1 : up6Var.read();
                    int read7 = o31Var2.a(up6Var) ? -1 : up6Var.read();
                    if (read6 == -1 || read7 == -1) {
                        break;
                    }
                    if (read6 == 255 && (read7 & yv7.c4) == (read3 & yv7.c4)) {
                        int read8 = o31Var2.a(up6Var) ? -1 : up6Var.read();
                        int read9 = o31Var2.a(up6Var) ? -1 : up6Var.read();
                        if (read8 == -1 || read9 == -1) {
                            break;
                        }
                        if (new sp6(read7, read8, read9).d(sp6Var2)) {
                            up6Var.reset();
                            long j3 = i12;
                            long j4 = 0;
                            while (j4 < j3) {
                                long skip = up6Var.skip(j3 - j4);
                                if (skip <= 0) {
                                    throw new EOFException();
                                }
                                j4 += skip;
                            }
                        }
                    }
                    up6Var.reset();
                } else {
                    i2 = z ? 1 : 0;
                    break;
                }
            } else {
                i2 = z ? 1 : 0;
            }
            i11 = read3;
            read3 = o31Var2.a(up6Var) ? -1 : up6Var.read();
            z = i2;
        }
        if (dy3Var != null) {
            throw new qp6("No audio frame");
        }
        byte[] bArr2 = (byte[]) dy3Var.b;
        sp6 sp6Var3 = (sp6) dy3Var.c;
        int i17 = iArr[sp6Var3.e][sp6Var3.a];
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
            return sp6Var3.c(i6 * bArr2.length);
        }
        long length = up6Var.b - bArr2.length;
        long length2 = bArr2.length;
        int a = sp6Var3.a();
        long j5 = a;
        int c2 = 10000 / ((int) sp6Var3.c(sp6Var3.b()));
        int i19 = i4;
        dy3 dy3Var2 = dy3Var;
        int i20 = i2;
        while (true) {
            sp6 sp6Var4 = (sp6) dy3Var2.c;
            if (i19 == c2 && i20 == 0 && j > 0) {
                return sp6Var4.c(j - length);
            }
            up6Var.mark(i);
            if (o31Var2.a(up6Var)) {
                i7 = i;
                read = i10;
            } else {
                i7 = i;
                read = up6Var.read();
            }
            int read10 = o31Var2.a(up6Var) ? i10 : up6Var.read();
            if (read == i10 || read10 == i10) {
                i8 = c2;
            } else {
                if (read == 255 && (read10 & yv7.A3) == 224) {
                    int read11 = o31Var2.a(up6Var) ? -1 : up6Var.read();
                    int read12 = o31Var2.a(up6Var) ? -1 : up6Var.read();
                    i8 = c2;
                    if (read11 != -1 && read12 != -1) {
                        try {
                            sp6Var = new sp6(read10, read11, read12);
                            j2 = length;
                            i9 = i5;
                        } catch (qp6 e) {
                            int i21 = up6Var.d + 1;
                            up6Var.d = i21;
                            j2 = length;
                            i9 = i5;
                            if (i21 > i9) {
                                throw e;
                            }
                            sp6Var = null;
                        }
                        if (sp6Var != null && sp6Var.d(sp6Var4)) {
                            int b4 = sp6Var.b();
                            byte[] bArr3 = new byte[b4];
                            bArr3[i2] = (byte) read;
                            bArr3[i4] = (byte) read10;
                            bArr3[i3] = (byte) read11;
                            bArr3[c] = (byte) read12;
                            int i22 = b4 - 4;
                            int i23 = i2;
                            while (i23 < i22) {
                                try {
                                    int read13 = up6Var.read(bArr3, i7 + i23, i22 - i23);
                                    if (read13 <= 0) {
                                        throw new EOFException();
                                    }
                                    i23 += read13;
                                } catch (EOFException unused2) {
                                }
                            }
                            dy3Var2 = new dy3(sp6Var, bArr3, i2, (byte) 14);
                            if (dy3Var2 == null) {
                                return (((length2 * 1000) * i19) << c) / j5;
                            }
                            int a2 = ((sp6) dy3Var2.c).a();
                            if (a2 != a) {
                                i20 = i4;
                            }
                            j5 += a2;
                            length2 += ((byte[]) dy3Var2.b).length;
                            i19++;
                            o31Var2 = o31Var;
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
                up6Var.reset();
                dy3Var2 = null;
                if (dy3Var2 == null) {
                }
            }
            j2 = length;
            i9 = i5;
            dy3Var2 = null;
            if (dy3Var2 == null) {
            }
        }
    }
}
