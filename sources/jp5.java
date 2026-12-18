// default package

import android.util.SparseArray;
import java.util.ArrayList;
import java.util.Arrays;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class jp5 implements x04 {
    public final jga a;
    public final boolean b;
    public final boolean c;
    public long g;
    public String i;
    public rkc j;
    public ip5 k;
    public boolean l;
    public boolean n;
    public final boolean[] h = new boolean[3];
    public final rw7 d = new rw7(7);
    public final rw7 e = new rw7(8);
    public final rw7 f = new rw7(6);
    public long m = -9223372036854775807L;
    public final jd8 o = new jd8();

    public jp5(jga jgaVar, boolean z, boolean z2) {
        this.a = jgaVar;
        this.b = z;
        this.c = z2;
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
    public final void a(int i, int i2, long j, long j2) {
        int i3;
        boolean z;
        rw7 rw7Var;
        ip5 ip5Var;
        boolean z2;
        long j3;
        boolean z3;
        int i4;
        boolean z4;
        boolean z5;
        boolean z6;
        int i5;
        u25 u25Var = this.a.d;
        if (!this.l || this.k.c) {
            rw7 rw7Var2 = this.d;
            rw7Var2.b(i2);
            rw7 rw7Var3 = this.e;
            rw7Var3.b(i2);
            boolean z7 = this.l;
            boolean z8 = rw7Var2.c;
            if (z7) {
                i3 = 2;
                z = false;
                if (z8) {
                    zw7 k = h1e.k(3, rw7Var2.e, rw7Var2.d);
                    u25Var.o(k.s);
                    this.k.d.append(k.d, k);
                    rw7Var2.c();
                } else if (rw7Var3.c) {
                    o15 o15Var = new o15(rw7Var3.d, 4, rw7Var3.e);
                    int i6 = o15Var.i();
                    int i7 = o15Var.i();
                    o15Var.m();
                    this.k.e.append(i6, new yw7(i6, i7, o15Var.g()));
                    rw7Var3.c();
                }
            } else if (z8 && rw7Var3.c) {
                ArrayList arrayList = new ArrayList();
                arrayList.add(Arrays.copyOf(rw7Var2.d, rw7Var2.e));
                arrayList.add(Arrays.copyOf(rw7Var3.d, rw7Var3.e));
                zw7 k2 = h1e.k(3, rw7Var2.e, rw7Var2.d);
                int i8 = k2.s;
                o15 o15Var2 = new o15(rw7Var3.d, 4, rw7Var3.e);
                int i9 = o15Var2.i();
                int i10 = o15Var2.i();
                o15Var2.m();
                i3 = 2;
                yw7 yw7Var = new yw7(i9, i10, o15Var2.g());
                int i11 = k2.a;
                int i12 = k2.b;
                z = false;
                int i13 = k2.c;
                byte[] bArr = go2.a;
                String format = String.format("avc1.%02X%02X%02X", Integer.valueOf(i11), Integer.valueOf(i12), Integer.valueOf(i13));
                rkc rkcVar = this.j;
                dw4 dw4Var = new dw4();
                dw4Var.a = this.i;
                dw4Var.r = ns7.n("video/mp2t");
                dw4Var.s = ns7.n("video/avc");
                dw4Var.k = format;
                dw4Var.z = k2.e;
                dw4Var.A = k2.f;
                dw4Var.K = new rp2(k2.p, k2.q, k2.r, null, k2.h + 8, k2.i + 8);
                dw4Var.H = k2.g;
                dw4Var.v = arrayList;
                dw4Var.u = i8;
                cyb.t(dw4Var, rkcVar);
                this.l = true;
                u25Var.o(i8);
                this.k.d.append(k2.d, k2);
                this.k.e.append(i9, yw7Var);
                rw7Var2.c();
                rw7Var3.c();
            }
            rw7Var = this.f;
            if (rw7Var.b(i2)) {
                int m = h1e.m(rw7Var.e, rw7Var.d);
                byte[] bArr2 = rw7Var.d;
                jd8 jd8Var = this.o;
                jd8Var.L(m, bArr2);
                jd8Var.N(4);
                u25Var.a(j2, jd8Var);
            }
            ip5Var = this.k;
            z2 = this.l;
            if (ip5Var.i != 9) {
                if (ip5Var.c) {
                    hp5 hp5Var = ip5Var.n;
                    hp5 hp5Var2 = ip5Var.m;
                    if (hp5Var.a) {
                        if (hp5Var2.a) {
                            zw7 zw7Var = hp5Var.c;
                            zw7Var.getClass();
                            zw7 zw7Var2 = hp5Var2.c;
                            zw7Var2.getClass();
                            int i14 = zw7Var2.m;
                            if (hp5Var.f == hp5Var2.f) {
                                if (hp5Var.g == hp5Var2.g) {
                                    if (hp5Var.h == hp5Var2.h) {
                                        if (hp5Var.i) {
                                            if (hp5Var2.i) {
                                            }
                                        }
                                        int i15 = hp5Var.d;
                                        int i16 = hp5Var2.d;
                                        if (i15 != i16) {
                                            if (i15 != 0) {
                                            }
                                        }
                                        int i17 = zw7Var.m;
                                        if (i17 == 0) {
                                            if (i14 == 0) {
                                                if (hp5Var.m == hp5Var2.m) {
                                                }
                                            }
                                        }
                                        if (i17 == 1) {
                                            if (i14 == 1) {
                                                if (hp5Var.o == hp5Var2.o) {
                                                }
                                            }
                                        }
                                        boolean z9 = hp5Var.k;
                                        if (z9 == hp5Var2.k) {
                                            if (z9) {
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
                if (ip5Var.b) {
                    hp5 hp5Var3 = ip5Var.n;
                    z3 = hp5Var3.b && ((i5 = hp5Var3.e) == 7 || i5 == i3);
                } else {
                    z3 = ip5Var.s;
                }
                boolean z10 = ip5Var.r;
                i4 = ip5Var.i;
                if (i4 != 5) {
                    z6 = z3 ? true : true;
                    z4 = false;
                    z5 = z10 | z4;
                    ip5Var.r = z5;
                    ip5Var.i = 24;
                    if (z5) {
                        return;
                    }
                    this.n = false;
                    return;
                }
                z4 = z6;
                z5 = z10 | z4;
                ip5Var.r = z5;
                ip5Var.i = 24;
                if (z5) {
                }
            }
            if (z2 && ip5Var.o) {
                long j4 = ip5Var.j;
                int i18 = i + ((int) (j - j4));
                j3 = ip5Var.q;
                if (j3 != -9223372036854775807L) {
                    long j5 = ip5Var.p;
                    if (j4 != j5) {
                        ip5Var.a.a(j3, ip5Var.r ? 1 : 0, (int) (j4 - j5), i18, null);
                    }
                }
            }
            ip5Var.p = ip5Var.j;
            ip5Var.q = ip5Var.l;
            ip5Var.r = z;
            ip5Var.o = true;
            if (ip5Var.b) {
            }
            boolean z102 = ip5Var.r;
            i4 = ip5Var.i;
            if (i4 != 5) {
            }
            z4 = z6;
            z5 = z102 | z4;
            ip5Var.r = z5;
            ip5Var.i = 24;
            if (z5) {
            }
        }
        i3 = 2;
        z = false;
        rw7Var = this.f;
        if (rw7Var.b(i2)) {
        }
        ip5Var = this.k;
        z2 = this.l;
        if (ip5Var.i != 9) {
        }
        if (z2) {
            long j42 = ip5Var.j;
            int i182 = i + ((int) (j - j42));
            j3 = ip5Var.q;
            if (j3 != -9223372036854775807L) {
            }
        }
        ip5Var.p = ip5Var.j;
        ip5Var.q = ip5Var.l;
        ip5Var.r = z;
        ip5Var.o = true;
        if (ip5Var.b) {
        }
        boolean z1022 = ip5Var.r;
        i4 = ip5Var.i;
        if (i4 != 5) {
        }
        z4 = z6;
        z5 = z1022 | z4;
        ip5Var.r = z5;
        ip5Var.i = 24;
        if (z5) {
        }
    }

    @Override // x04
    public final void b(jd8 jd8Var) {
        int i;
        this.j.getClass();
        String str = ovc.a;
        int i2 = jd8Var.b;
        int i3 = jd8Var.c;
        byte[] bArr = jd8Var.a;
        this.g += jd8Var.a();
        this.j.e(jd8Var.a(), jd8Var);
        while (true) {
            int b = h1e.b(bArr, i2, i3, this.h);
            if (b == i3) {
                c(i2, i3, bArr);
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
                c(i2, i5, bArr);
            }
            int i8 = i3 - i5;
            long j = this.g - i8;
            a(i8, i7 < 0 ? -i7 : 0, j, this.m);
            i(j, i4, this.m);
            i2 = i5 + i6;
        }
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
    public final void c(int i, int i2, byte[] bArr) {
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
        ip5 ip5Var = this.k;
        SparseArray sparseArray = ip5Var.e;
        o15 o15Var = ip5Var.f;
        if (ip5Var.k) {
            int i8 = i2 - i;
            byte[] bArr2 = ip5Var.g;
            int length = bArr2.length;
            int i9 = ip5Var.h + i8;
            if (length < i9) {
                bArr2 = Arrays.copyOf(bArr2, i9 << 1);
                ip5Var.g = bArr2;
            }
            System.arraycopy(bArr, i, bArr2, ip5Var.h, i8);
            int i10 = ip5Var.h + i8;
            ip5Var.h = i10;
            o15Var.e = ip5Var.g;
            o15Var.b = 0;
            o15Var.c = 0;
            o15Var.a = i10;
            o15Var.d = 0;
            o15Var.c();
            if (o15Var.d(8)) {
                o15Var.m();
                int h = o15Var.h(2);
                o15Var.n(5);
                if (o15Var.e()) {
                    o15Var.i();
                    if (o15Var.e()) {
                        int i11 = o15Var.i();
                        if (!ip5Var.c) {
                            ip5Var.k = false;
                            hp5 hp5Var = ip5Var.n;
                            hp5Var.e = i11;
                            hp5Var.b = true;
                            return;
                        }
                        if (o15Var.e()) {
                            int i12 = o15Var.i();
                            if (sparseArray.indexOfKey(i12) < 0) {
                                ip5Var.k = false;
                                return;
                            }
                            yw7 yw7Var = (yw7) sparseArray.get(i12);
                            SparseArray sparseArray2 = ip5Var.d;
                            int i13 = yw7Var.a;
                            boolean z5 = yw7Var.b;
                            zw7 zw7Var = (zw7) sparseArray2.get(i13);
                            boolean z6 = zw7Var.j;
                            int i14 = zw7Var.n;
                            int i15 = zw7Var.l;
                            if (z6) {
                                if (!o15Var.d(2)) {
                                    return;
                                } else {
                                    o15Var.n(2);
                                }
                            }
                            if (o15Var.d(i15)) {
                                int h2 = o15Var.h(i15);
                                if (zw7Var.k) {
                                    z = false;
                                    z2 = false;
                                } else {
                                    if (!o15Var.d(1)) {
                                        return;
                                    }
                                    z = o15Var.g();
                                    if (z) {
                                        if (o15Var.d(1)) {
                                            z2 = o15Var.g();
                                            z3 = true;
                                            z4 = ip5Var.i != 5;
                                            if (z4) {
                                                i3 = 0;
                                            } else if (!o15Var.e()) {
                                                return;
                                            } else {
                                                i3 = o15Var.i();
                                            }
                                            i4 = zw7Var.m;
                                            if (i4 != 0) {
                                                if (!o15Var.d(i14)) {
                                                    return;
                                                }
                                                i5 = o15Var.h(i14);
                                                if (z5 && !z) {
                                                    if (o15Var.e()) {
                                                        i7 = o15Var.j();
                                                        i6 = 0;
                                                        j = 0;
                                                        hp5 hp5Var2 = ip5Var.n;
                                                        hp5Var2.c = zw7Var;
                                                        hp5Var2.d = h;
                                                        hp5Var2.e = i11;
                                                        hp5Var2.f = h2;
                                                        hp5Var2.g = i12;
                                                        hp5Var2.h = z;
                                                        hp5Var2.i = z3;
                                                        hp5Var2.j = z2;
                                                        hp5Var2.k = z4;
                                                        hp5Var2.l = i3;
                                                        hp5Var2.m = i5;
                                                        hp5Var2.n = i7;
                                                        hp5Var2.o = i6;
                                                        hp5Var2.p = j;
                                                        hp5Var2.a = true;
                                                        hp5Var2.b = true;
                                                        ip5Var.k = false;
                                                    }
                                                    return;
                                                }
                                            } else {
                                                if (i4 == 1 && !zw7Var.o) {
                                                    if (o15Var.e()) {
                                                        int j2 = o15Var.j();
                                                        if (!z5 || z) {
                                                            i6 = j2;
                                                            i5 = 0;
                                                            i7 = 0;
                                                            j = 0;
                                                            hp5 hp5Var22 = ip5Var.n;
                                                            hp5Var22.c = zw7Var;
                                                            hp5Var22.d = h;
                                                            hp5Var22.e = i11;
                                                            hp5Var22.f = h2;
                                                            hp5Var22.g = i12;
                                                            hp5Var22.h = z;
                                                            hp5Var22.i = z3;
                                                            hp5Var22.j = z2;
                                                            hp5Var22.k = z4;
                                                            hp5Var22.l = i3;
                                                            hp5Var22.m = i5;
                                                            hp5Var22.n = i7;
                                                            hp5Var22.o = i6;
                                                            hp5Var22.p = j;
                                                            hp5Var22.a = true;
                                                            hp5Var22.b = true;
                                                            ip5Var.k = false;
                                                        }
                                                        if (o15Var.e()) {
                                                            j = o15Var.j();
                                                            i7 = 0;
                                                            i6 = j2;
                                                            i5 = 0;
                                                            hp5 hp5Var222 = ip5Var.n;
                                                            hp5Var222.c = zw7Var;
                                                            hp5Var222.d = h;
                                                            hp5Var222.e = i11;
                                                            hp5Var222.f = h2;
                                                            hp5Var222.g = i12;
                                                            hp5Var222.h = z;
                                                            hp5Var222.i = z3;
                                                            hp5Var222.j = z2;
                                                            hp5Var222.k = z4;
                                                            hp5Var222.l = i3;
                                                            hp5Var222.m = i5;
                                                            hp5Var222.n = i7;
                                                            hp5Var222.o = i6;
                                                            hp5Var222.p = j;
                                                            hp5Var222.a = true;
                                                            hp5Var222.b = true;
                                                            ip5Var.k = false;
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
                                            hp5 hp5Var2222 = ip5Var.n;
                                            hp5Var2222.c = zw7Var;
                                            hp5Var2222.d = h;
                                            hp5Var2222.e = i11;
                                            hp5Var2222.f = h2;
                                            hp5Var2222.g = i12;
                                            hp5Var2222.h = z;
                                            hp5Var2222.i = z3;
                                            hp5Var2222.j = z2;
                                            hp5Var2222.k = z4;
                                            hp5Var2222.l = i3;
                                            hp5Var2222.m = i5;
                                            hp5Var2222.n = i7;
                                            hp5Var2222.o = i6;
                                            hp5Var2222.p = j;
                                            hp5Var2222.a = true;
                                            hp5Var2222.b = true;
                                            ip5Var.k = false;
                                        }
                                        return;
                                    }
                                    z2 = false;
                                }
                                z3 = z2;
                                if (ip5Var.i != 5) {
                                }
                                if (z4) {
                                }
                                i4 = zw7Var.m;
                                if (i4 != 0) {
                                }
                                i6 = 0;
                                i7 = 0;
                                j = 0;
                                hp5 hp5Var22222 = ip5Var.n;
                                hp5Var22222.c = zw7Var;
                                hp5Var22222.d = h;
                                hp5Var22222.e = i11;
                                hp5Var22222.f = h2;
                                hp5Var22222.g = i12;
                                hp5Var22222.h = z;
                                hp5Var22222.i = z3;
                                hp5Var22222.j = z2;
                                hp5Var22222.k = z4;
                                hp5Var22222.l = i3;
                                hp5Var22222.m = i5;
                                hp5Var22222.n = i7;
                                hp5Var22222.o = i6;
                                hp5Var22222.p = j;
                                hp5Var22222.a = true;
                                hp5Var22222.b = true;
                                ip5Var.k = false;
                            }
                        }
                    }
                }
            }
        }
    }

    @Override // x04
    public final void d() {
        this.g = 0L;
        this.n = false;
        this.m = -9223372036854775807L;
        h1e.a(this.h);
        this.d.c();
        this.e.c();
        this.f.c();
        this.a.d.d(0);
        ip5 ip5Var = this.k;
        if (ip5Var != null) {
            ip5Var.k = false;
            ip5Var.o = false;
            hp5 hp5Var = ip5Var.n;
            hp5Var.b = false;
            hp5Var.a = false;
        }
    }

    @Override // x04
    public final void f() {
        this.j.getClass();
        String str = ovc.a;
        this.a.d.d(0);
        a(0, 0, this.g, this.m);
        i(this.g, 9, this.m);
        a(0, 0, this.g, this.m);
    }

    @Override // x04
    public final void g(int i, long j) {
        this.m = j;
        this.n |= (i & 2) != 0;
    }

    @Override // x04
    public final void h(re4 re4Var, mpc mpcVar) {
        mpcVar.a();
        mpcVar.b();
        this.i = mpcVar.e;
        mpcVar.b();
        rkc I1 = re4Var.I1(mpcVar.d, 2);
        this.j = I1;
        this.k = new ip5(I1, this.b, this.c);
        this.a.b(re4Var, mpcVar);
    }

    public final void i(long j, int i, long j2) {
        if (!this.l || this.k.c) {
            this.d.d(i);
            this.e.d(i);
        }
        this.f.d(i);
        ip5 ip5Var = this.k;
        boolean z = this.n;
        ip5Var.i = i;
        ip5Var.l = j2;
        ip5Var.j = j;
        ip5Var.s = z;
        if (!ip5Var.b || i != 1) {
            if (!ip5Var.c) {
                return;
            }
            if (i != 5 && i != 1 && i != 2) {
                return;
            }
        }
        hp5 hp5Var = ip5Var.m;
        ip5Var.m = ip5Var.n;
        ip5Var.n = hp5Var;
        hp5Var.b = false;
        hp5Var.a = false;
        ip5Var.h = 0;
        ip5Var.k = true;
    }

    @Override // x04
    public final void e() {
    }
}
