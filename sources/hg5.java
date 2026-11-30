// default package

import android.util.SparseArray;
import java.util.ArrayList;
import java.util.Arrays;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class hg5 implements mv3 {
    public final g3a a;
    public final boolean b;
    public final boolean c;
    public long g;
    public String i;
    public v5c j;
    public gg5 k;
    public boolean l;
    public boolean n;
    public final boolean[] h = new boolean[3];
    public final km7 d = new km7(7);
    public final km7 e = new km7(8);
    public final km7 f = new km7(6);
    public long m = -9223372036854775807L;
    public final i18 o = new i18();

    public hg5(g3a g3aVar, boolean z, boolean z2) {
        this.a = g3aVar;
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
        km7 km7Var;
        gg5 gg5Var;
        boolean z2;
        long j3;
        boolean z3;
        int i4;
        boolean z4;
        boolean z5;
        boolean z6;
        int i5;
        sv4 sv4Var = this.a.d;
        if (!this.l || this.k.c) {
            km7 km7Var2 = this.d;
            km7Var2.b(i2);
            km7 km7Var3 = this.e;
            km7Var3.b(i2);
            boolean z7 = this.l;
            boolean z8 = km7Var2.c;
            if (z7) {
                i3 = 2;
                z = false;
                if (z8) {
                    sm7 k = hkd.k(3, km7Var2.e, km7Var2.d);
                    sv4Var.o(k.s);
                    this.k.d.append(k.d, k);
                    km7Var2.c();
                } else if (km7Var3.c) {
                    mu4 mu4Var = new mu4(km7Var3.d, 4, km7Var3.e);
                    int g = mu4Var.g();
                    int g2 = mu4Var.g();
                    mu4Var.k();
                    this.k.e.append(g, new rm7(g, g2, mu4Var.e()));
                    km7Var3.c();
                }
            } else if (z8 && km7Var3.c) {
                ArrayList arrayList = new ArrayList();
                arrayList.add(Arrays.copyOf(km7Var2.d, km7Var2.e));
                arrayList.add(Arrays.copyOf(km7Var3.d, km7Var3.e));
                sm7 k2 = hkd.k(3, km7Var2.e, km7Var2.d);
                int i6 = k2.s;
                mu4 mu4Var2 = new mu4(km7Var3.d, 4, km7Var3.e);
                int g3 = mu4Var2.g();
                int g4 = mu4Var2.g();
                mu4Var2.k();
                i3 = 2;
                rm7 rm7Var = new rm7(g3, g4, mu4Var2.e());
                int i7 = k2.a;
                int i8 = k2.b;
                z = false;
                int i9 = k2.c;
                byte[] bArr = bl2.a;
                String format = String.format("avc1.%02X%02X%02X", Integer.valueOf(i7), Integer.valueOf(i8), Integer.valueOf(i9));
                v5c v5cVar = this.j;
                mp4 mp4Var = new mp4();
                mp4Var.a = this.i;
                mp4Var.r = oi7.n("video/mp2t");
                mp4Var.s = oi7.n("video/avc");
                mp4Var.k = format;
                mp4Var.z = k2.e;
                mp4Var.A = k2.f;
                mp4Var.K = new lm2(k2.p, k2.q, k2.r, null, k2.h + 8, k2.i + 8);
                mp4Var.H = k2.g;
                mp4Var.v = arrayList;
                mp4Var.u = i6;
                irb.w(mp4Var, v5cVar);
                this.l = true;
                sv4Var.o(i6);
                this.k.d.append(k2.d, k2);
                this.k.e.append(g3, rm7Var);
                km7Var2.c();
                km7Var3.c();
            }
            km7Var = this.f;
            if (km7Var.b(i2)) {
                int m = hkd.m(km7Var.e, km7Var.d);
                byte[] bArr2 = km7Var.d;
                i18 i18Var = this.o;
                i18Var.L(m, bArr2);
                i18Var.N(4);
                sv4Var.a(j2, i18Var);
            }
            gg5Var = this.k;
            z2 = this.l;
            if (gg5Var.i != 9) {
                if (gg5Var.c) {
                    fg5 fg5Var = gg5Var.n;
                    fg5 fg5Var2 = gg5Var.m;
                    if (fg5Var.a) {
                        if (fg5Var2.a) {
                            sm7 sm7Var = fg5Var.c;
                            sm7Var.getClass();
                            sm7 sm7Var2 = fg5Var2.c;
                            sm7Var2.getClass();
                            int i10 = sm7Var2.m;
                            if (fg5Var.f == fg5Var2.f) {
                                if (fg5Var.g == fg5Var2.g) {
                                    if (fg5Var.h == fg5Var2.h) {
                                        if (fg5Var.i) {
                                            if (fg5Var2.i) {
                                            }
                                        }
                                        int i11 = fg5Var.d;
                                        int i12 = fg5Var2.d;
                                        if (i11 != i12) {
                                            if (i11 != 0) {
                                            }
                                        }
                                        int i13 = sm7Var.m;
                                        if (i13 == 0) {
                                            if (i10 == 0) {
                                                if (fg5Var.m == fg5Var2.m) {
                                                }
                                            }
                                        }
                                        if (i13 == 1) {
                                            if (i10 == 1) {
                                                if (fg5Var.o == fg5Var2.o) {
                                                }
                                            }
                                        }
                                        boolean z9 = fg5Var.k;
                                        if (z9 == fg5Var2.k) {
                                            if (z9) {
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
                if (gg5Var.b) {
                    fg5 fg5Var3 = gg5Var.n;
                    z3 = fg5Var3.b && ((i5 = fg5Var3.e) == 7 || i5 == i3);
                } else {
                    z3 = gg5Var.s;
                }
                boolean z10 = gg5Var.r;
                i4 = gg5Var.i;
                if (i4 != 5) {
                    z6 = z3 ? true : true;
                    z4 = false;
                    z5 = z10 | z4;
                    gg5Var.r = z5;
                    gg5Var.i = 24;
                    if (z5) {
                        return;
                    }
                    this.n = false;
                    return;
                }
                z4 = z6;
                z5 = z10 | z4;
                gg5Var.r = z5;
                gg5Var.i = 24;
                if (z5) {
                }
            }
            if (z2 && gg5Var.o) {
                long j4 = gg5Var.j;
                int i14 = i + ((int) (j - j4));
                j3 = gg5Var.q;
                if (j3 != -9223372036854775807L) {
                    long j5 = gg5Var.p;
                    if (j4 != j5) {
                        gg5Var.a.a(j3, gg5Var.r ? 1 : 0, (int) (j4 - j5), i14, null);
                    }
                }
            }
            gg5Var.p = gg5Var.j;
            gg5Var.q = gg5Var.l;
            gg5Var.r = z;
            gg5Var.o = true;
            if (gg5Var.b) {
            }
            boolean z102 = gg5Var.r;
            i4 = gg5Var.i;
            if (i4 != 5) {
            }
            z4 = z6;
            z5 = z102 | z4;
            gg5Var.r = z5;
            gg5Var.i = 24;
            if (z5) {
            }
        }
        i3 = 2;
        z = false;
        km7Var = this.f;
        if (km7Var.b(i2)) {
        }
        gg5Var = this.k;
        z2 = this.l;
        if (gg5Var.i != 9) {
        }
        if (z2) {
            long j42 = gg5Var.j;
            int i142 = i + ((int) (j - j42));
            j3 = gg5Var.q;
            if (j3 != -9223372036854775807L) {
            }
        }
        gg5Var.p = gg5Var.j;
        gg5Var.q = gg5Var.l;
        gg5Var.r = z;
        gg5Var.o = true;
        if (gg5Var.b) {
        }
        boolean z1022 = gg5Var.r;
        i4 = gg5Var.i;
        if (i4 != 5) {
        }
        z4 = z6;
        z5 = z1022 | z4;
        gg5Var.r = z5;
        gg5Var.i = 24;
        if (z5) {
        }
    }

    @Override // mv3
    public final void b(i18 i18Var) {
        int i;
        this.j.getClass();
        String str = egc.a;
        int i2 = i18Var.b;
        int i3 = i18Var.c;
        byte[] bArr = i18Var.a;
        this.g += i18Var.a();
        this.j.e(i18Var.a(), i18Var);
        while (true) {
            int b = hkd.b(bArr, i2, i3, this.h);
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
        int h;
        int i7;
        if (!this.l || this.k.c) {
            this.d.a(i, i2, bArr);
            this.e.a(i, i2, bArr);
        }
        this.f.a(i, i2, bArr);
        gg5 gg5Var = this.k;
        SparseArray sparseArray = gg5Var.e;
        mu4 mu4Var = gg5Var.f;
        if (gg5Var.k) {
            int i8 = i2 - i;
            byte[] bArr2 = gg5Var.g;
            int length = bArr2.length;
            int i9 = gg5Var.h + i8;
            if (length < i9) {
                bArr2 = Arrays.copyOf(bArr2, i9 << 1);
                gg5Var.g = bArr2;
            }
            System.arraycopy(bArr, i, bArr2, gg5Var.h, i8);
            int i10 = gg5Var.h + i8;
            gg5Var.h = i10;
            mu4Var.e = gg5Var.g;
            mu4Var.b = 0;
            mu4Var.c = 0;
            mu4Var.a = i10;
            mu4Var.d = 0;
            mu4Var.b();
            if (mu4Var.c(8)) {
                mu4Var.k();
                int f = mu4Var.f(2);
                mu4Var.l(5);
                if (mu4Var.d()) {
                    mu4Var.g();
                    if (mu4Var.d()) {
                        int g = mu4Var.g();
                        if (!gg5Var.c) {
                            gg5Var.k = false;
                            fg5 fg5Var = gg5Var.n;
                            fg5Var.e = g;
                            fg5Var.b = true;
                            return;
                        }
                        if (mu4Var.d()) {
                            int g2 = mu4Var.g();
                            if (sparseArray.indexOfKey(g2) < 0) {
                                gg5Var.k = false;
                                return;
                            }
                            rm7 rm7Var = (rm7) sparseArray.get(g2);
                            SparseArray sparseArray2 = gg5Var.d;
                            int i11 = rm7Var.a;
                            boolean z5 = rm7Var.b;
                            sm7 sm7Var = (sm7) sparseArray2.get(i11);
                            boolean z6 = sm7Var.j;
                            int i12 = sm7Var.n;
                            int i13 = sm7Var.l;
                            if (z6) {
                                if (!mu4Var.c(2)) {
                                    return;
                                } else {
                                    mu4Var.l(2);
                                }
                            }
                            if (mu4Var.c(i13)) {
                                int f2 = mu4Var.f(i13);
                                if (sm7Var.k) {
                                    z = false;
                                    z2 = false;
                                } else {
                                    if (!mu4Var.c(1)) {
                                        return;
                                    }
                                    z = mu4Var.e();
                                    if (z) {
                                        if (mu4Var.c(1)) {
                                            z2 = mu4Var.e();
                                            z3 = true;
                                            z4 = gg5Var.i != 5;
                                            if (z4) {
                                                i3 = 0;
                                            } else if (!mu4Var.d()) {
                                                return;
                                            } else {
                                                i3 = mu4Var.g();
                                            }
                                            i4 = sm7Var.m;
                                            if (i4 != 0) {
                                                if (!mu4Var.c(i12)) {
                                                    return;
                                                }
                                                i5 = mu4Var.f(i12);
                                                if (z5 && !z) {
                                                    if (mu4Var.d()) {
                                                        i7 = mu4Var.h();
                                                        i6 = 0;
                                                        h = 0;
                                                        fg5 fg5Var2 = gg5Var.n;
                                                        fg5Var2.c = sm7Var;
                                                        fg5Var2.d = f;
                                                        fg5Var2.e = g;
                                                        fg5Var2.f = f2;
                                                        fg5Var2.g = g2;
                                                        fg5Var2.h = z;
                                                        fg5Var2.i = z3;
                                                        fg5Var2.j = z2;
                                                        fg5Var2.k = z4;
                                                        fg5Var2.l = i3;
                                                        fg5Var2.m = i5;
                                                        fg5Var2.n = i7;
                                                        fg5Var2.o = i6;
                                                        fg5Var2.p = h;
                                                        fg5Var2.a = true;
                                                        fg5Var2.b = true;
                                                        gg5Var.k = false;
                                                    }
                                                    return;
                                                }
                                            } else {
                                                if (i4 == 1 && !sm7Var.o) {
                                                    if (mu4Var.d()) {
                                                        int h2 = mu4Var.h();
                                                        if (!z5 || z) {
                                                            i6 = h2;
                                                            i5 = 0;
                                                            i7 = 0;
                                                            h = 0;
                                                            fg5 fg5Var22 = gg5Var.n;
                                                            fg5Var22.c = sm7Var;
                                                            fg5Var22.d = f;
                                                            fg5Var22.e = g;
                                                            fg5Var22.f = f2;
                                                            fg5Var22.g = g2;
                                                            fg5Var22.h = z;
                                                            fg5Var22.i = z3;
                                                            fg5Var22.j = z2;
                                                            fg5Var22.k = z4;
                                                            fg5Var22.l = i3;
                                                            fg5Var22.m = i5;
                                                            fg5Var22.n = i7;
                                                            fg5Var22.o = i6;
                                                            fg5Var22.p = h;
                                                            fg5Var22.a = true;
                                                            fg5Var22.b = true;
                                                            gg5Var.k = false;
                                                        }
                                                        if (mu4Var.d()) {
                                                            h = mu4Var.h();
                                                            i7 = 0;
                                                            i6 = h2;
                                                            i5 = 0;
                                                            fg5 fg5Var222 = gg5Var.n;
                                                            fg5Var222.c = sm7Var;
                                                            fg5Var222.d = f;
                                                            fg5Var222.e = g;
                                                            fg5Var222.f = f2;
                                                            fg5Var222.g = g2;
                                                            fg5Var222.h = z;
                                                            fg5Var222.i = z3;
                                                            fg5Var222.j = z2;
                                                            fg5Var222.k = z4;
                                                            fg5Var222.l = i3;
                                                            fg5Var222.m = i5;
                                                            fg5Var222.n = i7;
                                                            fg5Var222.o = i6;
                                                            fg5Var222.p = h;
                                                            fg5Var222.a = true;
                                                            fg5Var222.b = true;
                                                            gg5Var.k = false;
                                                        }
                                                        return;
                                                    }
                                                    return;
                                                }
                                                i5 = 0;
                                            }
                                            i6 = 0;
                                            i7 = 0;
                                            h = 0;
                                            fg5 fg5Var2222 = gg5Var.n;
                                            fg5Var2222.c = sm7Var;
                                            fg5Var2222.d = f;
                                            fg5Var2222.e = g;
                                            fg5Var2222.f = f2;
                                            fg5Var2222.g = g2;
                                            fg5Var2222.h = z;
                                            fg5Var2222.i = z3;
                                            fg5Var2222.j = z2;
                                            fg5Var2222.k = z4;
                                            fg5Var2222.l = i3;
                                            fg5Var2222.m = i5;
                                            fg5Var2222.n = i7;
                                            fg5Var2222.o = i6;
                                            fg5Var2222.p = h;
                                            fg5Var2222.a = true;
                                            fg5Var2222.b = true;
                                            gg5Var.k = false;
                                        }
                                        return;
                                    }
                                    z2 = false;
                                }
                                z3 = z2;
                                if (gg5Var.i != 5) {
                                }
                                if (z4) {
                                }
                                i4 = sm7Var.m;
                                if (i4 != 0) {
                                }
                                i6 = 0;
                                i7 = 0;
                                h = 0;
                                fg5 fg5Var22222 = gg5Var.n;
                                fg5Var22222.c = sm7Var;
                                fg5Var22222.d = f;
                                fg5Var22222.e = g;
                                fg5Var22222.f = f2;
                                fg5Var22222.g = g2;
                                fg5Var22222.h = z;
                                fg5Var22222.i = z3;
                                fg5Var22222.j = z2;
                                fg5Var22222.k = z4;
                                fg5Var22222.l = i3;
                                fg5Var22222.m = i5;
                                fg5Var22222.n = i7;
                                fg5Var22222.o = i6;
                                fg5Var22222.p = h;
                                fg5Var22222.a = true;
                                fg5Var22222.b = true;
                                gg5Var.k = false;
                            }
                        }
                    }
                }
            }
        }
    }

    @Override // mv3
    public final void d() {
        this.g = 0L;
        this.n = false;
        this.m = -9223372036854775807L;
        hkd.a(this.h);
        this.d.c();
        this.e.c();
        this.f.c();
        this.a.d.d(0);
        gg5 gg5Var = this.k;
        if (gg5Var != null) {
            gg5Var.k = false;
            gg5Var.o = false;
            fg5 fg5Var = gg5Var.n;
            fg5Var.b = false;
            fg5Var.a = false;
        }
    }

    @Override // mv3
    public final void f() {
        this.j.getClass();
        String str = egc.a;
        this.a.d.d(0);
        a(0, 0, this.g, this.m);
        i(this.g, 9, this.m);
        a(0, 0, this.g, this.m);
    }

    @Override // mv3
    public final void g(int i, long j) {
        this.m = j;
        this.n |= (i & 2) != 0;
    }

    @Override // mv3
    public final void h(r84 r84Var, iac iacVar) {
        iacVar.a();
        iacVar.b();
        this.i = iacVar.e;
        iacVar.b();
        v5c e0 = r84Var.e0(iacVar.d, 2);
        this.j = e0;
        this.k = new gg5(e0, this.b, this.c);
        this.a.b(r84Var, iacVar);
    }

    public final void i(long j, int i, long j2) {
        if (!this.l || this.k.c) {
            this.d.d(i);
            this.e.d(i);
        }
        this.f.d(i);
        gg5 gg5Var = this.k;
        boolean z = this.n;
        gg5Var.i = i;
        gg5Var.l = j2;
        gg5Var.j = j;
        gg5Var.s = z;
        if (!gg5Var.b || i != 1) {
            if (!gg5Var.c) {
                return;
            }
            if (i != 5 && i != 1 && i != 2) {
                return;
            }
        }
        fg5 fg5Var = gg5Var.m;
        gg5Var.m = gg5Var.n;
        gg5Var.n = fg5Var;
        fg5Var.b = false;
        fg5Var.a = false;
        gg5Var.h = 0;
        gg5Var.k = true;
    }

    @Override // mv3
    public final void e() {
    }
}
