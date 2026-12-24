// default package

import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Locale;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class hy5 extends pnf {
    public static final ff5 b = new ff5((byte) 6);
    public static final ff5 c = new ff5((byte) 7);
    public final fy5 a;

    public hy5(fy5 fy5Var) {
        this.a = fy5Var;
    }

    public static kq d(ye8 ye8Var, int i, int i2) {
        int v;
        String concat;
        int A = ye8Var.A();
        Charset s = s(A);
        int i3 = i - 1;
        byte[] bArr = new byte[i3];
        ye8Var.k(0, i3, bArr);
        if (i2 == 2) {
            concat = "image/" + mge.c(new String(bArr, 0, 3, StandardCharsets.ISO_8859_1));
            if ("image/jpg".equals(concat)) {
                concat = "image/jpeg";
            }
            v = 2;
        } else {
            v = v(0, bArr);
            String c2 = mge.c(new String(bArr, 0, v, StandardCharsets.ISO_8859_1));
            concat = c2.indexOf(47) == -1 ? "image/".concat(c2) : c2;
        }
        int i4 = bArr[v + 1] & 255;
        int i5 = v + 2;
        int u = u(i5, A, bArr);
        String str = new String(bArr, i5, u - i5, s);
        int r = r(A) + u;
        return new kq(i4, concat, str, i3 <= r ? ayc.b : Arrays.copyOfRange(bArr, r, i3));
    }

    public static ym1 e(ye8 ye8Var, int i, int i2, boolean z, int i3, fy5 fy5Var) {
        int i4 = ye8Var.b;
        int v = v(i4, ye8Var.a);
        String str = new String(ye8Var.a, i4, v - i4, StandardCharsets.ISO_8859_1);
        ye8Var.N(v + 1);
        int m = ye8Var.m();
        int m2 = ye8Var.m();
        if (m > m2) {
            return null;
        }
        long C = ye8Var.C();
        if (C == 4294967295L) {
            C = -1;
        }
        long C2 = ye8Var.C();
        long j = C2 == 4294967295L ? -1L : C2;
        ArrayList arrayList = new ArrayList();
        int i5 = i4 + i;
        while (ye8Var.b < i5) {
            iy5 h = h(i2, ye8Var, z, i3, fy5Var);
            if (h != null) {
                arrayList.add(h);
            }
        }
        return new ym1(str, m, m2, C, j, (iy5[]) arrayList.toArray(new iy5[0]));
    }

    public static an1 f(ye8 ye8Var, int i, int i2, boolean z, int i3, fy5 fy5Var) {
        int i4 = ye8Var.b;
        int v = v(i4, ye8Var.a);
        String str = new String(ye8Var.a, i4, v - i4, StandardCharsets.ISO_8859_1);
        ye8Var.N(v + 1);
        int A = ye8Var.A();
        boolean z2 = (A & 2) != 0;
        boolean z3 = (A & 1) != 0;
        int A2 = ye8Var.A();
        String[] strArr = new String[A2];
        for (int i5 = 0; i5 < A2; i5++) {
            int i6 = ye8Var.b;
            int v2 = v(i6, ye8Var.a);
            strArr[i5] = new String(ye8Var.a, i6, v2 - i6, StandardCharsets.ISO_8859_1);
            ye8Var.N(v2 + 1);
        }
        ArrayList arrayList = new ArrayList();
        int i7 = i4 + i;
        while (ye8Var.b < i7) {
            iy5 h = h(i2, ye8Var, z, i3, fy5Var);
            if (h != null) {
                arrayList.add(h);
            }
        }
        return new an1(str, z2, z3, strArr, (iy5[]) arrayList.toArray(new iy5[0]));
    }

    public static wr2 g(int i, ye8 ye8Var) {
        if (i < 4) {
            return null;
        }
        int A = ye8Var.A();
        Charset s = s(A);
        byte[] bArr = new byte[3];
        ye8Var.k(0, 3, bArr);
        String str = new String(bArr, 0, 3);
        int i2 = i - 4;
        byte[] bArr2 = new byte[i2];
        ye8Var.k(0, i2, bArr2);
        int u = u(0, A, bArr2);
        String str2 = new String(bArr2, 0, u, s);
        int r = r(A) + u;
        return new wr2(str, str2, l(bArr2, r, u(r, A, bArr2), s));
    }

    /* JADX WARN: Code restructure failed: missing block: B:153:0x0195, code lost:
    
        if (r5 == 67) goto L133;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0247  */
    /* JADX WARN: Type inference failed for: r12v1 */
    /* JADX WARN: Type inference failed for: r12v2, types: [iy5] */
    /* JADX WARN: Type inference failed for: r12v4 */
    /* JADX WARN: Type inference failed for: r1v1 */
    /* JADX WARN: Type inference failed for: r1v11 */
    /* JADX WARN: Type inference failed for: r1v12 */
    /* JADX WARN: Type inference failed for: r1v13 */
    /* JADX WARN: Type inference failed for: r1v14 */
    /* JADX WARN: Type inference failed for: r1v15 */
    /* JADX WARN: Type inference failed for: r1v17 */
    /* JADX WARN: Type inference failed for: r1v2, types: [int] */
    /* JADX WARN: Type inference failed for: r1v20 */
    /* JADX WARN: Type inference failed for: r1v21 */
    /* JADX WARN: Type inference failed for: r1v22 */
    /* JADX WARN: Type inference failed for: r1v23 */
    /* JADX WARN: Type inference failed for: r1v24, types: [ye8] */
    /* JADX WARN: Type inference failed for: r1v25 */
    /* JADX WARN: Type inference failed for: r1v27 */
    /* JADX WARN: Type inference failed for: r1v28 */
    /* JADX WARN: Type inference failed for: r1v29 */
    /* JADX WARN: Type inference failed for: r1v30 */
    /* JADX WARN: Type inference failed for: r1v4 */
    /* JADX WARN: Type inference failed for: r1v5 */
    /* JADX WARN: Type inference failed for: r1v6 */
    /* JADX WARN: Type inference failed for: r1v7, types: [ye8] */
    /* JADX WARN: Type inference failed for: r1v8, types: [ye8] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static iy5 h(int i, ye8 ye8Var, boolean z, int i2, fy5 fy5Var) {
        int E;
        int i3;
        ?? r1;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        boolean z6;
        int i4;
        int i5;
        int i6;
        Throwable th;
        ?? r12;
        ye8 ye8Var2;
        ot7 el0Var;
        int i7 = i;
        int A = ye8Var.A();
        int A2 = ye8Var.A();
        int A3 = ye8Var.A();
        int A4 = i7 >= 3 ? ye8Var.A() : 0;
        if (i7 == 4) {
            E = ye8Var.E();
            if (!z) {
                E = (((E >> 24) & j38.d4) << 21) | (E & j38.d4) | (((E >> 8) & j38.d4) << 7) | (((E >> 16) & j38.d4) << 14);
            }
        } else {
            E = i7 == 3 ? ye8Var.E() : ye8Var.D();
        }
        int i8 = E;
        int H = i7 >= 3 ? ye8Var.H() : 0;
        if (A == 0 && A2 == 0 && A3 == 0 && A4 == 0 && i8 == 0 && H == 0) {
            ye8Var.N(ye8Var.c);
            return null;
        }
        int i9 = ye8Var.b + i8;
        if (i9 > ye8Var.c) {
            j3e.g("Id3Decoder", "Frame size exceeds remaining tag data");
            ye8Var.N(ye8Var.c);
            return null;
        }
        if (fy5Var != null) {
            boolean d = fy5Var.d(i7, A, A2, A3, A4);
            i7 = i7;
            r1 = A;
            i3 = A2;
            if (!d) {
                ye8Var.N(i9);
                return null;
            }
        } else {
            i3 = A2;
            r1 = A;
        }
        if (i7 == 3) {
            z2 = (H & 128) != 0;
            z5 = (H & 64) != 0;
            z6 = false;
            z4 = (H & 32) != 0;
            z3 = z2;
        } else if (i7 == 4) {
            boolean z7 = (H & 64) != 0;
            boolean z8 = (H & 8) != 0;
            z5 = (H & 4) != 0;
            z6 = (H & 2) != 0;
            z3 = (H & 1) != 0;
            boolean z9 = z8;
            z4 = z7;
            z2 = z9;
        } else {
            z2 = false;
            z3 = false;
            z4 = false;
            z5 = false;
            z6 = false;
        }
        if (z2 || z5) {
            j3e.g("Id3Decoder", "Skipping unsupported compressed or encrypted frame");
            ye8Var.N(i9);
            return null;
        }
        if (z4) {
            i8--;
            ye8Var.O(1);
        }
        if (z3) {
            i8 -= 4;
            ye8Var.O(4);
        }
        if (z6) {
            i8 = w(i8, ye8Var);
        }
        try {
            try {
            } catch (Throwable th2) {
                th = th2;
                r1 = ye8Var;
            }
        } catch (Exception | OutOfMemoryError e) {
            e = e;
            int i10 = i8;
            i8 = i3;
            i3 = i10;
            i4 = r1;
            i5 = A3;
            i6 = A4;
            r1 = ye8Var;
            th = null;
        }
        if (r1 == 84 && i3 == 88 && A3 == 88 && (i7 == 2 || A4 == 88)) {
            el0Var = o(i8, ye8Var);
        } else if (r1 == 84) {
            el0Var = m(i8, ye8Var, t(i7, r1, i3, A3, A4));
        } else if (r1 == 87 && i3 == 88 && A3 == 88 && (i7 == 2 || A4 == 88)) {
            el0Var = q(i8, ye8Var);
        } else if (r1 == 87) {
            el0Var = p(i8, ye8Var, t(i7, r1, i3, A3, A4));
        } else {
            if (r1 != 80 || i3 != 82 || A3 != 73 || A4 != 86) {
                th = null;
                try {
                } catch (Exception | OutOfMemoryError e2) {
                    e = e2;
                    int i11 = i8;
                    i8 = i3;
                    i3 = i11;
                    i4 = r1;
                    i5 = A3;
                    i6 = A4;
                    r1 = ye8Var;
                }
                if (r1 == 71 && i3 == 69 && A3 == 79 && (A4 == 66 || i7 == 2)) {
                    el0Var = i(i8, ye8Var);
                } else {
                    if (i7 != 2) {
                        if (r1 == 65) {
                            if (i3 == 80) {
                                if (A3 == 73) {
                                }
                            }
                        }
                        if (r1 == 67) {
                        }
                        if (r1 != 67) {
                        }
                        int i12 = i8;
                        i8 = i3;
                        i3 = i12;
                        i4 = r1;
                        i5 = A3;
                        i6 = A4;
                        if (i4 != 67) {
                        }
                        i7 = i;
                        ye8Var2 = ye8Var;
                        if (i4 != 77) {
                        }
                        String t = t(i7, i4, i8, i5, i6);
                        byte[] bArr = new byte[i3];
                        ye8Var2.k(0, i3, bArr);
                        el0Var = new el0(t, bArr);
                        r1 = ye8Var2;
                        r1.N(i9);
                        r12 = el0Var;
                        e = th;
                        if (r12 == 0) {
                        }
                        return r12;
                    }
                    if (r1 == 80 && i3 == 73 && A3 == 67) {
                        el0Var = d(ye8Var, i8, i7);
                    }
                    if (r1 == 67 || i3 != 79 || A3 != 77 || (A4 != 77 && i7 != 2)) {
                        if (r1 != 67 && i3 == 72 && A3 == 65 && A4 == 80) {
                            int i13 = i8;
                            i8 = i3;
                            i3 = i13;
                            i4 = r1;
                            i5 = A3;
                            i6 = A4;
                            try {
                                el0Var = e(ye8Var, i3, i7, z, i2, fy5Var);
                                i7 = i;
                                r1 = ye8Var;
                            } catch (Exception e3) {
                                e = e3;
                                i7 = i;
                                r1 = ye8Var;
                                r1.N(i9);
                                r12 = th;
                                if (r12 == 0) {
                                }
                                return r12;
                            } catch (OutOfMemoryError e4) {
                                e = e4;
                                i7 = i;
                                r1 = ye8Var;
                                r1.N(i9);
                                r12 = th;
                                if (r12 == 0) {
                                }
                                return r12;
                            } catch (Throwable th3) {
                                th = th3;
                                r1 = ye8Var;
                                r1.N(i9);
                                throw th;
                            }
                        } else {
                            int i122 = i8;
                            i8 = i3;
                            i3 = i122;
                            i4 = r1;
                            i5 = A3;
                            i6 = A4;
                            try {
                                if (i4 != 67 && i8 == 84 && i5 == 79 && i6 == 67) {
                                    i7 = i;
                                    ye8 ye8Var3 = ye8Var;
                                    el0Var = f(ye8Var3, i3, i7, z, i2, fy5Var);
                                    r1 = ye8Var3;
                                } else {
                                    i7 = i;
                                    ye8Var2 = ye8Var;
                                    if (i4 != 77 && i8 == 76 && i5 == 76 && i6 == 84) {
                                        el0Var = j(i3, ye8Var2);
                                        r1 = ye8Var2;
                                    } else {
                                        String t2 = t(i7, i4, i8, i5, i6);
                                        byte[] bArr2 = new byte[i3];
                                        ye8Var2.k(0, i3, bArr2);
                                        el0Var = new el0(t2, bArr2);
                                        r1 = ye8Var2;
                                    }
                                }
                            } catch (Exception e5) {
                                e = e5;
                                r1.N(i9);
                                r12 = th;
                                if (r12 == 0) {
                                }
                                return r12;
                            } catch (OutOfMemoryError e6) {
                                e = e6;
                                r1.N(i9);
                                r12 = th;
                                if (r12 == 0) {
                                }
                                return r12;
                            } catch (Throwable th4) {
                                th = th4;
                                r1.N(i9);
                                throw th;
                            }
                        }
                        r1.N(i9);
                        r12 = el0Var;
                        e = th;
                        if (r12 == 0) {
                            j3e.h("Id3Decoder", "Failed to decode frame: id=" + t(i7, i4, i8, i5, i6) + ", frameSize=" + i3, e);
                        }
                        return r12;
                    }
                    el0Var = g(i8, ye8Var);
                }
                int i14 = i8;
                i8 = i3;
                i3 = i14;
                i4 = r1;
                i5 = A3;
                i6 = A4;
                r1 = ye8Var;
                r1.N(i9);
                r12 = el0Var;
                e = th;
                if (r12 == 0) {
                }
                return r12;
            }
            el0Var = k(i8, ye8Var);
        }
        int i15 = i8;
        i8 = i3;
        i3 = i15;
        i4 = r1;
        i5 = A3;
        i6 = A4;
        r1 = ye8Var;
        th = null;
        r1.N(i9);
        r12 = el0Var;
        e = th;
        if (r12 == 0) {
        }
        return r12;
    }

    public static m45 i(int i, ye8 ye8Var) {
        int A = ye8Var.A();
        Charset s = s(A);
        int i2 = i - 1;
        byte[] bArr = new byte[i2];
        ye8Var.k(0, i2, bArr);
        int v = v(0, bArr);
        String n = zt7.n(new String(bArr, 0, v, StandardCharsets.ISO_8859_1));
        int i3 = v + 1;
        int u = u(i3, A, bArr);
        String l = l(bArr, i3, u, s);
        int r = r(A) + u;
        int u2 = u(r, A, bArr);
        String l2 = l(bArr, r, u2, s);
        int r2 = r(A) + u2;
        return new m45(n, i2 <= r2 ? ayc.b : Arrays.copyOfRange(bArr, r2, i2), l, l2);
    }

    public static iu7 j(int i, ye8 ye8Var) {
        int H = ye8Var.H();
        int D = ye8Var.D();
        int D2 = ye8Var.D();
        int A = ye8Var.A();
        int A2 = ye8Var.A();
        dh1 dh1Var = new dh1();
        dh1Var.k(ye8Var);
        int i2 = ((i - 10) << 3) / (A + A2);
        int[] iArr = new int[i2];
        int[] iArr2 = new int[i2];
        for (int i3 = 0; i3 < i2; i3++) {
            int f = dh1Var.f(A);
            int f2 = dh1Var.f(A2);
            iArr[i3] = f;
            iArr2[i3] = f2;
        }
        return new iu7(H, D, D2, iArr, iArr2);
    }

    public static e49 k(int i, ye8 ye8Var) {
        byte[] bArr = new byte[i];
        ye8Var.k(0, i, bArr);
        int v = v(0, bArr);
        String str = new String(bArr, 0, v, StandardCharsets.ISO_8859_1);
        int i2 = v + 1;
        return new e49(str, i <= i2 ? ayc.b : Arrays.copyOfRange(bArr, i2, i));
    }

    public static String l(byte[] bArr, int i, int i2, Charset charset) {
        return (i2 <= i || i2 > bArr.length) ? "" : new String(bArr, i, i2 - i, charset);
    }

    public static t5c m(int i, ye8 ye8Var, String str) {
        if (i < 1) {
            return null;
        }
        int A = ye8Var.A();
        int i2 = i - 1;
        byte[] bArr = new byte[i2];
        ye8Var.k(0, i2, bArr);
        return new t5c(str, null, n(A, 0, bArr));
    }

    public static zq9 n(int i, int i2, byte[] bArr) {
        if (i2 >= bArr.length) {
            return b16.u("");
        }
        z06 p = b16.p();
        int u = u(i2, i, bArr);
        while (i2 < u) {
            p.c(new String(bArr, i2, u - i2, s(i)));
            i2 = r(i) + u;
            u = u(i2, i, bArr);
        }
        zq9 g = p.g();
        return g.isEmpty() ? b16.u("") : g;
    }

    public static t5c o(int i, ye8 ye8Var) {
        if (i < 1) {
            return null;
        }
        int A = ye8Var.A();
        int i2 = i - 1;
        byte[] bArr = new byte[i2];
        ye8Var.k(0, i2, bArr);
        int u = u(0, A, bArr);
        return new t5c("TXXX", new String(bArr, 0, u, s(A)), n(A, r(A) + u, bArr));
    }

    public static bwc p(int i, ye8 ye8Var, String str) {
        byte[] bArr = new byte[i];
        ye8Var.k(0, i, bArr);
        return new bwc(str, null, new String(bArr, 0, v(0, bArr), StandardCharsets.ISO_8859_1));
    }

    public static bwc q(int i, ye8 ye8Var) {
        if (i < 1) {
            return null;
        }
        int A = ye8Var.A();
        int i2 = i - 1;
        byte[] bArr = new byte[i2];
        ye8Var.k(0, i2, bArr);
        int u = u(0, A, bArr);
        String str = new String(bArr, 0, u, s(A));
        int r = r(A) + u;
        return new bwc("WXXX", str, l(bArr, r, v(r, bArr), StandardCharsets.ISO_8859_1));
    }

    public static int r(int i) {
        return (i == 0 || i == 3) ? 1 : 2;
    }

    public static Charset s(int i) {
        return i != 1 ? i != 2 ? i != 3 ? StandardCharsets.ISO_8859_1 : StandardCharsets.UTF_8 : StandardCharsets.UTF_16BE : StandardCharsets.UTF_16;
    }

    public static String t(int i, int i2, int i3, int i4, int i5) {
        return i == 2 ? String.format(Locale.US, "%c%c%c", Integer.valueOf(i2), Integer.valueOf(i3), Integer.valueOf(i4)) : String.format(Locale.US, "%c%c%c%c", Integer.valueOf(i2), Integer.valueOf(i3), Integer.valueOf(i4), Integer.valueOf(i5));
    }

    public static int u(int i, int i2, byte[] bArr) {
        int v = v(i, bArr);
        if (i2 == 0 || i2 == 3) {
            return v;
        }
        while (v < bArr.length - 1) {
            if ((v - i) % 2 == 0 && bArr[v + 1] == 0) {
                return v;
            }
            v = v(v + 1, bArr);
        }
        return bArr.length;
    }

    public static int v(int i, byte[] bArr) {
        while (i < bArr.length) {
            if (bArr[i] == 0) {
                return i;
            }
            i++;
        }
        return bArr.length;
    }

    public static int w(int i, ye8 ye8Var) {
        byte[] bArr = ye8Var.a;
        int i2 = ye8Var.b;
        int i3 = i2;
        while (true) {
            int i4 = i3 + 1;
            if (i4 >= i2 + i) {
                return i;
            }
            if ((bArr[i3] & 255) == 255 && bArr[i4] == 0) {
                System.arraycopy(bArr, i3 + 2, bArr, i4, (i - (i3 - i2)) - 2);
                i--;
            }
            i3 = i4;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x009f, code lost:
    
        return true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x007a, code lost:
    
        if ((r10 & 128) == 0) goto L35;
     */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0082 A[Catch: all -> 0x00a0, TryCatch #0 {all -> 0x00a0, blocks: (B:3:0x0006, B:7:0x0013, B:20:0x0039, B:22:0x0041, B:27:0x0063, B:30:0x006a, B:34:0x0082, B:35:0x0084, B:37:0x0089, B:41:0x0097, B:47:0x0071, B:50:0x0078, B:54:0x0020), top: B:2:0x0006 }] */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0089 A[Catch: all -> 0x00a0, TRY_LEAVE, TryCatch #0 {all -> 0x00a0, blocks: (B:3:0x0006, B:7:0x0013, B:20:0x0039, B:22:0x0041, B:27:0x0063, B:30:0x006a, B:34:0x0082, B:35:0x0084, B:37:0x0089, B:41:0x0097, B:47:0x0071, B:50:0x0078, B:54:0x0020), top: B:2:0x0006 }] */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0092 A[ADDED_TO_REGION, EDGE_INSN: B:43:0x0092->B:24:0x0092 BREAK  A[LOOP:0: B:2:0x0006->B:41:0x0097], SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean x(ye8 ye8Var, int i, int i2, boolean z) {
        int D;
        long D2;
        int i3;
        int i4;
        int i5 = ye8Var.b;
        while (true) {
            try {
                boolean z2 = true;
                if (ye8Var.a() >= i2) {
                    if (i >= 3) {
                        D = ye8Var.m();
                        D2 = ye8Var.C();
                        i3 = ye8Var.H();
                    } else {
                        D = ye8Var.D();
                        D2 = ye8Var.D();
                        i3 = 0;
                    }
                    if (D == 0 && D2 == 0 && i3 == 0) {
                        break;
                    }
                    if (i == 4 && !z) {
                        if ((8421504 & D2) != 0) {
                            break;
                        }
                        D2 = (((D2 >> 24) & 255) << 21) | (D2 & 255) | (((D2 >> 8) & 255) << 7) | (((D2 >> 16) & 255) << 14);
                    }
                    if (i == 4) {
                        i4 = (i3 & 64) != 0 ? 1 : 0;
                        if ((i3 & 1) != 0) {
                            if (z2) {
                                i4 += 4;
                            }
                            if (D2 < i4 || ye8Var.a() < D2) {
                                break;
                                break;
                            }
                            ye8Var.O((int) D2);
                        }
                        z2 = false;
                        if (z2) {
                        }
                        if (D2 < i4) {
                            break;
                        }
                        ye8Var.O((int) D2);
                    } else {
                        if (i == 3) {
                            i4 = (i3 & 32) != 0 ? 1 : 0;
                        } else {
                            i4 = 0;
                            z2 = false;
                        }
                        if (z2) {
                        }
                        if (D2 < i4) {
                        }
                    }
                } else {
                    break;
                }
            } finally {
                ye8Var.N(i5);
            }
        }
        return false;
    }

    @Override // pnf
    public final qt7 b(st7 st7Var, ByteBuffer byteBuffer) {
        return c(byteBuffer.limit(), byteBuffer.array());
    }

    /* JADX WARN: Removed duplicated region for block: B:6:0x009f A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:8:0x00a0  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final qt7 c(int i, byte[] bArr) {
        gy5 gy5Var;
        ArrayList arrayList = new ArrayList();
        ye8 ye8Var = new ye8(i, bArr);
        boolean z = false;
        if (ye8Var.a() < 10) {
            j3e.g("Id3Decoder", "Data too short to be an ID3 tag");
        } else {
            int D = ye8Var.D();
            if (D != 4801587) {
                j3e.g("Id3Decoder", "Unexpected first three bytes of ID3 tag header: 0x".concat(String.format("%06X", Integer.valueOf(D))));
            } else {
                int A = ye8Var.A();
                if (A >= 2 && A <= 4) {
                    ye8Var.O(1);
                    int A2 = ye8Var.A();
                    int z2 = ye8Var.z();
                    if (A == 2) {
                        if ((A2 & 64) != 0) {
                            j3e.g("Id3Decoder", "Skipped ID3 tag with majorVersion=2 and undefined compression scheme");
                        }
                    } else if (A == 3) {
                        if ((A2 & 64) != 0) {
                            int m = ye8Var.m();
                            ye8Var.O(m);
                            z2 -= m + 4;
                        }
                    } else if (A == 4) {
                        if ((A2 & 64) != 0) {
                            int z3 = ye8Var.z();
                            ye8Var.O(z3 - 4);
                            z2 -= z3;
                        }
                        if ((A2 & 16) != 0) {
                            z2 -= 10;
                        }
                    }
                    gy5Var = new gy5(A, z2, A < 4 && (A2 & 128) != 0);
                    if (gy5Var != null) {
                        return null;
                    }
                    short s = gy5Var.a;
                    int i2 = ye8Var.b;
                    int i3 = s == 2 ? 6 : 10;
                    int i4 = gy5Var.c;
                    if (gy5Var.b) {
                        i4 = w(i4, ye8Var);
                    }
                    ye8Var.M(i2 + i4);
                    if (!x(ye8Var, s, i3, false)) {
                        if (s != 4 || !x(ye8Var, 4, i3, true)) {
                            j19.q(s, "Failed to validate ID3 tag with majorVersion=", "Id3Decoder");
                            return null;
                        }
                        z = true;
                    }
                    while (ye8Var.a() >= i3) {
                        iy5 h = h(s, ye8Var, z, i3, this.a);
                        if (h != null) {
                            arrayList.add(h);
                        }
                    }
                    return new qt7(arrayList);
                }
                j19.q(A, "Skipped ID3 tag with unsupported majorVersion=", "Id3Decoder");
            }
        }
        gy5Var = null;
        if (gy5Var != null) {
        }
    }
}
