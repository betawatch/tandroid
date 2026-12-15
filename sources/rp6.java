// default package

import java.io.BufferedInputStream;
import java.io.ByteArrayInputStream;
import java.io.EOFException;
import java.io.FilterInputStream;
import java.util.logging.Level;
import java.util.logging.Logger;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class rp6 extends o10 {
    public static final Logger r = Logger.getLogger(rp6.class.getName());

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
    public rp6(BufferedInputStream bufferedInputStream, long j) {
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
        rb9 rb9Var;
        byte b4;
        Level level = Level.FINEST;
        this.a = "MP3";
        sp6 sp6Var = new sp6(bufferedInputStream);
        sp6Var.d = 0;
        if (up5.b(sp6Var)) {
            Logger logger2 = up5.s;
            up5 up5Var = new up5();
            if (up5.b(sp6Var)) {
                u61 u61Var = new u61((FilterInputStream) sp6Var);
                vp5 vp5Var = new vp5();
                vp5Var.a = 0;
                vp5Var.b = 0;
                vp5Var.c = (byte) 0;
                long j5 = u61Var.b;
                yl4 yl4Var = new yl4((Object) u61Var, (byte) 9);
                byte[] bArr = new byte[3];
                int i3 = 0;
                for (int i4 = 3; i3 < i4; i4 = 3) {
                    long j6 = j5;
                    int read = ((u61) yl4Var.b).read(bArr, i3, 3 - i3);
                    if (read <= 0) {
                        throw new EOFException();
                    }
                    i3 += read;
                    j5 = j6;
                }
                long j7 = j5;
                String str5 = new String(bArr, "ISO-8859-1");
                if (!"ID3".equals(str5)) {
                    throw new qp5("Invalid ID3 identifier: ".concat(str5));
                }
                byte G = yl4Var.G();
                vp5Var.a = G;
                if (G != 2 && G != 3 && G != 4) {
                    throw new qp5(ss9.j(G, "Unsupported ID3v2 version: "));
                }
                byte G2 = yl4Var.G();
                byte G3 = yl4Var.G();
                int N = yl4Var.N();
                int i5 = N + 10;
                vp5Var.b = i5;
                if (G == 2) {
                    boolean z2 = (G3 & 128) != 0;
                    vp5Var.d = (G3 & 64) != 0;
                    z = z2;
                    b2 = G2;
                } else {
                    boolean z3 = (G3 & 128) != 0;
                    if ((G3 & 64) != 0) {
                        z = z3;
                        if (G == 3) {
                            int M = yl4Var.M();
                            yl4Var.G();
                            yl4Var.G();
                            yl4Var.M();
                            b2 = G2;
                            b3 = G3;
                            yl4Var.P(M - 6);
                        } else {
                            b2 = G2;
                            b3 = G3;
                            yl4Var.P(yl4Var.N() - 4);
                        }
                    } else {
                        z = z3;
                        b2 = G2;
                        b3 = G3;
                    }
                    if (G >= 4 && (b3 & 16) != 0) {
                        vp5Var.c = (byte) 10;
                        int i6 = N + 20;
                        vp5Var.b = i6;
                        i = 10;
                        i2 = i6;
                        int i7 = (int) (u61Var.b - j7);
                        up5Var.a = "ID3";
                        String.format("2.%d.%d", Integer.valueOf(G), Integer.valueOf(b2));
                        if (!vp5Var.d) {
                            throw new qp5("Tag compression is not supported");
                        }
                        if (G >= 4 || !z) {
                            vp5Var = vp5Var;
                            logger = logger2;
                            lp3Var = new lp3(sp6Var, i7, (i2 - i7) - i, vp5Var);
                        } else {
                            int i8 = i2 - i7;
                            byte[] bArr2 = new byte[i8];
                            int i9 = 0;
                            while (i9 < i8) {
                                int read2 = sp6Var.read(bArr2, i9, i8 - i9);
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
                            lp3Var = new lp3(new ByteArrayInputStream(bArr2, 0, i10), i7, i10, vp5Var);
                            logger = logger2;
                        }
                        yl4 yl4Var2 = (yl4) lp3Var.d;
                        rb9 rb9Var2 = (rb9) lp3Var.b;
                        while (true) {
                            try {
                                if (rb9Var2.e() <= 10) {
                                    rb9Var = rb9Var2;
                                    break;
                                }
                                tp5 tp5Var = new tp5(lp3Var);
                                String str6 = tp5Var.a;
                                int i12 = tp5Var.c;
                                rb9Var = rb9Var2;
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
                                    } catch (qp5 e) {
                                        e = e;
                                        if (logger.isLoggable(level)) {
                                            logger.log(level, "ID3 exception occured: " + e.getMessage());
                                        }
                                        yl4Var2.P(rb9Var.e());
                                        b4 = vp5Var.c;
                                        if (b4 > 0) {
                                        }
                                        this.f = up5Var.f;
                                        this.e = up5Var.e;
                                        this.d = up5Var.d;
                                        this.i = up5Var.i;
                                        this.o = up5Var.o;
                                        this.p = up5Var.p;
                                        this.m = up5Var.m;
                                        this.l = up5Var.l;
                                        this.k = up5Var.k;
                                        this.b = up5Var.b;
                                        this.h = up5Var.h;
                                        this.n = up5Var.n;
                                        this.c = up5Var.c;
                                        this.j = up5Var.j;
                                        this.g = up5Var.g;
                                        j2 = this.b;
                                        if (j2 > 0) {
                                        }
                                        try {
                                            e31 e31Var = new e31();
                                            e31Var.a = j - 128;
                                            this.b = b(sp6Var, j, e31Var);
                                        } catch (op6 e2) {
                                            Logger logger3 = r;
                                            if (logger3.isLoggable(level)) {
                                                logger3.log(level, "Could not determine MP3 duration", (Throwable) e2);
                                            }
                                        }
                                        if (this.c == null) {
                                        }
                                        j3 = sp6Var.b;
                                        j4 = j - 128;
                                        if (j3 <= j4) {
                                        }
                                    }
                                }
                                if (i12 <= rb9Var.e()) {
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
                                    yl4Var2.P(i12);
                                    rb9Var2 = rb9Var;
                                } else if (logger.isLoggable(level)) {
                                    logger.log(level, "ID3 frame claims to extend frames area");
                                }
                            } catch (qp5 e3) {
                                e = e3;
                                rb9Var = rb9Var2;
                            }
                        }
                        yl4Var2.P(rb9Var.e());
                        b4 = vp5Var.c;
                        if (b4 > 0) {
                            sp6Var.skip(b4);
                        }
                    }
                }
                i2 = i5;
                i = 0;
                int i72 = (int) (u61Var.b - j7);
                up5Var.a = "ID3";
                String.format("2.%d.%d", Integer.valueOf(G), Integer.valueOf(b2));
                if (!vp5Var.d) {
                }
            }
            this.f = up5Var.f;
            this.e = up5Var.e;
            this.d = up5Var.d;
            this.i = up5Var.i;
            this.o = up5Var.o;
            this.p = up5Var.p;
            this.m = up5Var.m;
            this.l = up5Var.l;
            this.k = up5Var.k;
            this.b = up5Var.b;
            this.h = up5Var.h;
            this.n = up5Var.n;
            this.c = up5Var.c;
            this.j = up5Var.j;
            this.g = up5Var.g;
        }
        j2 = this.b;
        if (j2 > 0 || j2 >= 3600000) {
            e31 e31Var2 = new e31();
            e31Var2.a = j - 128;
            this.b = b(sp6Var, j, e31Var2);
        }
        if (this.c == null && this.f != null && this.d != null) {
            return;
        }
        j3 = sp6Var.b;
        j4 = j - 128;
        if (j3 <= j4) {
            return;
        }
        long j8 = j4 - j3;
        long j9 = 0;
        while (j9 < j8) {
            long skip = sp6Var.skip(j8 - j9);
            if (skip <= 0) {
                throw new EOFException();
            }
            j9 += skip;
        }
        if (!op5.c(bufferedInputStream)) {
            return;
        }
        if (op5.c(bufferedInputStream)) {
            byte[] bArr3 = new byte[128];
            int i15 = 0;
            while (i15 < 128) {
                int read3 = bufferedInputStream.read(bArr3, i15, 128 - i15);
                if (read3 <= 0) {
                    throw new EOFException();
                }
                i15 += read3;
            }
            str3 = op5.b(3, 30, bArr3);
            str4 = op5.b(33, 30, bArr3);
            String b6 = op5.b(63, 30, bArr3);
            try {
                s = Short.parseShort(op5.b(93, 4, bArr3));
            } catch (NumberFormatException unused) {
                s = 0;
            }
            str = op5.b(97, 30, bArr3);
            int b7 = jo4.b(bArr3[127]);
            r2 = b7 != 0 ? jo4.e(b7) : null;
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
    public static long b(sp6 sp6Var, long j, e31 e31Var) {
        int[][] iArr;
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        char c;
        int i6;
        yt4 yt4Var;
        int i7;
        int i8;
        int read;
        int i9;
        qp6 qp6Var;
        byte b;
        int read2;
        e31 e31Var2 = e31Var;
        int i10 = -1;
        int read3 = e31Var2.a(sp6Var) ? -1 : sp6Var.read();
        boolean z = 0;
        int i11 = 0;
        while (true) {
            iArr = qp6.m;
            byte b2 = 6;
            i = 4;
            i2 = uv7.d4;
            if (read3 == -1) {
                break;
            }
            if (i11 == 255 && (read3 & uv7.A3) == 224) {
                sp6Var.mark(2);
                int read4 = e31Var2.a(sp6Var) ? -1 : sp6Var.read();
                if (read4 == -1) {
                    break;
                }
                if (e31Var2.a(sp6Var)) {
                    i4 = 2;
                    read2 = -1;
                } else {
                    i4 = 2;
                    read2 = sp6Var.read();
                }
                if (read2 != -1) {
                    qp6 qp6Var2 = new qp6(read3, read4, read2);
                    sp6Var.reset();
                    sp6Var.mark(qp6Var2.b() + 2);
                    int b3 = qp6Var2.b();
                    byte[] bArr = new byte[b3];
                    bArr[z ? 1 : 0] = -1;
                    c = 3;
                    bArr[1] = (byte) read3;
                    int i12 = b3 - 2;
                    int i13 = z ? 1 : 0;
                    while (i13 < i12) {
                        i6 = 5;
                        try {
                            int read5 = sp6Var.read(bArr, i4 + i13, i12 - i13);
                            if (read5 <= 0) {
                                throw new EOFException();
                            }
                            i13 += read5;
                        } catch (EOFException unused) {
                            i3 = z ? 1 : 0;
                            i5 = 1;
                            yt4Var = null;
                            if (yt4Var != null) {
                            }
                        }
                    }
                    i6 = 5;
                    yt4Var = new yt4(qp6Var2, bArr, z, b2);
                    if (qp6Var2.g == 0 && qp6Var2.b == 1) {
                        pp6 pp6Var = new pp6();
                        pp6Var.a = (short) -1;
                        pp6Var.a(bArr[i4]);
                        pp6Var.a(bArr[3]);
                        i5 = 1;
                        int i14 = iArr[qp6Var2.e][qp6Var2.a];
                        int i15 = z ? 1 : 0;
                        int i16 = z;
                        while (i15 < i14) {
                            pp6Var.a(bArr[i15 + 6]);
                            i15++;
                            i16 = i16;
                        }
                        i3 = i16;
                    } else {
                        i3 = z ? 1 : 0;
                        i5 = 1;
                    }
                    int read6 = e31Var2.a(sp6Var) ? -1 : sp6Var.read();
                    int read7 = e31Var2.a(sp6Var) ? -1 : sp6Var.read();
                    if (read6 == -1 || read7 == -1) {
                        break;
                    }
                    if (read6 == 255 && (read7 & uv7.c4) == (read3 & uv7.c4)) {
                        int read8 = e31Var2.a(sp6Var) ? -1 : sp6Var.read();
                        int read9 = e31Var2.a(sp6Var) ? -1 : sp6Var.read();
                        if (read8 == -1 || read9 == -1) {
                            break;
                        }
                        if (new qp6(read7, read8, read9).d(qp6Var2)) {
                            sp6Var.reset();
                            long j2 = i12;
                            long j3 = 0;
                            while (j3 < j2) {
                                long skip = sp6Var.skip(j2 - j3);
                                if (skip <= 0) {
                                    throw new EOFException();
                                }
                                j3 += skip;
                            }
                        }
                    }
                    sp6Var.reset();
                } else {
                    i3 = z ? 1 : 0;
                    break;
                }
            } else {
                i3 = z ? 1 : 0;
            }
            i11 = read3;
            read3 = e31Var2.a(sp6Var) ? -1 : sp6Var.read();
            z = i3;
        }
        if (yt4Var != null) {
            throw new op6("No audio frame");
        }
        byte[] bArr2 = (byte[]) yt4Var.b;
        qp6 qp6Var3 = (qp6) yt4Var.c;
        int i17 = iArr[qp6Var3.e][qp6Var3.a];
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
            return qp6Var3.c(i7 * bArr2.length);
        }
        long length = sp6Var.b - bArr2.length;
        long length2 = bArr2.length;
        int a = qp6Var3.a();
        long j4 = a;
        int c2 = 10000 / ((int) qp6Var3.c(qp6Var3.b()));
        yt4 yt4Var2 = yt4Var;
        int i19 = i5;
        int i20 = i3;
        while (true) {
            qp6 qp6Var4 = (qp6) yt4Var2.c;
            if (i19 == c2 && i20 == 0 && j > 0) {
                return qp6Var4.c(j - length);
            }
            sp6Var.mark(i);
            if (e31Var2.a(sp6Var)) {
                i8 = i;
                read = i10;
            } else {
                i8 = i;
                read = sp6Var.read();
            }
            int read10 = e31Var2.a(sp6Var) ? i10 : sp6Var.read();
            if (read != i10 && read10 != i10) {
                if (read == i2 && (read10 & uv7.A3) == 224) {
                    int read11 = e31Var2.a(sp6Var) ? i10 : sp6Var.read();
                    int read12 = e31Var2.a(sp6Var) ? i10 : sp6Var.read();
                    if (read11 != i10 && read12 != i10) {
                        try {
                            qp6Var = new qp6(read10, read11, read12);
                            i9 = c2;
                        } catch (op6 e) {
                            int i21 = sp6Var.d + 1;
                            sp6Var.d = i21;
                            i9 = c2;
                            if (i21 > i6) {
                                throw e;
                            }
                            qp6Var = null;
                        }
                        if (qp6Var != null && qp6Var.d(qp6Var4)) {
                            int b4 = qp6Var.b();
                            byte[] bArr3 = new byte[b4];
                            bArr3[i3] = (byte) read;
                            bArr3[i5] = (byte) read10;
                            bArr3[i4] = (byte) read11;
                            bArr3[c] = (byte) read12;
                            int i22 = b4 - 4;
                            int i23 = i3;
                            while (i23 < i22) {
                                try {
                                    int read13 = sp6Var.read(bArr3, i8 + i23, i22 - i23);
                                    if (read13 <= 0) {
                                        throw new EOFException();
                                    }
                                    i23 += read13;
                                } catch (EOFException unused2) {
                                }
                            }
                            yt4Var2 = new yt4(qp6Var, bArr3, i3, (byte) 6);
                            if (yt4Var2 == null) {
                                return (((length2 * 1000) * i19) << c) / j4;
                            }
                            int a2 = ((qp6) yt4Var2.c).a();
                            if (a2 != a) {
                                i20 = i5;
                            }
                            j4 += a2;
                            length2 += ((byte[]) yt4Var2.b).length;
                            i19++;
                            e31Var2 = e31Var;
                            i = i8;
                            c2 = i9;
                            i10 = -1;
                            i2 = uv7.d4;
                            i6 = 5;
                            i3 = 0;
                        }
                    }
                } else {
                    i9 = c2;
                }
                sp6Var.reset();
                yt4Var2 = null;
                if (yt4Var2 == null) {
                }
            }
            i9 = c2;
            yt4Var2 = null;
            if (yt4Var2 == null) {
            }
        }
    }
}
