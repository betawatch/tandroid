// default package

import java.io.BufferedInputStream;
import java.io.ByteArrayInputStream;
import java.io.EOFException;
import java.io.FilterInputStream;
import java.util.logging.Level;
import java.util.logging.Logger;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class tk6 extends b20 {
    public static final Logger r = Logger.getLogger(tk6.class.getName());

    /* JADX WARN: Code restructure failed: missing block: B:101:0x0213, code lost:
    
        if (r0.f != false) goto L118;
     */
    /* JADX WARN: Code restructure failed: missing block: B:102:0x0215, code lost:
    
        r2 = r6.q(r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:104:0x0219, code lost:
    
        r15.d(r2);
     */
    /* JADX WARN: Code restructure failed: missing block: B:105:0x0244, code lost:
    
        r2.d.n0(r2.a.f());
     */
    /* JADX WARN: Code restructure failed: missing block: B:108:0x0250, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:109:0x0251, code lost:
    
        r2.d.n0(r2.a.f());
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
    public tk6(BufferedInputStream bufferedInputStream, long j) {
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
        qg2 qg2Var;
        Logger logger;
        y39 y39Var;
        byte b4;
        Level level = Level.FINEST;
        this.a = "MP3";
        uk6 uk6Var = new uk6(bufferedInputStream);
        uk6Var.d = 0;
        if (tk5.b(uk6Var)) {
            Logger logger2 = tk5.s;
            tk5 tk5Var = new tk5();
            if (tk5.b(uk6Var)) {
                k61 k61Var = new k61((FilterInputStream) uk6Var);
                uk5 uk5Var = new uk5();
                uk5Var.a = 0;
                uk5Var.b = 0;
                uk5Var.c = (byte) 0;
                long j5 = k61Var.b;
                kg4 kg4Var = new kg4(k61Var);
                byte[] bArr = new byte[3];
                int i3 = 0;
                for (int i4 = 3; i3 < i4; i4 = 3) {
                    long j6 = j5;
                    int read = ((k61) kg4Var.a).read(bArr, i3, 3 - i3);
                    if (read <= 0) {
                        throw new EOFException();
                    }
                    i3 += read;
                    j5 = j6;
                }
                long j7 = j5;
                String str5 = new String(bArr, "ISO-8859-1");
                if (!"ID3".equals(str5)) {
                    throw new pk5("Invalid ID3 identifier: ".concat(str5));
                }
                byte j0 = kg4Var.j0();
                uk5Var.a = j0;
                if (j0 != 2 && j0 != 3 && j0 != 4) {
                    throw new pk5(dja.j(j0, "Unsupported ID3v2 version: "));
                }
                byte j02 = kg4Var.j0();
                byte j03 = kg4Var.j0();
                int l0 = kg4Var.l0();
                int i5 = l0 + 10;
                uk5Var.b = i5;
                if (j0 == 2) {
                    boolean z2 = (j03 & 128) != 0;
                    uk5Var.d = (j03 & 64) != 0;
                    z = z2;
                    b2 = j02;
                } else {
                    boolean z3 = (j03 & 128) != 0;
                    if ((j03 & 64) != 0) {
                        z = z3;
                        if (j0 == 3) {
                            int k0 = kg4Var.k0();
                            kg4Var.j0();
                            kg4Var.j0();
                            kg4Var.k0();
                            b2 = j02;
                            b3 = j03;
                            kg4Var.n0(k0 - 6);
                        } else {
                            b2 = j02;
                            b3 = j03;
                            kg4Var.n0(kg4Var.l0() - 4);
                        }
                    } else {
                        z = z3;
                        b2 = j02;
                        b3 = j03;
                    }
                    if (j0 >= 4 && (b3 & 16) != 0) {
                        uk5Var.c = (byte) 10;
                        int i6 = l0 + 20;
                        uk5Var.b = i6;
                        i = 10;
                        i2 = i6;
                        int i7 = (int) (k61Var.b - j7);
                        tk5Var.a = "ID3";
                        String.format("2.%d.%d", Integer.valueOf(j0), Integer.valueOf(b2));
                        if (!uk5Var.d) {
                            throw new pk5("Tag compression is not supported");
                        }
                        if (j0 >= 4 || !z) {
                            uk5Var = uk5Var;
                            logger = logger2;
                            qg2Var = new qg2(uk6Var, i7, (i2 - i7) - i, uk5Var);
                        } else {
                            int i8 = i2 - i7;
                            byte[] bArr2 = new byte[i8];
                            int i9 = 0;
                            while (i9 < i8) {
                                int read2 = uk6Var.read(bArr2, i9, i8 - i9);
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
                            qg2Var = new qg2(new ByteArrayInputStream(bArr2, 0, i10), i7, i10, uk5Var);
                            logger = logger2;
                        }
                        kg4 kg4Var2 = (kg4) qg2Var.d;
                        y39 y39Var2 = (y39) qg2Var.b;
                        while (true) {
                            try {
                                if (y39Var2.f() <= 10) {
                                    y39Var = y39Var2;
                                    break;
                                }
                                sk5 sk5Var = new sk5(qg2Var);
                                String str6 = sk5Var.a;
                                int i12 = sk5Var.c;
                                y39Var = y39Var2;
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
                                    } catch (pk5 e) {
                                        e = e;
                                        if (logger.isLoggable(level)) {
                                            logger.log(level, "ID3 exception occured: " + e.getMessage());
                                        }
                                        kg4Var2.n0(y39Var.f());
                                        b4 = uk5Var.c;
                                        if (b4 > 0) {
                                        }
                                        this.f = tk5Var.f;
                                        this.e = tk5Var.e;
                                        this.d = tk5Var.d;
                                        this.i = tk5Var.i;
                                        this.o = tk5Var.o;
                                        this.p = tk5Var.p;
                                        this.m = tk5Var.m;
                                        this.l = tk5Var.l;
                                        this.k = tk5Var.k;
                                        this.b = tk5Var.b;
                                        this.h = tk5Var.h;
                                        this.n = tk5Var.n;
                                        this.c = tk5Var.c;
                                        this.j = tk5Var.j;
                                        this.g = tk5Var.g;
                                        j2 = this.b;
                                        if (j2 > 0) {
                                        }
                                        try {
                                            y21 y21Var = new y21();
                                            y21Var.a = j - 128;
                                            this.b = b(uk6Var, j, y21Var);
                                        } catch (qk6 e2) {
                                            Logger logger3 = r;
                                            if (logger3.isLoggable(level)) {
                                                logger3.log(level, "Could not determine MP3 duration", (Throwable) e2);
                                            }
                                        }
                                        if (this.c == null) {
                                        }
                                        j3 = uk6Var.b;
                                        j4 = j - 128;
                                        if (j3 <= j4) {
                                        }
                                    }
                                }
                                if (i12 <= y39Var.f()) {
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
                                    kg4Var2.n0(i12);
                                    y39Var2 = y39Var;
                                } else if (logger.isLoggable(level)) {
                                    logger.log(level, "ID3 frame claims to extend frames area");
                                }
                            } catch (pk5 e3) {
                                e = e3;
                                y39Var = y39Var2;
                            }
                        }
                        kg4Var2.n0(y39Var.f());
                        b4 = uk5Var.c;
                        if (b4 > 0) {
                            uk6Var.skip(b4);
                        }
                    }
                }
                i2 = i5;
                i = 0;
                int i72 = (int) (k61Var.b - j7);
                tk5Var.a = "ID3";
                String.format("2.%d.%d", Integer.valueOf(j0), Integer.valueOf(b2));
                if (!uk5Var.d) {
                }
            }
            this.f = tk5Var.f;
            this.e = tk5Var.e;
            this.d = tk5Var.d;
            this.i = tk5Var.i;
            this.o = tk5Var.o;
            this.p = tk5Var.p;
            this.m = tk5Var.m;
            this.l = tk5Var.l;
            this.k = tk5Var.k;
            this.b = tk5Var.b;
            this.h = tk5Var.h;
            this.n = tk5Var.n;
            this.c = tk5Var.c;
            this.j = tk5Var.j;
            this.g = tk5Var.g;
        }
        j2 = this.b;
        if (j2 > 0 || j2 >= 3600000) {
            y21 y21Var2 = new y21();
            y21Var2.a = j - 128;
            this.b = b(uk6Var, j, y21Var2);
        }
        if (this.c == null && this.f != null && this.d != null) {
            return;
        }
        j3 = uk6Var.b;
        j4 = j - 128;
        if (j3 <= j4) {
            return;
        }
        long j8 = j4 - j3;
        long j9 = 0;
        while (j9 < j8) {
            long skip = uk6Var.skip(j8 - j9);
            if (skip <= 0) {
                throw new EOFException();
            }
            j9 += skip;
        }
        if (!nk5.c(bufferedInputStream)) {
            return;
        }
        if (nk5.c(bufferedInputStream)) {
            byte[] bArr3 = new byte[128];
            int i15 = 0;
            while (i15 < 128) {
                int read3 = bufferedInputStream.read(bArr3, i15, 128 - i15);
                if (read3 <= 0) {
                    throw new EOFException();
                }
                i15 += read3;
            }
            str3 = nk5.b(3, 30, bArr3);
            str4 = nk5.b(33, 30, bArr3);
            String b6 = nk5.b(63, 30, bArr3);
            try {
                s = Short.parseShort(nk5.b(93, 4, bArr3));
            } catch (NumberFormatException unused) {
                s = 0;
            }
            str = nk5.b(97, 30, bArr3);
            int c = vd4.c(bArr3[127]);
            r2 = c != 0 ? vd4.f(c) : null;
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

    /* JADX WARN: Code restructure failed: missing block: B:161:0x00cb, code lost:
    
        if ((((r8[4] & 255) << 8) | (r8[5] & 255)) != r11.a) goto L75;
     */
    /* JADX WARN: Code restructure failed: missing block: B:205:0x014b, code lost:
    
        r19 = 2;
        r22 = 1;
        r20 = 3;
        r21 = 5;
     */
    /* JADX WARN: Removed duplicated region for block: B:104:0x0315  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x030c A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static long b(uk6 uk6Var, long j, y21 y21Var) {
        int i;
        char c;
        int i2;
        nf3 nf3Var;
        int i3;
        int i4;
        int read;
        int i5;
        int i6;
        long j2;
        int i7;
        sk6 sk6Var;
        byte b;
        y21 y21Var2 = y21Var;
        int read2 = y21Var2.a(uk6Var) ? -1 : uk6Var.read();
        int i8 = 0;
        while (true) {
            byte b2 = 19;
            int[][] iArr = sk6.m;
            int i9 = 4;
            if (read2 == -1) {
                break;
            }
            if (i8 == 255 && (read2 & jq7.A3) == 224) {
                uk6Var.mark(2);
                int read3 = y21Var2.a(uk6Var) ? -1 : uk6Var.read();
                if (read3 == -1) {
                    break;
                }
                int read4 = y21Var2.a(uk6Var) ? -1 : uk6Var.read();
                if (read4 == -1) {
                    break;
                }
                char c2 = 2;
                sk6 sk6Var2 = new sk6(read2, read3, read4);
                uk6Var.reset();
                uk6Var.mark(sk6Var2.b() + 2);
                int b3 = sk6Var2.b();
                byte[] bArr = new byte[b3];
                bArr[0] = -1;
                bArr[1] = (byte) read2;
                int i10 = b3 - 2;
                int i11 = 0;
                while (i11 < i10) {
                    c = 3;
                    i2 = 5;
                    try {
                        int read5 = uk6Var.read(bArr, 2 + i11, i10 - i11);
                        if (read5 <= 0) {
                            throw new EOFException();
                        }
                        i11 += read5;
                    } catch (EOFException unused) {
                        i = 1;
                        nf3Var = null;
                        if (nf3Var == null) {
                            throw new qk6("No audio frame");
                        }
                        byte[] bArr2 = (byte[]) nf3Var.b;
                        sk6 sk6Var3 = (sk6) nf3Var.c;
                        int i12 = iArr[sk6Var3.e][sk6Var3.a];
                        int i13 = i12 + 4;
                        if (bArr2.length < i12 + 16 || i13 < 0 || bArr2.length < i12 + 12 || !(((b = bArr2[i13]) == 88 && bArr2[i12 + 5] == 105 && bArr2[i12 + 6] == 110 && bArr2[i12 + 7] == 103) || (b == 73 && bArr2[i12 + 5] == 110 && bArr2[i12 + 6] == 102 && bArr2[i12 + 7] == 111))) {
                            if (bArr2.length >= 62 && bArr2[36] == 86 && bArr2[37] == 66 && bArr2[38] == 82 && bArr2[39] == 73) {
                                i3 = (bArr2[53] & 255) | ((bArr2[50] & 255) << 24) | ((bArr2[51] & 255) << 16) | ((bArr2[52] & 255) << 8);
                            }
                            i3 = -1;
                        } else {
                            if ((bArr2[i12 + 11] & 1) != 0) {
                                i3 = ((bArr2[i12 + 12] & 255) << 24) | ((bArr2[i12 + 13] & 255) << 16) | ((bArr2[i12 + 14] & 255) << 8) | (bArr2[i12 + 15] & 255);
                            }
                            i3 = -1;
                        }
                        if (i3 > 0) {
                            return sk6Var3.c(i3 * bArr2.length);
                        }
                        long length = uk6Var.b - bArr2.length;
                        long length2 = bArr2.length;
                        int a = sk6Var3.a();
                        long j3 = a;
                        int c3 = 10000 / ((int) sk6Var3.c(sk6Var3.b()));
                        int i14 = 0;
                        int i15 = i;
                        while (true) {
                            sk6 sk6Var4 = (sk6) nf3Var.c;
                            if (i15 == c3 && i14 == 0 && j > 0) {
                                return sk6Var4.c(j - length);
                            }
                            uk6Var.mark(i9);
                            if (y21Var2.a(uk6Var)) {
                                i4 = i9;
                                read = -1;
                            } else {
                                i4 = i9;
                                read = uk6Var.read();
                            }
                            int read6 = y21Var2.a(uk6Var) ? -1 : uk6Var.read();
                            i5 = c3;
                            if (read == -1 || read6 == -1) {
                                i6 = i14;
                            } else {
                                if (read == 255 && (read6 & jq7.A3) == 224) {
                                    int read7 = y21Var2.a(uk6Var) ? -1 : uk6Var.read();
                                    int read8 = y21Var2.a(uk6Var) ? -1 : uk6Var.read();
                                    i6 = i14;
                                    if (read7 != -1 && read8 != -1) {
                                        try {
                                            sk6Var = new sk6(read6, read7, read8);
                                            j2 = length;
                                            i7 = i2;
                                        } catch (qk6 e) {
                                            int i16 = uk6Var.d + 1;
                                            uk6Var.d = i16;
                                            j2 = length;
                                            i7 = i2;
                                            if (i16 > i7) {
                                                throw e;
                                            }
                                            sk6Var = null;
                                        }
                                        if (sk6Var != null && sk6Var.d(sk6Var4)) {
                                            int b4 = sk6Var.b();
                                            byte[] bArr3 = new byte[b4];
                                            bArr3[0] = (byte) read;
                                            bArr3[i] = (byte) read6;
                                            bArr3[c2] = (byte) read7;
                                            bArr3[c] = (byte) read8;
                                            int i17 = b4 - 4;
                                            int i18 = 0;
                                            while (i18 < i17) {
                                                try {
                                                    int read9 = uk6Var.read(bArr3, i4 + i18, i17 - i18);
                                                    if (read9 <= 0) {
                                                        throw new EOFException();
                                                    }
                                                    i18 += read9;
                                                } catch (EOFException unused2) {
                                                    nf3Var = null;
                                                    if (nf3Var != null) {
                                                        return (((length2 * 1000) * i15) << c) / j3;
                                                    }
                                                    int a2 = ((sk6) nf3Var.c).a();
                                                    i14 = a2 != a ? i : i6;
                                                    j3 += a2;
                                                    length2 += ((byte[]) nf3Var.b).length;
                                                    i15++;
                                                    y21Var2 = y21Var;
                                                    i2 = i7;
                                                    i9 = i4;
                                                    c3 = i5;
                                                    length = j2;
                                                }
                                            }
                                            nf3Var = new nf3((Object) sk6Var, (Object) bArr3, (byte) 19);
                                            if (nf3Var != null) {
                                            }
                                        }
                                    }
                                } else {
                                    i6 = i14;
                                    j2 = length;
                                    i7 = i2;
                                }
                                uk6Var.reset();
                                nf3Var = null;
                                if (nf3Var != null) {
                                }
                            }
                            j2 = length;
                            i7 = i2;
                            nf3Var = null;
                            if (nf3Var != null) {
                            }
                            j3 += a2;
                            length2 += ((byte[]) nf3Var.b).length;
                            i15++;
                            y21Var2 = y21Var;
                            i2 = i7;
                            i9 = i4;
                            c3 = i5;
                            length = j2;
                        }
                    }
                }
                c = 3;
                i2 = 5;
                nf3Var = new nf3(sk6Var2, bArr, b2);
                if (sk6Var2.g == 0 && sk6Var2.b == 1) {
                    rk6 rk6Var = new rk6();
                    rk6Var.a = (short) -1;
                    rk6Var.a(bArr[2]);
                    rk6Var.a(bArr[3]);
                    i = 1;
                    int i19 = iArr[sk6Var2.e][sk6Var2.a];
                    for (int i20 = 0; i20 < i19; i20++) {
                        rk6Var.a(bArr[i20 + 6]);
                    }
                } else {
                    i = 1;
                }
                int read10 = y21Var2.a(uk6Var) ? -1 : uk6Var.read();
                int read11 = y21Var2.a(uk6Var) ? -1 : uk6Var.read();
                if (read10 == -1 || read11 == -1) {
                    break;
                }
                if (read10 == 255 && (read11 & jq7.c4) == (read2 & jq7.c4)) {
                    int read12 = y21Var2.a(uk6Var) ? -1 : uk6Var.read();
                    int read13 = y21Var2.a(uk6Var) ? -1 : uk6Var.read();
                    if (read12 == -1 || read13 == -1) {
                        break;
                    }
                    if (new sk6(read11, read12, read13).d(sk6Var2)) {
                        uk6Var.reset();
                        long j4 = i10;
                        long j5 = 0;
                        while (j5 < j4) {
                            long skip = uk6Var.skip(j4 - j5);
                            if (skip <= 0) {
                                throw new EOFException();
                            }
                            j5 += skip;
                        }
                    }
                }
                uk6Var.reset();
            }
            i8 = read2;
            read2 = y21Var2.a(uk6Var) ? -1 : uk6Var.read();
        }
    }
}
