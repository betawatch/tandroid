// default package

import java.io.BufferedInputStream;
import java.io.ByteArrayInputStream;
import java.io.EOFException;
import java.io.FilterInputStream;
import java.util.logging.Level;
import java.util.logging.Logger;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class ro6 extends o10 {
    public static final Logger r = Logger.getLogger(ro6.class.getName());

    /* JADX WARN: Code restructure failed: missing block: B:101:0x0211, code lost:
    
        if (r0.f != false) goto L118;
     */
    /* JADX WARN: Code restructure failed: missing block: B:102:0x0213, code lost:
    
        r2 = r6.u(r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:104:0x0217, code lost:
    
        r15.d(r2);
     */
    /* JADX WARN: Code restructure failed: missing block: B:105:0x0242, code lost:
    
        r2.d.a0(r2.a.e());
     */
    /* JADX WARN: Code restructure failed: missing block: B:108:0x021b, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:110:0x0220, code lost:
    
        if (r12.isLoggable(r5) != false) goto L113;
     */
    /* JADX WARN: Code restructure failed: missing block: B:111:0x0222, code lost:
    
        r12.log(r5, "ID3 exception occured in frame " + r10 + ": " + r0.getMessage());
     */
    /* JADX WARN: Code restructure failed: missing block: B:112:0x024e, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:113:0x024f, code lost:
    
        r2.d.a0(r2.a.e());
     */
    /* JADX WARN: Code restructure failed: missing block: B:114:0x025a, code lost:
    
        throw r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:117:0x01da, code lost:
    
        if (r12.isLoggable(r5) == false) goto L128;
     */
    /* JADX WARN: Code restructure failed: missing block: B:118:0x01dc, code lost:
    
        r12.log(r5, "ID3 frame claims to extend frames area");
     */
    /* JADX WARN: Code restructure failed: missing block: B:78:0x01d4, code lost:
    
        if (r13 <= r16.e()) goto L92;
     */
    /* JADX WARN: Code restructure failed: missing block: B:79:0x01e3, code lost:
    
        r9 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:81:0x01e8, code lost:
    
        if (r9 >= r10.length()) goto L234;
     */
    /* JADX WARN: Code restructure failed: missing block: B:83:0x01f0, code lost:
    
        if (r10.charAt(r9) < 'A') goto L99;
     */
    /* JADX WARN: Code restructure failed: missing block: B:85:0x01f8, code lost:
    
        if (r10.charAt(r9) <= 'Z') goto L236;
     */
    /* JADX WARN: Code restructure failed: missing block: B:87:0x020a, code lost:
    
        r9 = r9 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:89:0x0200, code lost:
    
        if (r10.charAt(r9) < '0') goto L233;
     */
    /* JADX WARN: Code restructure failed: missing block: B:91:0x0208, code lost:
    
        if (r10.charAt(r9) > '9') goto L235;
     */
    /* JADX WARN: Code restructure failed: missing block: B:93:0x025b, code lost:
    
        r8.a0(r13);
     */
    /* JADX WARN: Code restructure failed: missing block: B:99:0x020d, code lost:
    
        if (r13 <= 0) goto L118;
     */
    /* JADX WARN: Removed duplicated region for block: B:121:0x0291  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x0296  */
    /* JADX WARN: Removed duplicated region for block: B:171:0x0328  */
    /* JADX WARN: Removed duplicated region for block: B:207:0x03ba  */
    /* JADX WARN: Removed duplicated region for block: B:210:0x03c0  */
    /* JADX WARN: Removed duplicated region for block: B:213:0x03c6  */
    /* JADX WARN: Removed duplicated region for block: B:216:0x03cc  */
    /* JADX WARN: Removed duplicated region for block: B:219:0x03d2  */
    /* JADX WARN: Removed duplicated region for block: B:222:0x03d8  */
    /* JADX WARN: Removed duplicated region for block: B:225:0x03de  */
    /* JADX WARN: Removed duplicated region for block: B:227:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:234:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0137  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public ro6(BufferedInputStream bufferedInputStream, long j) {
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
        wo3 wo3Var;
        Logger logger;
        ka9 ka9Var;
        byte b4;
        Level level = Level.FINEST;
        this.a = "MP3";
        so6 so6Var = new so6(bufferedInputStream);
        so6Var.d = 0;
        if (uo5.b(so6Var)) {
            Logger logger2 = uo5.s;
            uo5 uo5Var = new uo5();
            if (uo5.b(so6Var)) {
                r61 r61Var = new r61((FilterInputStream) so6Var);
                vo5 vo5Var = new vo5();
                vo5Var.a = 0;
                vo5Var.b = 0;
                vo5Var.c = (byte) 0;
                long j5 = r61Var.b;
                fj4 fj4Var = new fj4((Object) r61Var, (byte) 10);
                byte[] bArr = new byte[3];
                int i3 = 0;
                for (int i4 = 3; i3 < i4; i4 = 3) {
                    long j6 = j5;
                    int read = ((r61) fj4Var.b).read(bArr, i3, 3 - i3);
                    if (read <= 0) {
                        throw new EOFException();
                    }
                    i3 += read;
                    j5 = j6;
                }
                long j7 = j5;
                String str5 = new String(bArr, "ISO-8859-1");
                if (!"ID3".equals(str5)) {
                    throw new qo5("Invalid ID3 identifier: ".concat(str5));
                }
                byte X = fj4Var.X();
                vo5Var.a = X;
                if (X != 2 && X != 3 && X != 4) {
                    throw new qo5(gp9.k(X, "Unsupported ID3v2 version: "));
                }
                byte X2 = fj4Var.X();
                byte X3 = fj4Var.X();
                int Z = fj4Var.Z();
                int i5 = Z + 10;
                vo5Var.b = i5;
                if (X == 2) {
                    boolean z2 = (X3 & 128) != 0;
                    vo5Var.d = (X3 & 64) != 0;
                    z = z2;
                    b2 = X2;
                } else {
                    boolean z3 = (X3 & 128) != 0;
                    if ((X3 & 64) != 0) {
                        z = z3;
                        if (X == 3) {
                            int Y = fj4Var.Y();
                            fj4Var.X();
                            fj4Var.X();
                            fj4Var.Y();
                            b2 = X2;
                            b3 = X3;
                            fj4Var.a0(Y - 6);
                        } else {
                            b2 = X2;
                            b3 = X3;
                            fj4Var.a0(fj4Var.Z() - 4);
                        }
                    } else {
                        z = z3;
                        b2 = X2;
                        b3 = X3;
                    }
                    if (X >= 4 && (b3 & 16) != 0) {
                        vo5Var.c = (byte) 10;
                        int i6 = Z + 20;
                        vo5Var.b = i6;
                        i = 10;
                        i2 = i6;
                        int i7 = (int) (r61Var.b - j7);
                        uo5Var.a = "ID3";
                        String.format("2.%d.%d", Integer.valueOf(X), Integer.valueOf(b2));
                        if (!vo5Var.d) {
                            throw new qo5("Tag compression is not supported");
                        }
                        if (X >= 4 || !z) {
                            int i8 = (i2 - i7) - i;
                            vo5Var = vo5Var;
                            logger = logger2;
                            wo3Var = new wo3(so6Var, i7, i8, vo5Var);
                        } else {
                            int i9 = i2 - i7;
                            byte[] bArr2 = new byte[i9];
                            int i10 = 0;
                            while (i10 < i9) {
                                int read2 = so6Var.read(bArr2, i10, i9 - i10);
                                if (read2 <= 0) {
                                    throw new EOFException();
                                }
                                i10 += read2;
                            }
                            boolean z4 = false;
                            int i11 = 0;
                            for (int i12 = 0; i12 < i9; i12++) {
                                byte b5 = bArr2[i12];
                                if (!z4 || b5 != 0) {
                                    bArr2[i11] = b5;
                                    i11++;
                                }
                                z4 = b5 == -1;
                            }
                            wo3Var = new wo3(new ByteArrayInputStream(bArr2, 0, i11), i7, i11, vo5Var);
                            logger = logger2;
                        }
                        fj4 fj4Var2 = (fj4) wo3Var.d;
                        ka9 ka9Var2 = (ka9) wo3Var.b;
                        while (true) {
                            try {
                                if (ka9Var2.e() <= 10) {
                                    ka9Var = ka9Var2;
                                    break;
                                }
                                to5 to5Var = new to5(wo3Var);
                                String str6 = to5Var.a;
                                int i13 = to5Var.c;
                                ka9Var = ka9Var2;
                                int i14 = 0;
                                while (true) {
                                    try {
                                        if (i14 >= str6.length()) {
                                            if (i13 == 0) {
                                                break;
                                            }
                                        } else if (str6.charAt(0) != 0) {
                                            break;
                                        } else {
                                            i14++;
                                        }
                                    } catch (qo5 e) {
                                        e = e;
                                        if (logger.isLoggable(level)) {
                                            logger.log(level, "ID3 exception occured: " + e.getMessage());
                                        }
                                        fj4Var2.a0(ka9Var.e());
                                        b4 = vo5Var.c;
                                        if (b4 > 0) {
                                        }
                                        this.f = uo5Var.f;
                                        this.e = uo5Var.e;
                                        this.d = uo5Var.d;
                                        this.i = uo5Var.i;
                                        this.o = uo5Var.o;
                                        this.p = uo5Var.p;
                                        this.m = uo5Var.m;
                                        this.l = uo5Var.l;
                                        this.k = uo5Var.k;
                                        this.b = uo5Var.b;
                                        this.h = uo5Var.h;
                                        this.n = uo5Var.n;
                                        this.c = uo5Var.c;
                                        this.j = uo5Var.j;
                                        this.g = uo5Var.g;
                                        j2 = this.b;
                                        if (j2 > 0) {
                                        }
                                        try {
                                            e31 e31Var = new e31();
                                            e31Var.a = j - 128;
                                            this.b = b(so6Var, j, e31Var);
                                        } catch (oo6 e2) {
                                            Logger logger3 = r;
                                            if (logger3.isLoggable(level)) {
                                                logger3.log(level, "Could not determine MP3 duration", (Throwable) e2);
                                            }
                                        }
                                        if (this.c == null) {
                                        }
                                        j3 = so6Var.b;
                                        j4 = j - 128;
                                        if (j3 <= j4) {
                                        }
                                    }
                                }
                                ka9Var2 = ka9Var;
                            } catch (qo5 e3) {
                                e = e3;
                                ka9Var = ka9Var2;
                            }
                        }
                        fj4Var2.a0(ka9Var.e());
                        b4 = vo5Var.c;
                        if (b4 > 0) {
                            so6Var.skip(b4);
                        }
                    }
                }
                i2 = i5;
                i = 0;
                int i72 = (int) (r61Var.b - j7);
                uo5Var.a = "ID3";
                String.format("2.%d.%d", Integer.valueOf(X), Integer.valueOf(b2));
                if (!vo5Var.d) {
                }
            }
            this.f = uo5Var.f;
            this.e = uo5Var.e;
            this.d = uo5Var.d;
            this.i = uo5Var.i;
            this.o = uo5Var.o;
            this.p = uo5Var.p;
            this.m = uo5Var.m;
            this.l = uo5Var.l;
            this.k = uo5Var.k;
            this.b = uo5Var.b;
            this.h = uo5Var.h;
            this.n = uo5Var.n;
            this.c = uo5Var.c;
            this.j = uo5Var.j;
            this.g = uo5Var.g;
        }
        j2 = this.b;
        if (j2 > 0 || j2 >= 3600000) {
            e31 e31Var2 = new e31();
            e31Var2.a = j - 128;
            this.b = b(so6Var, j, e31Var2);
        }
        if (this.c == null && this.f != null && this.d != null) {
            return;
        }
        j3 = so6Var.b;
        j4 = j - 128;
        if (j3 <= j4) {
            return;
        }
        long j8 = j4 - j3;
        long j9 = 0;
        while (j9 < j8) {
            long skip = so6Var.skip(j8 - j9);
            if (skip <= 0) {
                throw new EOFException();
            }
            j9 += skip;
        }
        if (!oo5.c(bufferedInputStream)) {
            return;
        }
        if (oo5.c(bufferedInputStream)) {
            byte[] bArr3 = new byte[128];
            int i15 = 0;
            while (i15 < 128) {
                int read3 = bufferedInputStream.read(bArr3, i15, 128 - i15);
                if (read3 <= 0) {
                    throw new EOFException();
                }
                i15 += read3;
            }
            str3 = oo5.b(3, 30, bArr3);
            str4 = oo5.b(33, 30, bArr3);
            String b6 = oo5.b(63, 30, bArr3);
            try {
                s = Short.parseShort(oo5.b(93, 4, bArr3));
            } catch (NumberFormatException unused) {
                s = 0;
            }
            str = oo5.b(97, 30, bArr3);
            int b7 = ah4.b(bArr3[127]);
            r2 = b7 != 0 ? ah4.d(b7) : null;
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
    public static long b(so6 so6Var, long j, e31 e31Var) {
        int[][] iArr;
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        char c;
        int i6;
        it4 it4Var;
        int i7;
        int i8;
        int read;
        int i9;
        qo6 qo6Var;
        byte b;
        int read2;
        e31 e31Var2 = e31Var;
        int i10 = -1;
        int read3 = e31Var2.a(so6Var) ? -1 : so6Var.read();
        boolean z = 0;
        int i11 = 0;
        while (true) {
            iArr = qo6.m;
            byte b2 = 6;
            i = 4;
            i2 = ru7.d4;
            if (read3 == -1) {
                break;
            }
            if (i11 == 255 && (read3 & ru7.A3) == 224) {
                so6Var.mark(2);
                int read4 = e31Var2.a(so6Var) ? -1 : so6Var.read();
                if (read4 == -1) {
                    break;
                }
                if (e31Var2.a(so6Var)) {
                    i4 = 2;
                    read2 = -1;
                } else {
                    i4 = 2;
                    read2 = so6Var.read();
                }
                if (read2 != -1) {
                    qo6 qo6Var2 = new qo6(read3, read4, read2);
                    so6Var.reset();
                    so6Var.mark(qo6Var2.b() + 2);
                    int b3 = qo6Var2.b();
                    byte[] bArr = new byte[b3];
                    bArr[z ? 1 : 0] = -1;
                    c = 3;
                    bArr[1] = (byte) read3;
                    int i12 = b3 - 2;
                    int i13 = z ? 1 : 0;
                    while (i13 < i12) {
                        i6 = 5;
                        try {
                            int read5 = so6Var.read(bArr, i4 + i13, i12 - i13);
                            if (read5 <= 0) {
                                throw new EOFException();
                            }
                            i13 += read5;
                        } catch (EOFException unused) {
                            i3 = z ? 1 : 0;
                            i5 = 1;
                            it4Var = null;
                            if (it4Var != null) {
                            }
                        }
                    }
                    i6 = 5;
                    it4Var = new it4(qo6Var2, bArr, z, b2);
                    if (qo6Var2.g == 0 && qo6Var2.b == 1) {
                        po6 po6Var = new po6();
                        po6Var.a = (short) -1;
                        po6Var.a(bArr[i4]);
                        po6Var.a(bArr[3]);
                        i5 = 1;
                        int i14 = iArr[qo6Var2.e][qo6Var2.a];
                        int i15 = z ? 1 : 0;
                        int i16 = z;
                        while (i15 < i14) {
                            po6Var.a(bArr[i15 + 6]);
                            i15++;
                            i16 = i16;
                        }
                        i3 = i16;
                    } else {
                        i3 = z ? 1 : 0;
                        i5 = 1;
                    }
                    int read6 = e31Var2.a(so6Var) ? -1 : so6Var.read();
                    int read7 = e31Var2.a(so6Var) ? -1 : so6Var.read();
                    if (read6 == -1 || read7 == -1) {
                        break;
                    }
                    if (read6 == 255 && (read7 & ru7.c4) == (read3 & ru7.c4)) {
                        int read8 = e31Var2.a(so6Var) ? -1 : so6Var.read();
                        int read9 = e31Var2.a(so6Var) ? -1 : so6Var.read();
                        if (read8 == -1 || read9 == -1) {
                            break;
                        }
                        if (new qo6(read7, read8, read9).d(qo6Var2)) {
                            so6Var.reset();
                            long j2 = i12;
                            long j3 = 0;
                            while (j3 < j2) {
                                long skip = so6Var.skip(j2 - j3);
                                if (skip <= 0) {
                                    throw new EOFException();
                                }
                                j3 += skip;
                            }
                        }
                    }
                    so6Var.reset();
                } else {
                    i3 = z ? 1 : 0;
                    break;
                }
            } else {
                i3 = z ? 1 : 0;
            }
            i11 = read3;
            read3 = e31Var2.a(so6Var) ? -1 : so6Var.read();
            z = i3;
        }
        if (it4Var != null) {
            throw new oo6("No audio frame");
        }
        byte[] bArr2 = (byte[]) it4Var.b;
        qo6 qo6Var3 = (qo6) it4Var.c;
        int i17 = iArr[qo6Var3.e][qo6Var3.a];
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
            return qo6Var3.c(i7 * bArr2.length);
        }
        long length = so6Var.b - bArr2.length;
        long length2 = bArr2.length;
        int a = qo6Var3.a();
        long j4 = a;
        int c2 = 10000 / ((int) qo6Var3.c(qo6Var3.b()));
        it4 it4Var2 = it4Var;
        int i19 = i5;
        int i20 = i3;
        while (true) {
            qo6 qo6Var4 = (qo6) it4Var2.c;
            if (i19 == c2 && i20 == 0 && j > 0) {
                return qo6Var4.c(j - length);
            }
            so6Var.mark(i);
            if (e31Var2.a(so6Var)) {
                i8 = i;
                read = i10;
            } else {
                i8 = i;
                read = so6Var.read();
            }
            int read10 = e31Var2.a(so6Var) ? i10 : so6Var.read();
            if (read != i10 && read10 != i10) {
                if (read == i2 && (read10 & ru7.A3) == 224) {
                    int read11 = e31Var2.a(so6Var) ? i10 : so6Var.read();
                    int read12 = e31Var2.a(so6Var) ? i10 : so6Var.read();
                    if (read11 != i10 && read12 != i10) {
                        try {
                            qo6Var = new qo6(read10, read11, read12);
                            i9 = c2;
                        } catch (oo6 e) {
                            int i21 = so6Var.d + 1;
                            so6Var.d = i21;
                            i9 = c2;
                            if (i21 > i6) {
                                throw e;
                            }
                            qo6Var = null;
                        }
                        if (qo6Var != null && qo6Var.d(qo6Var4)) {
                            int b4 = qo6Var.b();
                            byte[] bArr3 = new byte[b4];
                            bArr3[i3] = (byte) read;
                            bArr3[i5] = (byte) read10;
                            bArr3[i4] = (byte) read11;
                            bArr3[c] = (byte) read12;
                            int i22 = b4 - 4;
                            int i23 = i3;
                            while (i23 < i22) {
                                try {
                                    int read13 = so6Var.read(bArr3, i8 + i23, i22 - i23);
                                    if (read13 <= 0) {
                                        throw new EOFException();
                                    }
                                    i23 += read13;
                                } catch (EOFException unused2) {
                                }
                            }
                            it4Var2 = new it4(qo6Var, bArr3, i3, (byte) 6);
                            if (it4Var2 == null) {
                                return (((length2 * 1000) * i19) << c) / j4;
                            }
                            int a2 = ((qo6) it4Var2.c).a();
                            if (a2 != a) {
                                i20 = i5;
                            }
                            j4 += a2;
                            length2 += ((byte[]) it4Var2.b).length;
                            i19++;
                            e31Var2 = e31Var;
                            i = i8;
                            c2 = i9;
                            i10 = -1;
                            i2 = ru7.d4;
                            i6 = 5;
                            i3 = 0;
                        }
                    }
                } else {
                    i9 = c2;
                }
                so6Var.reset();
                it4Var2 = null;
                if (it4Var2 == null) {
                }
            }
            i9 = c2;
            it4Var2 = null;
            if (it4Var2 == null) {
            }
        }
    }
}
