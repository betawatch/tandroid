// default package

import android.util.SparseArray;
import java.util.ArrayList;
import java.util.Arrays;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class qq5 implements e24 {
    public final yha a;
    public final boolean b;
    public final boolean c;
    public long g;
    public String i;
    public vmc j;
    public pq5 k;
    public boolean l;
    public boolean n;
    public final boolean[] h = new boolean[3];
    public final cy7 d = new cy7(7);
    public final cy7 e = new cy7(8);
    public final cy7 f = new cy7(6);
    public long m = -9223372036854775807L;
    public final ye8 o = new ye8();

    public qq5(yha yhaVar, boolean z, boolean z2) {
        this.a = yhaVar;
        this.b = z;
        this.c = z2;
    }

    @Override // e24
    public final void a(ye8 ye8Var) {
        int i;
        this.j.getClass();
        String str = ayc.a;
        int i2 = ye8Var.b;
        int i3 = ye8Var.c;
        byte[] bArr = ye8Var.a;
        this.g += ye8Var.a();
        this.j.e(ye8Var.a(), ye8Var);
        while (true) {
            int b = v3e.b(bArr, i2, i3, this.h);
            if (b == i3) {
                h(i2, i3, bArr);
                return;
            }
            int i4 = bArr[b + 3] & 31;
            if (b <= 0 || bArr[b - 1] != 0) {
                i = 3;
            } else {
                b--;
                i = 4;
            }
            int i5 = b;
            int i6 = i;
            int i7 = i5 - i2;
            if (i7 > 0) {
                h(i2, i5, bArr);
            }
            int i8 = i3 - i5;
            long j = this.g - i8;
            b(i8, i7 < 0 ? -i7 : 0, j, this.m);
            i(j, i4, this.m);
            i2 = i5 + i6;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:28:0x01b4, code lost:
    
        if (r3.j == r4.j) goto L42;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x01be, code lost:
    
        if (r8 != 0) goto L46;
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x01d0, code lost:
    
        if (r3.n == r4.n) goto L53;
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x01e1, code lost:
    
        if (r3.p == r4.p) goto L60;
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x01ef, code lost:
    
        if (r3.l == r4.l) goto L74;
     */
    /* JADX WARN: Code restructure failed: missing block: B:65:0x024b, code lost:
    
        if (r3 != 1) goto L90;
     */
    /* JADX WARN: Removed duplicated region for block: B:11:0x017a  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x022c  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0248  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x025a  */
    /* JADX WARN: Removed duplicated region for block: B:72:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:74:0x024f  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x023f  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x0209  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0158  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b(int i, int i2, long j, long j2) {
        int i3;
        boolean z;
        cy7 cy7Var;
        pq5 pq5Var;
        boolean z2;
        long j3;
        boolean z3;
        int i4;
        boolean z4;
        boolean z5;
        boolean z6;
        int i5;
        y35 y35Var = this.a.d;
        if (!this.l || this.k.c) {
            cy7 cy7Var2 = this.d;
            cy7Var2.b(i2);
            cy7 cy7Var3 = this.e;
            cy7Var3.b(i2);
            boolean z7 = this.l;
            boolean z8 = cy7Var2.c;
            if (z7) {
                i3 = 2;
                z = false;
                if (z8) {
                    ky7 k = v3e.k(3, cy7Var2.e, cy7Var2.d);
                    y35Var.o(k.s);
                    this.k.d.append(k.d, k);
                    cy7Var2.c();
                } else if (cy7Var3.c) {
                    s25 s25Var = new s25(cy7Var3.d, 4, cy7Var3.e);
                    int i6 = s25Var.i();
                    int i7 = s25Var.i();
                    s25Var.m();
                    this.k.e.append(i6, new jy7(i6, i7, s25Var.g()));
                    cy7Var3.c();
                }
            } else if (z8 && cy7Var3.c) {
                ArrayList arrayList = new ArrayList();
                arrayList.add(Arrays.copyOf(cy7Var2.d, cy7Var2.e));
                arrayList.add(Arrays.copyOf(cy7Var3.d, cy7Var3.e));
                ky7 k2 = v3e.k(3, cy7Var2.e, cy7Var2.d);
                int i8 = k2.s;
                s25 s25Var2 = new s25(cy7Var3.d, 4, cy7Var3.e);
                int i9 = s25Var2.i();
                int i10 = s25Var2.i();
                s25Var2.m();
                i3 = 2;
                jy7 jy7Var = new jy7(i9, i10, s25Var2.g());
                int i11 = k2.a;
                int i12 = k2.b;
                z = false;
                int i13 = k2.c;
                byte[] bArr = ip2.a;
                String format = String.format("avc1.%02X%02X%02X", Integer.valueOf(i11), Integer.valueOf(i12), Integer.valueOf(i13));
                vmc vmcVar = this.j;
                hx4 hx4Var = new hx4();
                hx4Var.a = this.i;
                hx4Var.r = zt7.n("video/mp2t");
                hx4Var.s = zt7.n("video/avc");
                hx4Var.k = format;
                hx4Var.z = k2.e;
                hx4Var.A = k2.f;
                hx4Var.K = new tq2(k2.p, k2.q, k2.r, null, k2.h + 8, k2.i + 8);
                hx4Var.H = k2.g;
                hx4Var.v = arrayList;
                hx4Var.u = i8;
                xyb.t(hx4Var, vmcVar);
                this.l = true;
                y35Var.o(i8);
                this.k.d.append(k2.d, k2);
                this.k.e.append(i9, jy7Var);
                cy7Var2.c();
                cy7Var3.c();
            }
            cy7Var = this.f;
            if (cy7Var.b(i2)) {
                int m = v3e.m(cy7Var.e, cy7Var.d);
                byte[] bArr2 = cy7Var.d;
                ye8 ye8Var = this.o;
                ye8Var.L(m, bArr2);
                ye8Var.N(4);
                y35Var.a(j2, ye8Var);
            }
            pq5Var = this.k;
            z2 = this.l;
            if (pq5Var.i != 9) {
                if (pq5Var.c) {
                    oq5 oq5Var = pq5Var.n;
                    oq5 oq5Var2 = pq5Var.m;
                    if (oq5Var.a) {
                        if (oq5Var2.a) {
                            ky7 ky7Var = oq5Var.c;
                            ky7Var.getClass();
                            ky7 ky7Var2 = oq5Var2.c;
                            ky7Var2.getClass();
                            int i14 = ky7Var2.m;
                            if (oq5Var.f == oq5Var2.f) {
                                if (oq5Var.g == oq5Var2.g) {
                                    if (oq5Var.h == oq5Var2.h) {
                                        if (oq5Var.i) {
                                            if (oq5Var2.i) {
                                            }
                                        }
                                        int i15 = oq5Var.d;
                                        int i16 = oq5Var2.d;
                                        if (i15 != i16) {
                                            if (i15 != 0) {
                                            }
                                        }
                                        int i17 = ky7Var.m;
                                        if (i17 == 0) {
                                            if (i14 == 0) {
                                                if (oq5Var.m == oq5Var2.m) {
                                                }
                                            }
                                        }
                                        if (i17 == 1) {
                                            if (i14 == 1) {
                                                if (oq5Var.o == oq5Var2.o) {
                                                }
                                            }
                                        }
                                        boolean z9 = oq5Var.k;
                                        if (z9 == oq5Var2.k) {
                                            if (z9) {
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
                if (pq5Var.b) {
                    oq5 oq5Var3 = pq5Var.n;
                    z3 = oq5Var3.b && ((i5 = oq5Var3.e) == 7 || i5 == i3);
                } else {
                    z3 = pq5Var.s;
                }
                boolean z10 = pq5Var.r;
                i4 = pq5Var.i;
                if (i4 != 5) {
                    z6 = z3 ? true : true;
                    z4 = false;
                    z5 = z10 | z4;
                    pq5Var.r = z5;
                    pq5Var.i = 24;
                    if (z5) {
                        return;
                    }
                    this.n = false;
                    return;
                }
                z4 = z6;
                z5 = z10 | z4;
                pq5Var.r = z5;
                pq5Var.i = 24;
                if (z5) {
                }
            }
            if (z2 && pq5Var.o) {
                long j4 = pq5Var.j;
                int i18 = i + ((int) (j - j4));
                j3 = pq5Var.q;
                if (j3 != -9223372036854775807L) {
                    long j5 = pq5Var.p;
                    if (j4 != j5) {
                        pq5Var.a.a(j3, pq5Var.r ? 1 : 0, (int) (j4 - j5), i18, null);
                    }
                }
            }
            pq5Var.p = pq5Var.j;
            pq5Var.q = pq5Var.l;
            pq5Var.r = z;
            pq5Var.o = true;
            if (pq5Var.b) {
            }
            boolean z102 = pq5Var.r;
            i4 = pq5Var.i;
            if (i4 != 5) {
            }
            z4 = z6;
            z5 = z102 | z4;
            pq5Var.r = z5;
            pq5Var.i = 24;
            if (z5) {
            }
        }
        i3 = 2;
        z = false;
        cy7Var = this.f;
        if (cy7Var.b(i2)) {
        }
        pq5Var = this.k;
        z2 = this.l;
        if (pq5Var.i != 9) {
        }
        if (z2) {
            long j42 = pq5Var.j;
            int i182 = i + ((int) (j - j42));
            j3 = pq5Var.q;
            if (j3 != -9223372036854775807L) {
            }
        }
        pq5Var.p = pq5Var.j;
        pq5Var.q = pq5Var.l;
        pq5Var.r = z;
        pq5Var.o = true;
        if (pq5Var.b) {
        }
        boolean z1022 = pq5Var.r;
        i4 = pq5Var.i;
        if (i4 != 5) {
        }
        z4 = z6;
        z5 = z1022 | z4;
        pq5Var.r = z5;
        pq5Var.i = 24;
        if (z5) {
        }
    }

    @Override // e24
    public final void c() {
        this.g = 0L;
        this.n = false;
        this.m = -9223372036854775807L;
        v3e.a(this.h);
        this.d.c();
        this.e.c();
        this.f.c();
        this.a.d.d(0);
        pq5 pq5Var = this.k;
        if (pq5Var != null) {
            pq5Var.k = false;
            pq5Var.o = false;
            oq5 oq5Var = pq5Var.n;
            oq5Var.b = false;
            oq5Var.a = false;
        }
    }

    @Override // e24
    public final void e() {
        this.j.getClass();
        String str = ayc.a;
        this.a.d.d(0);
        b(0, 0, this.g, this.m);
        i(this.g, 9, this.m);
        b(0, 0, this.g, this.m);
    }

    @Override // e24
    public final void f(int i, long j) {
        this.m = j;
        this.n |= (i & 2) != 0;
    }

    @Override // e24
    public final void g(vf4 vf4Var, rrc rrcVar) {
        rrcVar.a();
        rrcVar.b();
        this.i = rrcVar.e;
        rrcVar.b();
        vmc n1 = vf4Var.n1(rrcVar.d, 2);
        this.j = n1;
        this.k = new pq5(n1, this.b, this.c);
        this.a.b(vf4Var, rrcVar);
    }

    /* JADX WARN: Removed duplicated region for block: B:46:0x00f0  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00f5  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0105  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x0124  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x0100  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x00f2  */
    /* JADX WARN: Type inference failed for: r2v2, types: [byte[], java.io.Serializable] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void h(int i, int i2, byte[] bArr) {
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        int i3;
        int i4;
        int i5;
        int i6;
        int j;
        int i7;
        if (!this.l || this.k.c) {
            this.d.a(i, i2, bArr);
            this.e.a(i, i2, bArr);
        }
        this.f.a(i, i2, bArr);
        pq5 pq5Var = this.k;
        SparseArray sparseArray = pq5Var.e;
        s25 s25Var = pq5Var.f;
        if (pq5Var.k) {
            int i8 = i2 - i;
            byte[] bArr2 = pq5Var.g;
            int length = bArr2.length;
            int i9 = pq5Var.h + i8;
            if (length < i9) {
                bArr2 = Arrays.copyOf(bArr2, i9 << 1);
                pq5Var.g = bArr2;
            }
            System.arraycopy(bArr, i, bArr2, pq5Var.h, i8);
            int i10 = pq5Var.h + i8;
            pq5Var.h = i10;
            s25Var.e = pq5Var.g;
            s25Var.b = 0;
            s25Var.c = 0;
            s25Var.a = i10;
            s25Var.d = 0;
            s25Var.c();
            if (s25Var.d(8)) {
                s25Var.m();
                int h = s25Var.h(2);
                s25Var.n(5);
                if (s25Var.e()) {
                    s25Var.i();
                    if (s25Var.e()) {
                        int i11 = s25Var.i();
                        if (!pq5Var.c) {
                            pq5Var.k = false;
                            oq5 oq5Var = pq5Var.n;
                            oq5Var.e = i11;
                            oq5Var.b = true;
                            return;
                        }
                        if (s25Var.e()) {
                            int i12 = s25Var.i();
                            if (sparseArray.indexOfKey(i12) < 0) {
                                pq5Var.k = false;
                                return;
                            }
                            jy7 jy7Var = (jy7) sparseArray.get(i12);
                            SparseArray sparseArray2 = pq5Var.d;
                            int i13 = jy7Var.a;
                            boolean z5 = jy7Var.b;
                            ky7 ky7Var = (ky7) sparseArray2.get(i13);
                            boolean z6 = ky7Var.j;
                            int i14 = ky7Var.n;
                            int i15 = ky7Var.l;
                            if (z6) {
                                if (!s25Var.d(2)) {
                                    return;
                                } else {
                                    s25Var.n(2);
                                }
                            }
                            if (s25Var.d(i15)) {
                                int h2 = s25Var.h(i15);
                                if (ky7Var.k) {
                                    z = false;
                                    z2 = false;
                                } else {
                                    if (!s25Var.d(1)) {
                                        return;
                                    }
                                    z = s25Var.g();
                                    if (z) {
                                        if (s25Var.d(1)) {
                                            z2 = s25Var.g();
                                            z3 = true;
                                            z4 = pq5Var.i != 5;
                                            if (z4) {
                                                i3 = 0;
                                            } else if (!s25Var.e()) {
                                                return;
                                            } else {
                                                i3 = s25Var.i();
                                            }
                                            i4 = ky7Var.m;
                                            if (i4 != 0) {
                                                if (!s25Var.d(i14)) {
                                                    return;
                                                }
                                                i5 = s25Var.h(i14);
                                                if (z5 && !z) {
                                                    if (s25Var.e()) {
                                                        i7 = s25Var.j();
                                                        i6 = 0;
                                                        j = 0;
                                                        oq5 oq5Var2 = pq5Var.n;
                                                        oq5Var2.c = ky7Var;
                                                        oq5Var2.d = h;
                                                        oq5Var2.e = i11;
                                                        oq5Var2.f = h2;
                                                        oq5Var2.g = i12;
                                                        oq5Var2.h = z;
                                                        oq5Var2.i = z3;
                                                        oq5Var2.j = z2;
                                                        oq5Var2.k = z4;
                                                        oq5Var2.l = i3;
                                                        oq5Var2.m = i5;
                                                        oq5Var2.n = i7;
                                                        oq5Var2.o = i6;
                                                        oq5Var2.p = j;
                                                        oq5Var2.a = true;
                                                        oq5Var2.b = true;
                                                        pq5Var.k = false;
                                                    }
                                                    return;
                                                }
                                            } else {
                                                if (i4 == 1 && !ky7Var.o) {
                                                    if (s25Var.e()) {
                                                        int j2 = s25Var.j();
                                                        if (!z5 || z) {
                                                            i6 = j2;
                                                            i5 = 0;
                                                            i7 = 0;
                                                            j = 0;
                                                            oq5 oq5Var22 = pq5Var.n;
                                                            oq5Var22.c = ky7Var;
                                                            oq5Var22.d = h;
                                                            oq5Var22.e = i11;
                                                            oq5Var22.f = h2;
                                                            oq5Var22.g = i12;
                                                            oq5Var22.h = z;
                                                            oq5Var22.i = z3;
                                                            oq5Var22.j = z2;
                                                            oq5Var22.k = z4;
                                                            oq5Var22.l = i3;
                                                            oq5Var22.m = i5;
                                                            oq5Var22.n = i7;
                                                            oq5Var22.o = i6;
                                                            oq5Var22.p = j;
                                                            oq5Var22.a = true;
                                                            oq5Var22.b = true;
                                                            pq5Var.k = false;
                                                        }
                                                        if (s25Var.e()) {
                                                            j = s25Var.j();
                                                            i7 = 0;
                                                            i6 = j2;
                                                            i5 = 0;
                                                            oq5 oq5Var222 = pq5Var.n;
                                                            oq5Var222.c = ky7Var;
                                                            oq5Var222.d = h;
                                                            oq5Var222.e = i11;
                                                            oq5Var222.f = h2;
                                                            oq5Var222.g = i12;
                                                            oq5Var222.h = z;
                                                            oq5Var222.i = z3;
                                                            oq5Var222.j = z2;
                                                            oq5Var222.k = z4;
                                                            oq5Var222.l = i3;
                                                            oq5Var222.m = i5;
                                                            oq5Var222.n = i7;
                                                            oq5Var222.o = i6;
                                                            oq5Var222.p = j;
                                                            oq5Var222.a = true;
                                                            oq5Var222.b = true;
                                                            pq5Var.k = false;
                                                        }
                                                        return;
                                                    }
                                                    return;
                                                }
                                                i5 = 0;
                                            }
                                            i6 = 0;
                                            i7 = 0;
                                            j = 0;
                                            oq5 oq5Var2222 = pq5Var.n;
                                            oq5Var2222.c = ky7Var;
                                            oq5Var2222.d = h;
                                            oq5Var2222.e = i11;
                                            oq5Var2222.f = h2;
                                            oq5Var2222.g = i12;
                                            oq5Var2222.h = z;
                                            oq5Var2222.i = z3;
                                            oq5Var2222.j = z2;
                                            oq5Var2222.k = z4;
                                            oq5Var2222.l = i3;
                                            oq5Var2222.m = i5;
                                            oq5Var2222.n = i7;
                                            oq5Var2222.o = i6;
                                            oq5Var2222.p = j;
                                            oq5Var2222.a = true;
                                            oq5Var2222.b = true;
                                            pq5Var.k = false;
                                        }
                                        return;
                                    }
                                    z2 = false;
                                }
                                z3 = z2;
                                if (pq5Var.i != 5) {
                                }
                                if (z4) {
                                }
                                i4 = ky7Var.m;
                                if (i4 != 0) {
                                }
                                i6 = 0;
                                i7 = 0;
                                j = 0;
                                oq5 oq5Var22222 = pq5Var.n;
                                oq5Var22222.c = ky7Var;
                                oq5Var22222.d = h;
                                oq5Var22222.e = i11;
                                oq5Var22222.f = h2;
                                oq5Var22222.g = i12;
                                oq5Var22222.h = z;
                                oq5Var22222.i = z3;
                                oq5Var22222.j = z2;
                                oq5Var22222.k = z4;
                                oq5Var22222.l = i3;
                                oq5Var22222.m = i5;
                                oq5Var22222.n = i7;
                                oq5Var22222.o = i6;
                                oq5Var22222.p = j;
                                oq5Var22222.a = true;
                                oq5Var22222.b = true;
                                pq5Var.k = false;
                            }
                        }
                    }
                }
            }
        }
    }

    public final void i(long j, int i, long j2) {
        if (!this.l || this.k.c) {
            this.d.d(i);
            this.e.d(i);
        }
        this.f.d(i);
        pq5 pq5Var = this.k;
        boolean z = this.n;
        pq5Var.i = i;
        pq5Var.l = j2;
        pq5Var.j = j;
        pq5Var.s = z;
        if (!pq5Var.b || i != 1) {
            if (!pq5Var.c) {
                return;
            }
            if (i != 5 && i != 1 && i != 2) {
                return;
            }
        }
        oq5 oq5Var = pq5Var.m;
        pq5Var.m = pq5Var.n;
        pq5Var.n = oq5Var;
        oq5Var.b = false;
        oq5Var.a = false;
        pq5Var.h = 0;
        pq5Var.k = true;
    }

    @Override // e24
    public final void d() {
    }
}
