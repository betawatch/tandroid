// default package

import java.io.BufferedInputStream;
import java.io.ByteArrayInputStream;
import java.io.EOFException;
import java.io.FilterInputStream;
import java.util.logging.Level;
import java.util.logging.Logger;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class so6 extends p10 {
    public static final Logger r = Logger.getLogger(so6.class.getName());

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
    
        r2.d.Y(r2.a.e());
     */
    /* JADX WARN: Code restructure failed: missing block: B:108:0x0252, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:109:0x0253, code lost:
    
        r2.d.Y(r2.a.e());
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
    public so6(BufferedInputStream bufferedInputStream, long j) {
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
        xo3 xo3Var;
        Logger logger;
        ta9 ta9Var;
        byte b4;
        Level level = Level.FINEST;
        this.a = "MP3";
        to6 to6Var = new to6(bufferedInputStream);
        to6Var.d = 0;
        if (vo5.b(to6Var)) {
            Logger logger2 = vo5.s;
            vo5 vo5Var = new vo5();
            if (vo5.b(to6Var)) {
                r61 r61Var = new r61((FilterInputStream) to6Var);
                wo5 wo5Var = new wo5();
                wo5Var.a = 0;
                wo5Var.b = 0;
                wo5Var.c = (byte) 0;
                long j5 = r61Var.b;
                so4 so4Var = new so4((Object) r61Var, (byte) 8);
                byte[] bArr = new byte[3];
                int i3 = 0;
                for (int i4 = 3; i3 < i4; i4 = 3) {
                    long j6 = j5;
                    int read = ((r61) so4Var.b).read(bArr, i3, 3 - i3);
                    if (read <= 0) {
                        throw new EOFException();
                    }
                    i3 += read;
                    j5 = j6;
                }
                long j7 = j5;
                String str5 = new String(bArr, "ISO-8859-1");
                if (!"ID3".equals(str5)) {
                    throw new ro5("Invalid ID3 identifier: ".concat(str5));
                }
                byte K = so4Var.K();
                wo5Var.a = K;
                if (K != 2 && K != 3 && K != 4) {
                    throw new ro5(op9.k(K, "Unsupported ID3v2 version: "));
                }
                byte K2 = so4Var.K();
                byte K3 = so4Var.K();
                int U = so4Var.U();
                int i5 = U + 10;
                wo5Var.b = i5;
                if (K == 2) {
                    boolean z2 = (K3 & 128) != 0;
                    wo5Var.d = (K3 & 64) != 0;
                    z = z2;
                    b2 = K2;
                } else {
                    boolean z3 = (K3 & 128) != 0;
                    if ((K3 & 64) != 0) {
                        z = z3;
                        if (K == 3) {
                            int S = so4Var.S();
                            so4Var.K();
                            so4Var.K();
                            so4Var.S();
                            b2 = K2;
                            b3 = K3;
                            so4Var.Y(S - 6);
                        } else {
                            b2 = K2;
                            b3 = K3;
                            so4Var.Y(so4Var.U() - 4);
                        }
                    } else {
                        z = z3;
                        b2 = K2;
                        b3 = K3;
                    }
                    if (K >= 4 && (b3 & 16) != 0) {
                        wo5Var.c = (byte) 10;
                        int i6 = U + 20;
                        wo5Var.b = i6;
                        i = 10;
                        i2 = i6;
                        int i7 = (int) (r61Var.b - j7);
                        vo5Var.a = "ID3";
                        String.format("2.%d.%d", Integer.valueOf(K), Integer.valueOf(b2));
                        if (!wo5Var.d) {
                            throw new ro5("Tag compression is not supported");
                        }
                        if (K >= 4 || !z) {
                            wo5Var = wo5Var;
                            logger = logger2;
                            xo3Var = new xo3(to6Var, i7, (i2 - i7) - i, wo5Var);
                        } else {
                            int i8 = i2 - i7;
                            byte[] bArr2 = new byte[i8];
                            int i9 = 0;
                            while (i9 < i8) {
                                int read2 = to6Var.read(bArr2, i9, i8 - i9);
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
                            xo3Var = new xo3(new ByteArrayInputStream(bArr2, 0, i10), i7, i10, wo5Var);
                            logger = logger2;
                        }
                        so4 so4Var2 = (so4) xo3Var.d;
                        ta9 ta9Var2 = (ta9) xo3Var.b;
                        while (true) {
                            try {
                                if (ta9Var2.e() <= 10) {
                                    ta9Var = ta9Var2;
                                    break;
                                }
                                uo5 uo5Var = new uo5(xo3Var);
                                String str6 = uo5Var.a;
                                int i12 = uo5Var.c;
                                ta9Var = ta9Var2;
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
                                    } catch (ro5 e) {
                                        e = e;
                                        if (logger.isLoggable(level)) {
                                            logger.log(level, "ID3 exception occured: " + e.getMessage());
                                        }
                                        so4Var2.Y(ta9Var.e());
                                        b4 = wo5Var.c;
                                        if (b4 > 0) {
                                        }
                                        this.f = vo5Var.f;
                                        this.e = vo5Var.e;
                                        this.d = vo5Var.d;
                                        this.i = vo5Var.i;
                                        this.o = vo5Var.o;
                                        this.p = vo5Var.p;
                                        this.m = vo5Var.m;
                                        this.l = vo5Var.l;
                                        this.k = vo5Var.k;
                                        this.b = vo5Var.b;
                                        this.h = vo5Var.h;
                                        this.n = vo5Var.n;
                                        this.c = vo5Var.c;
                                        this.j = vo5Var.j;
                                        this.g = vo5Var.g;
                                        j2 = this.b;
                                        if (j2 > 0) {
                                        }
                                        try {
                                            e31 e31Var = new e31();
                                            e31Var.a = j - 128;
                                            this.b = b(to6Var, j, e31Var);
                                        } catch (po6 e2) {
                                            Logger logger3 = r;
                                            if (logger3.isLoggable(level)) {
                                                logger3.log(level, "Could not determine MP3 duration", (Throwable) e2);
                                            }
                                        }
                                        if (this.c == null) {
                                        }
                                        j3 = to6Var.b;
                                        j4 = j - 128;
                                        if (j3 <= j4) {
                                        }
                                    }
                                }
                                if (i12 <= ta9Var.e()) {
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
                                    so4Var2.Y(i12);
                                    ta9Var2 = ta9Var;
                                } else if (logger.isLoggable(level)) {
                                    logger.log(level, "ID3 frame claims to extend frames area");
                                }
                            } catch (ro5 e3) {
                                e = e3;
                                ta9Var = ta9Var2;
                            }
                        }
                        so4Var2.Y(ta9Var.e());
                        b4 = wo5Var.c;
                        if (b4 > 0) {
                            to6Var.skip(b4);
                        }
                    }
                }
                i2 = i5;
                i = 0;
                int i72 = (int) (r61Var.b - j7);
                vo5Var.a = "ID3";
                String.format("2.%d.%d", Integer.valueOf(K), Integer.valueOf(b2));
                if (!wo5Var.d) {
                }
            }
            this.f = vo5Var.f;
            this.e = vo5Var.e;
            this.d = vo5Var.d;
            this.i = vo5Var.i;
            this.o = vo5Var.o;
            this.p = vo5Var.p;
            this.m = vo5Var.m;
            this.l = vo5Var.l;
            this.k = vo5Var.k;
            this.b = vo5Var.b;
            this.h = vo5Var.h;
            this.n = vo5Var.n;
            this.c = vo5Var.c;
            this.j = vo5Var.j;
            this.g = vo5Var.g;
        }
        j2 = this.b;
        if (j2 > 0 || j2 >= 3600000) {
            e31 e31Var2 = new e31();
            e31Var2.a = j - 128;
            this.b = b(to6Var, j, e31Var2);
        }
        if (this.c == null && this.f != null && this.d != null) {
            return;
        }
        j3 = to6Var.b;
        j4 = j - 128;
        if (j3 <= j4) {
            return;
        }
        long j8 = j4 - j3;
        long j9 = 0;
        while (j9 < j8) {
            long skip = to6Var.skip(j8 - j9);
            if (skip <= 0) {
                throw new EOFException();
            }
            j9 += skip;
        }
        if (!po5.c(bufferedInputStream)) {
            return;
        }
        if (po5.c(bufferedInputStream)) {
            byte[] bArr3 = new byte[128];
            int i15 = 0;
            while (i15 < 128) {
                int read3 = bufferedInputStream.read(bArr3, i15, 128 - i15);
                if (read3 <= 0) {
                    throw new EOFException();
                }
                i15 += read3;
            }
            str3 = po5.b(3, 30, bArr3);
            str4 = po5.b(33, 30, bArr3);
            String b6 = po5.b(63, 30, bArr3);
            try {
                s = Short.parseShort(po5.b(93, 4, bArr3));
            } catch (NumberFormatException unused) {
                s = 0;
            }
            str = po5.b(97, 30, bArr3);
            int b7 = bh4.b(bArr3[127]);
            r2 = b7 != 0 ? bh4.d(b7) : null;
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
    public static long b(to6 to6Var, long j, e31 e31Var) {
        int[][] iArr;
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        char c;
        int i6;
        kt4 kt4Var;
        int i7;
        int i8;
        int read;
        int i9;
        ro6 ro6Var;
        byte b;
        int read2;
        e31 e31Var2 = e31Var;
        int i10 = -1;
        int read3 = e31Var2.a(to6Var) ? -1 : to6Var.read();
        boolean z = 0;
        int i11 = 0;
        while (true) {
            iArr = ro6.m;
            byte b2 = 6;
            i = 4;
            i2 = dv7.d4;
            if (read3 == -1) {
                break;
            }
            if (i11 == 255 && (read3 & dv7.A3) == 224) {
                to6Var.mark(2);
                int read4 = e31Var2.a(to6Var) ? -1 : to6Var.read();
                if (read4 == -1) {
                    break;
                }
                if (e31Var2.a(to6Var)) {
                    i4 = 2;
                    read2 = -1;
                } else {
                    i4 = 2;
                    read2 = to6Var.read();
                }
                if (read2 != -1) {
                    ro6 ro6Var2 = new ro6(read3, read4, read2);
                    to6Var.reset();
                    to6Var.mark(ro6Var2.b() + 2);
                    int b3 = ro6Var2.b();
                    byte[] bArr = new byte[b3];
                    bArr[z ? 1 : 0] = -1;
                    c = 3;
                    bArr[1] = (byte) read3;
                    int i12 = b3 - 2;
                    int i13 = z ? 1 : 0;
                    while (i13 < i12) {
                        i6 = 5;
                        try {
                            int read5 = to6Var.read(bArr, i4 + i13, i12 - i13);
                            if (read5 <= 0) {
                                throw new EOFException();
                            }
                            i13 += read5;
                        } catch (EOFException unused) {
                            i3 = z ? 1 : 0;
                            i5 = 1;
                            kt4Var = null;
                            if (kt4Var != null) {
                            }
                        }
                    }
                    i6 = 5;
                    kt4Var = new kt4(ro6Var2, bArr, z, b2);
                    if (ro6Var2.g == 0 && ro6Var2.b == 1) {
                        qo6 qo6Var = new qo6();
                        qo6Var.a = (short) -1;
                        qo6Var.a(bArr[i4]);
                        qo6Var.a(bArr[3]);
                        i5 = 1;
                        int i14 = iArr[ro6Var2.e][ro6Var2.a];
                        int i15 = z ? 1 : 0;
                        int i16 = z;
                        while (i15 < i14) {
                            qo6Var.a(bArr[i15 + 6]);
                            i15++;
                            i16 = i16;
                        }
                        i3 = i16;
                    } else {
                        i3 = z ? 1 : 0;
                        i5 = 1;
                    }
                    int read6 = e31Var2.a(to6Var) ? -1 : to6Var.read();
                    int read7 = e31Var2.a(to6Var) ? -1 : to6Var.read();
                    if (read6 == -1 || read7 == -1) {
                        break;
                    }
                    if (read6 == 255 && (read7 & dv7.c4) == (read3 & dv7.c4)) {
                        int read8 = e31Var2.a(to6Var) ? -1 : to6Var.read();
                        int read9 = e31Var2.a(to6Var) ? -1 : to6Var.read();
                        if (read8 == -1 || read9 == -1) {
                            break;
                        }
                        if (new ro6(read7, read8, read9).d(ro6Var2)) {
                            to6Var.reset();
                            long j2 = i12;
                            long j3 = 0;
                            while (j3 < j2) {
                                long skip = to6Var.skip(j2 - j3);
                                if (skip <= 0) {
                                    throw new EOFException();
                                }
                                j3 += skip;
                            }
                        }
                    }
                    to6Var.reset();
                } else {
                    i3 = z ? 1 : 0;
                    break;
                }
            } else {
                i3 = z ? 1 : 0;
            }
            i11 = read3;
            read3 = e31Var2.a(to6Var) ? -1 : to6Var.read();
            z = i3;
        }
        if (kt4Var != null) {
            throw new po6("No audio frame");
        }
        byte[] bArr2 = (byte[]) kt4Var.b;
        ro6 ro6Var3 = (ro6) kt4Var.c;
        int i17 = iArr[ro6Var3.e][ro6Var3.a];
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
            return ro6Var3.c(i7 * bArr2.length);
        }
        long length = to6Var.b - bArr2.length;
        long length2 = bArr2.length;
        int a = ro6Var3.a();
        long j4 = a;
        int c2 = 10000 / ((int) ro6Var3.c(ro6Var3.b()));
        kt4 kt4Var2 = kt4Var;
        int i19 = i5;
        int i20 = i3;
        while (true) {
            ro6 ro6Var4 = (ro6) kt4Var2.c;
            if (i19 == c2 && i20 == 0 && j > 0) {
                return ro6Var4.c(j - length);
            }
            to6Var.mark(i);
            if (e31Var2.a(to6Var)) {
                i8 = i;
                read = i10;
            } else {
                i8 = i;
                read = to6Var.read();
            }
            int read10 = e31Var2.a(to6Var) ? i10 : to6Var.read();
            if (read != i10 && read10 != i10) {
                if (read == i2 && (read10 & dv7.A3) == 224) {
                    int read11 = e31Var2.a(to6Var) ? i10 : to6Var.read();
                    int read12 = e31Var2.a(to6Var) ? i10 : to6Var.read();
                    if (read11 != i10 && read12 != i10) {
                        try {
                            ro6Var = new ro6(read10, read11, read12);
                            i9 = c2;
                        } catch (po6 e) {
                            int i21 = to6Var.d + 1;
                            to6Var.d = i21;
                            i9 = c2;
                            if (i21 > i6) {
                                throw e;
                            }
                            ro6Var = null;
                        }
                        if (ro6Var != null && ro6Var.d(ro6Var4)) {
                            int b4 = ro6Var.b();
                            byte[] bArr3 = new byte[b4];
                            bArr3[i3] = (byte) read;
                            bArr3[i5] = (byte) read10;
                            bArr3[i4] = (byte) read11;
                            bArr3[c] = (byte) read12;
                            int i22 = b4 - 4;
                            int i23 = i3;
                            while (i23 < i22) {
                                try {
                                    int read13 = to6Var.read(bArr3, i8 + i23, i22 - i23);
                                    if (read13 <= 0) {
                                        throw new EOFException();
                                    }
                                    i23 += read13;
                                } catch (EOFException unused2) {
                                }
                            }
                            kt4Var2 = new kt4(ro6Var, bArr3, i3, (byte) 6);
                            if (kt4Var2 == null) {
                                return (((length2 * 1000) * i19) << c) / j4;
                            }
                            int a2 = ((ro6) kt4Var2.c).a();
                            if (a2 != a) {
                                i20 = i5;
                            }
                            j4 += a2;
                            length2 += ((byte[]) kt4Var2.b).length;
                            i19++;
                            e31Var2 = e31Var;
                            i = i8;
                            c2 = i9;
                            i10 = -1;
                            i2 = dv7.d4;
                            i6 = 5;
                            i3 = 0;
                        }
                    }
                } else {
                    i9 = c2;
                }
                to6Var.reset();
                kt4Var2 = null;
                if (kt4Var2 == null) {
                }
            }
            i9 = c2;
            kt4Var2 = null;
            if (kt4Var2 == null) {
            }
        }
    }
}
