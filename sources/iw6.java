// default package

import java.io.BufferedInputStream;
import java.io.ByteArrayInputStream;
import java.io.EOFException;
import java.io.FilterInputStream;
import java.util.logging.Level;
import java.util.logging.Logger;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class iw6 extends y20 {
    public static final Logger r = Logger.getLogger(iw6.class.getName());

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
    public iw6(BufferedInputStream bufferedInputStream, long j) {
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
        b73 b73Var;
        Logger logger;
        hk9 hk9Var;
        byte b4;
        Level level = Level.FINEST;
        this.a = "MP3";
        jw6 jw6Var = new jw6(bufferedInputStream);
        jw6Var.d = 0;
        if (tv5.b(jw6Var)) {
            Logger logger2 = tv5.s;
            tv5 tv5Var = new tv5();
            if (tv5.b(jw6Var)) {
                l81 l81Var = new l81((FilterInputStream) jw6Var);
                uv5 uv5Var = new uv5();
                uv5Var.a = 0;
                uv5Var.b = 0;
                uv5Var.c = (byte) 0;
                long j5 = l81Var.b;
                oo4 oo4Var = new oo4((Object) l81Var, (byte) 9);
                byte[] bArr = new byte[3];
                int i3 = 0;
                for (int i4 = 3; i3 < i4; i4 = 3) {
                    long j6 = j5;
                    int read = ((l81) oo4Var.b).read(bArr, i3, 3 - i3);
                    if (read <= 0) {
                        throw new EOFException();
                    }
                    i3 += read;
                    j5 = j6;
                }
                long j7 = j5;
                String str5 = new String(bArr, "ISO-8859-1");
                if (!"ID3".equals(str5)) {
                    throw new pv5("Invalid ID3 identifier: ".concat(str5));
                }
                byte H = oo4Var.H();
                uv5Var.a = H;
                if (H != 2 && H != 3 && H != 4) {
                    throw new pv5(dg9.m(H, "Unsupported ID3v2 version: "));
                }
                byte H2 = oo4Var.H();
                byte H3 = oo4Var.H();
                int M = oo4Var.M();
                int i5 = M + 10;
                uv5Var.b = i5;
                if (H == 2) {
                    boolean z2 = (H3 & 128) != 0;
                    uv5Var.d = (H3 & 64) != 0;
                    z = z2;
                    b2 = H2;
                } else {
                    boolean z3 = (H3 & 128) != 0;
                    if ((H3 & 64) != 0) {
                        z = z3;
                        if (H == 3) {
                            int K = oo4Var.K();
                            oo4Var.H();
                            oo4Var.H();
                            oo4Var.K();
                            b2 = H2;
                            b3 = H3;
                            oo4Var.O(K - 6);
                        } else {
                            b2 = H2;
                            b3 = H3;
                            oo4Var.O(oo4Var.M() - 4);
                        }
                    } else {
                        z = z3;
                        b2 = H2;
                        b3 = H3;
                    }
                    if (H >= 4 && (b3 & 16) != 0) {
                        uv5Var.c = (byte) 10;
                        int i6 = M + 20;
                        uv5Var.b = i6;
                        i = 10;
                        i2 = i6;
                        int i7 = (int) (l81Var.b - j7);
                        tv5Var.a = "ID3";
                        String.format("2.%d.%d", Integer.valueOf(H), Integer.valueOf(b2));
                        if (!uv5Var.d) {
                            throw new pv5("Tag compression is not supported");
                        }
                        if (H >= 4 || !z) {
                            uv5Var = uv5Var;
                            logger = logger2;
                            b73Var = new b73(jw6Var, i7, (i2 - i7) - i, uv5Var);
                        } else {
                            int i8 = i2 - i7;
                            byte[] bArr2 = new byte[i8];
                            int i9 = 0;
                            while (i9 < i8) {
                                int read2 = jw6Var.read(bArr2, i9, i8 - i9);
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
                            b73Var = new b73(new ByteArrayInputStream(bArr2, 0, i10), i7, i10, uv5Var);
                            logger = logger2;
                        }
                        oo4 oo4Var2 = (oo4) b73Var.d;
                        hk9 hk9Var2 = (hk9) b73Var.b;
                        while (true) {
                            try {
                                if (hk9Var2.f() <= 10) {
                                    hk9Var = hk9Var2;
                                    break;
                                }
                                sv5 sv5Var = new sv5(b73Var);
                                String str6 = sv5Var.a;
                                int i12 = sv5Var.c;
                                hk9Var = hk9Var2;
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
                                    } catch (pv5 e) {
                                        e = e;
                                        if (logger.isLoggable(level)) {
                                            logger.log(level, "ID3 exception occured: " + e.getMessage());
                                        }
                                        oo4Var2.O(hk9Var.f());
                                        b4 = uv5Var.c;
                                        if (b4 > 0) {
                                        }
                                        this.f = tv5Var.f;
                                        this.e = tv5Var.e;
                                        this.d = tv5Var.d;
                                        this.i = tv5Var.i;
                                        this.o = tv5Var.o;
                                        this.p = tv5Var.p;
                                        this.m = tv5Var.m;
                                        this.l = tv5Var.l;
                                        this.k = tv5Var.k;
                                        this.b = tv5Var.b;
                                        this.h = tv5Var.h;
                                        this.n = tv5Var.n;
                                        this.c = tv5Var.c;
                                        this.j = tv5Var.j;
                                        this.g = tv5Var.g;
                                        j2 = this.b;
                                        if (j2 > 0) {
                                        }
                                        try {
                                            w41 w41Var = new w41();
                                            w41Var.a = j - 128;
                                            this.b = b(jw6Var, j, w41Var);
                                        } catch (fw6 e2) {
                                            Logger logger3 = r;
                                            if (logger3.isLoggable(level)) {
                                                logger3.log(level, "Could not determine MP3 duration", (Throwable) e2);
                                            }
                                        }
                                        if (this.c == null) {
                                        }
                                        j3 = jw6Var.b;
                                        j4 = j - 128;
                                        if (j3 <= j4) {
                                        }
                                    }
                                }
                                if (i12 <= hk9Var.f()) {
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
                                    oo4Var2.O(i12);
                                    hk9Var2 = hk9Var;
                                } else if (logger.isLoggable(level)) {
                                    logger.log(level, "ID3 frame claims to extend frames area");
                                }
                            } catch (pv5 e3) {
                                e = e3;
                                hk9Var = hk9Var2;
                            }
                        }
                        oo4Var2.O(hk9Var.f());
                        b4 = uv5Var.c;
                        if (b4 > 0) {
                            jw6Var.skip(b4);
                        }
                    }
                }
                i2 = i5;
                i = 0;
                int i72 = (int) (l81Var.b - j7);
                tv5Var.a = "ID3";
                String.format("2.%d.%d", Integer.valueOf(H), Integer.valueOf(b2));
                if (!uv5Var.d) {
                }
            }
            this.f = tv5Var.f;
            this.e = tv5Var.e;
            this.d = tv5Var.d;
            this.i = tv5Var.i;
            this.o = tv5Var.o;
            this.p = tv5Var.p;
            this.m = tv5Var.m;
            this.l = tv5Var.l;
            this.k = tv5Var.k;
            this.b = tv5Var.b;
            this.h = tv5Var.h;
            this.n = tv5Var.n;
            this.c = tv5Var.c;
            this.j = tv5Var.j;
            this.g = tv5Var.g;
        }
        j2 = this.b;
        if (j2 > 0 || j2 >= 3600000) {
            w41 w41Var2 = new w41();
            w41Var2.a = j - 128;
            this.b = b(jw6Var, j, w41Var2);
        }
        if (this.c == null && this.f != null && this.d != null) {
            return;
        }
        j3 = jw6Var.b;
        j4 = j - 128;
        if (j3 <= j4) {
            return;
        }
        long j8 = j4 - j3;
        long j9 = 0;
        while (j9 < j8) {
            long skip = jw6Var.skip(j8 - j9);
            if (skip <= 0) {
                throw new EOFException();
            }
            j9 += skip;
        }
        if (!nv5.c(bufferedInputStream)) {
            return;
        }
        if (nv5.c(bufferedInputStream)) {
            byte[] bArr3 = new byte[128];
            int i15 = 0;
            while (i15 < 128) {
                int read3 = bufferedInputStream.read(bArr3, i15, 128 - i15);
                if (read3 <= 0) {
                    throw new EOFException();
                }
                i15 += read3;
            }
            str3 = nv5.b(3, 30, bArr3);
            str4 = nv5.b(33, 30, bArr3);
            String b6 = nv5.b(63, 30, bArr3);
            try {
                s = Short.parseShort(nv5.b(93, 4, bArr3));
            } catch (NumberFormatException unused) {
                s = 0;
            }
            str = nv5.b(97, 30, bArr3);
            int d = rl4.d(bArr3[127]);
            r2 = d != 0 ? rl4.g(d) : null;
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
    public static long b(jw6 jw6Var, long j, w41 w41Var) {
        int[][] iArr;
        int i;
        int i2;
        int i3;
        int i4;
        char c;
        int i5;
        aj4 aj4Var;
        int i6;
        int i7;
        int read;
        int i8;
        long j2;
        int i9;
        hw6 hw6Var;
        byte b;
        int read2;
        w41 w41Var2 = w41Var;
        int i10 = -1;
        int read3 = w41Var2.a(jw6Var) ? -1 : jw6Var.read();
        boolean z = 0;
        int i11 = 0;
        while (true) {
            byte b2 = 10;
            iArr = hw6.m;
            i = 4;
            if (read3 == -1) {
                break;
            }
            if (i11 == 255 && (read3 & j38.A3) == 224) {
                jw6Var.mark(2);
                int read4 = w41Var2.a(jw6Var) ? -1 : jw6Var.read();
                if (read4 == -1) {
                    break;
                }
                if (w41Var2.a(jw6Var)) {
                    i3 = 2;
                    read2 = -1;
                } else {
                    i3 = 2;
                    read2 = jw6Var.read();
                }
                if (read2 != -1) {
                    hw6 hw6Var2 = new hw6(read3, read4, read2);
                    jw6Var.reset();
                    jw6Var.mark(hw6Var2.b() + 2);
                    int b3 = hw6Var2.b();
                    byte[] bArr = new byte[b3];
                    bArr[z ? 1 : 0] = -1;
                    c = 3;
                    bArr[1] = (byte) read3;
                    int i12 = b3 - 2;
                    int i13 = z ? 1 : 0;
                    while (i13 < i12) {
                        i5 = 5;
                        try {
                            int read5 = jw6Var.read(bArr, i3 + i13, i12 - i13);
                            if (read5 <= 0) {
                                throw new EOFException();
                            }
                            i13 += read5;
                        } catch (EOFException unused) {
                            i2 = z ? 1 : 0;
                            i4 = 1;
                            aj4Var = null;
                            if (aj4Var != null) {
                            }
                        }
                    }
                    i5 = 5;
                    aj4Var = new aj4(hw6Var2, bArr, z, b2);
                    if (hw6Var2.g == 0 && hw6Var2.b == 1) {
                        gw6 gw6Var = new gw6();
                        gw6Var.a = (short) -1;
                        gw6Var.a(bArr[i3]);
                        gw6Var.a(bArr[3]);
                        i4 = 1;
                        int i14 = iArr[hw6Var2.e][hw6Var2.a];
                        int i15 = z ? 1 : 0;
                        int i16 = z;
                        while (i15 < i14) {
                            gw6Var.a(bArr[i15 + 6]);
                            i15++;
                            i16 = i16;
                        }
                        i2 = i16;
                    } else {
                        i2 = z ? 1 : 0;
                        i4 = 1;
                    }
                    int read6 = w41Var2.a(jw6Var) ? -1 : jw6Var.read();
                    int read7 = w41Var2.a(jw6Var) ? -1 : jw6Var.read();
                    if (read6 == -1 || read7 == -1) {
                        break;
                    }
                    if (read6 == 255 && (read7 & j38.c4) == (read3 & j38.c4)) {
                        int read8 = w41Var2.a(jw6Var) ? -1 : jw6Var.read();
                        int read9 = w41Var2.a(jw6Var) ? -1 : jw6Var.read();
                        if (read8 == -1 || read9 == -1) {
                            break;
                        }
                        if (new hw6(read7, read8, read9).d(hw6Var2)) {
                            jw6Var.reset();
                            long j3 = i12;
                            long j4 = 0;
                            while (j4 < j3) {
                                long skip = jw6Var.skip(j3 - j4);
                                if (skip <= 0) {
                                    throw new EOFException();
                                }
                                j4 += skip;
                            }
                        }
                    }
                    jw6Var.reset();
                } else {
                    i2 = z ? 1 : 0;
                    break;
                }
            } else {
                i2 = z ? 1 : 0;
            }
            i11 = read3;
            read3 = w41Var2.a(jw6Var) ? -1 : jw6Var.read();
            z = i2;
        }
        if (aj4Var != null) {
            throw new fw6("No audio frame");
        }
        byte[] bArr2 = (byte[]) aj4Var.b;
        hw6 hw6Var3 = (hw6) aj4Var.c;
        int i17 = iArr[hw6Var3.e][hw6Var3.a];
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
            return hw6Var3.c(i6 * bArr2.length);
        }
        long length = jw6Var.b - bArr2.length;
        long length2 = bArr2.length;
        int a = hw6Var3.a();
        long j5 = a;
        int c2 = 10000 / ((int) hw6Var3.c(hw6Var3.b()));
        int i19 = i4;
        aj4 aj4Var2 = aj4Var;
        int i20 = i2;
        while (true) {
            hw6 hw6Var4 = (hw6) aj4Var2.c;
            if (i19 == c2 && i20 == 0 && j > 0) {
                return hw6Var4.c(j - length);
            }
            jw6Var.mark(i);
            if (w41Var2.a(jw6Var)) {
                i7 = i;
                read = i10;
            } else {
                i7 = i;
                read = jw6Var.read();
            }
            int read10 = w41Var2.a(jw6Var) ? i10 : jw6Var.read();
            if (read == i10 || read10 == i10) {
                i8 = c2;
            } else {
                if (read == 255 && (read10 & j38.A3) == 224) {
                    int read11 = w41Var2.a(jw6Var) ? -1 : jw6Var.read();
                    int read12 = w41Var2.a(jw6Var) ? -1 : jw6Var.read();
                    i8 = c2;
                    if (read11 != -1 && read12 != -1) {
                        try {
                            hw6Var = new hw6(read10, read11, read12);
                            j2 = length;
                            i9 = i5;
                        } catch (fw6 e) {
                            int i21 = jw6Var.d + 1;
                            jw6Var.d = i21;
                            j2 = length;
                            i9 = i5;
                            if (i21 > i9) {
                                throw e;
                            }
                            hw6Var = null;
                        }
                        if (hw6Var != null && hw6Var.d(hw6Var4)) {
                            int b4 = hw6Var.b();
                            byte[] bArr3 = new byte[b4];
                            bArr3[i2] = (byte) read;
                            bArr3[i4] = (byte) read10;
                            bArr3[i3] = (byte) read11;
                            bArr3[c] = (byte) read12;
                            int i22 = b4 - 4;
                            int i23 = i2;
                            while (i23 < i22) {
                                try {
                                    int read13 = jw6Var.read(bArr3, i7 + i23, i22 - i23);
                                    if (read13 <= 0) {
                                        throw new EOFException();
                                    }
                                    i23 += read13;
                                } catch (EOFException unused2) {
                                }
                            }
                            aj4Var2 = new aj4(hw6Var, bArr3, i2, (byte) 10);
                            if (aj4Var2 == null) {
                                return (((length2 * 1000) * i19) << c) / j5;
                            }
                            int a2 = ((hw6) aj4Var2.c).a();
                            if (a2 != a) {
                                i20 = i4;
                            }
                            j5 += a2;
                            length2 += ((byte[]) aj4Var2.b).length;
                            i19++;
                            w41Var2 = w41Var;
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
                jw6Var.reset();
                aj4Var2 = null;
                if (aj4Var2 == null) {
                }
            }
            j2 = length;
            i9 = i5;
            aj4Var2 = null;
            if (aj4Var2 == null) {
            }
        }
    }
}
