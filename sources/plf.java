// default package

import java.util.ArrayList;
import java.util.Arrays;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class plf extends zkb {
    public ewf n;
    public int o;
    public boolean p;
    public rlf q;
    public qlf r;

    @Override // zkb
    public final void a(long j) {
        this.g = j;
        this.p = j != 0;
        rlf rlfVar = this.q;
        this.o = rlfVar != null ? rlfVar.e : 0;
    }

    @Override // zkb
    public final long b(z68 z68Var) {
        if ((z68Var.a[0] & 1) == 1) {
            return -1L;
        }
        ewf ewfVar = this.n;
        ewfVar.getClass();
        byte b = z68Var.a[0];
        rlf rlfVar = (rlf) ewfVar.b;
        zv5[] zv5VarArr = (zv5[]) ewfVar.e;
        int i = zv5VarArr[(b >> 1) & (yv7.d4 >>> (8 - j2i.a(zv5VarArr.length - 1)))].b ? rlfVar.f : rlfVar.e;
        long j = this.p ? (this.o + i) / 4 : 0;
        byte[] bArr = z68Var.a;
        int length = bArr.length;
        int i2 = z68Var.c + 4;
        if (length < i2) {
            byte[] copyOf = Arrays.copyOf(bArr, i2);
            z68Var.L(copyOf.length, copyOf);
        } else {
            z68Var.M(i2);
        }
        byte[] bArr2 = z68Var.a;
        int i3 = z68Var.c;
        bArr2[i3 - 4] = (byte) (j & 255);
        bArr2[i3 - 3] = (byte) ((j >>> 8) & 255);
        bArr2[i3 - 2] = (byte) ((j >>> 16) & 255);
        bArr2[i3 - 1] = (byte) ((j >>> 24) & 255);
        this.p = true;
        this.o = i;
        return j;
    }

    @Override // zkb
    public final boolean c(z68 z68Var, long j, ck9 ck9Var) {
        ewf ewfVar;
        if (this.n != null) {
            ((dt4) ck9Var.b).getClass();
            return false;
        }
        rlf rlfVar = this.q;
        int i = 4;
        if (rlfVar == null) {
            j2i.c(1, z68Var, false);
            z68Var.s();
            int A = z68Var.A();
            int s = z68Var.s();
            int o = z68Var.o();
            int i2 = o <= 0 ? -1 : o;
            int o2 = z68Var.o();
            int i3 = o2 <= 0 ? -1 : o2;
            z68Var.o();
            int A2 = z68Var.A();
            int pow = (int) Math.pow(2.0d, A2 & 15);
            int pow2 = (int) Math.pow(2.0d, (A2 & yv7.P3) >> 4);
            z68Var.A();
            this.q = new rlf(A, s, i2, i3, pow, pow2, Arrays.copyOf(z68Var.a, z68Var.c));
        } else {
            qlf qlfVar = this.r;
            if (qlfVar == null) {
                this.r = j2i.b(z68Var, true, true);
            } else {
                int i4 = z68Var.c;
                byte[] bArr = new byte[i4];
                System.arraycopy(z68Var.a, 0, bArr, 0, i4);
                short s2 = rlfVar.a;
                int i5 = 5;
                j2i.c(5, z68Var, false);
                int A3 = z68Var.A() + 1;
                of1 of1Var = new of1(z68Var.a);
                int i6 = 3;
                of1Var.n(z68Var.b << 3);
                int i7 = 0;
                while (true) {
                    int i8 = 2;
                    int i9 = i6;
                    int i10 = 16;
                    if (i7 >= A3) {
                        int i11 = 6;
                        int f = of1Var.f(6) + 1;
                        for (int i12 = 0; i12 < f; i12++) {
                            if (of1Var.f(16) != 0) {
                                throw c78.a("placeholder of time domain transforms not zeroed out", null);
                            }
                        }
                        int i13 = 1;
                        int f2 = of1Var.f(6) + 1;
                        int i14 = 0;
                        while (i14 < f2) {
                            int f3 = of1Var.f(i10);
                            if (f3 == 0) {
                                int i15 = 8;
                                of1Var.n(8);
                                of1Var.n(16);
                                of1Var.n(16);
                                of1Var.n(6);
                                of1Var.n(8);
                                int f4 = of1Var.f(4) + 1;
                                int i16 = 0;
                                while (i16 < f4) {
                                    of1Var.n(i15);
                                    i16++;
                                    i15 = 8;
                                }
                            } else {
                                if (f3 != i13) {
                                    throw c78.a("floor type greater than 1 not decodable: " + f3, null);
                                }
                                int f5 = of1Var.f(5);
                                int[] iArr = new int[f5];
                                int i17 = -1;
                                for (int i18 = 0; i18 < f5; i18++) {
                                    int f6 = of1Var.f(4);
                                    iArr[i18] = f6;
                                    if (f6 > i17) {
                                        i17 = f6;
                                    }
                                }
                                int i19 = i17 + 1;
                                int[] iArr2 = new int[i19];
                                int i20 = 0;
                                while (i20 < i19) {
                                    iArr2[i20] = of1Var.f(i9) + 1;
                                    int f7 = of1Var.f(i8);
                                    if (f7 > 0) {
                                        of1Var.n(8);
                                    }
                                    int i21 = i19;
                                    int i22 = 0;
                                    for (int i23 = 1; i22 < (i23 << f7); i23 = 1) {
                                        of1Var.n(8);
                                        i22++;
                                    }
                                    i20++;
                                    i19 = i21;
                                    i9 = 3;
                                    i8 = 2;
                                }
                                of1Var.n(i8);
                                int f8 = of1Var.f(4);
                                int i24 = 0;
                                int i25 = 0;
                                for (int i26 = 0; i26 < f5; i26++) {
                                    i24 += iArr2[iArr[i26]];
                                    while (i25 < i24) {
                                        of1Var.n(f8);
                                        i25++;
                                    }
                                }
                            }
                            i14++;
                            i9 = 3;
                            i11 = 6;
                            i8 = 2;
                            i13 = 1;
                            i10 = 16;
                        }
                        int i27 = i11;
                        int f9 = of1Var.f(i27) + 1;
                        int i28 = 0;
                        while (i28 < f9) {
                            if (of1Var.f(16) > 2) {
                                throw c78.a("residueType greater than 2 is not decodable", null);
                            }
                            of1Var.n(24);
                            of1Var.n(24);
                            of1Var.n(24);
                            int f10 = of1Var.f(i27) + 1;
                            of1Var.n(8);
                            int[] iArr3 = new int[f10];
                            for (int i29 = 0; i29 < f10; i29++) {
                                iArr3[i29] = ((of1Var.e() ? of1Var.f(5) : 0) << 3) + of1Var.f(3);
                            }
                            for (int i30 = 0; i30 < f10; i30++) {
                                for (int i31 = 0; i31 < 8; i31++) {
                                    if ((iArr3[i30] & (1 << i31)) != 0) {
                                        of1Var.n(8);
                                    }
                                }
                            }
                            i28++;
                            i27 = 6;
                        }
                        int f11 = of1Var.f(i27) + 1;
                        for (int i32 = 0; i32 < f11; i32++) {
                            int f12 = of1Var.f(16);
                            if (f12 != 0) {
                                cdg.d("VorbisUtil", "mapping type other than 0 not supported: " + f12);
                            } else {
                                int f13 = of1Var.e() ? of1Var.f(4) + 1 : 1;
                                if (of1Var.e()) {
                                    int f14 = of1Var.f(8) + 1;
                                    for (int i33 = 0; i33 < f14; i33++) {
                                        int i34 = s2 - 1;
                                        of1Var.n(j2i.a(i34));
                                        of1Var.n(j2i.a(i34));
                                    }
                                }
                                if (of1Var.f(2) != 0) {
                                    throw c78.a("to reserved bits must be zero after mapping coupling steps", null);
                                }
                                if (f13 > 1) {
                                    for (int i35 = 0; i35 < s2; i35++) {
                                        of1Var.n(4);
                                    }
                                }
                                for (int i36 = 0; i36 < f13; i36++) {
                                    of1Var.n(8);
                                    of1Var.n(8);
                                    of1Var.n(8);
                                }
                            }
                        }
                        int f15 = of1Var.f(6) + 1;
                        zv5[] zv5VarArr = new zv5[f15];
                        for (int i37 = 0; i37 < f15; i37++) {
                            boolean e = of1Var.e();
                            of1Var.f(16);
                            of1Var.f(16);
                            of1Var.f(8);
                            zv5VarArr[i37] = new zv5((byte) 4, e);
                        }
                        if (!of1Var.e()) {
                            throw c78.a("framing bit after modes not set as expected", null);
                        }
                        ewfVar = new ewf(rlfVar, qlfVar, bArr, zv5VarArr, false, (byte) 21);
                    } else {
                        if (of1Var.f(24) != 5653314) {
                            throw c78.a("expected code book to start with [0x56, 0x43, 0x42] at " + ((of1Var.d << 3) + of1Var.e), null);
                        }
                        int f16 = of1Var.f(16);
                        int f17 = of1Var.f(24);
                        if (of1Var.e()) {
                            of1Var.n(i5);
                            for (int i38 = 0; i38 < f17; i38 += of1Var.f(j2i.a(f17 - i38))) {
                            }
                        } else {
                            boolean e2 = of1Var.e();
                            for (int i39 = 0; i39 < f17; i39++) {
                                if (!e2) {
                                    of1Var.n(i5);
                                } else if (of1Var.e()) {
                                    of1Var.n(i5);
                                }
                            }
                        }
                        int f18 = of1Var.f(i);
                        if (f18 > 2) {
                            throw c78.a("lookup type greater than 2 not decodable: " + f18, null);
                        }
                        if (f18 == 1 || f18 == 2) {
                            of1Var.n(32);
                            of1Var.n(32);
                            int f19 = of1Var.f(i) + 1;
                            of1Var.n(1);
                            of1Var.n((int) ((f18 == 1 ? f16 != 0 ? (long) Math.floor(Math.pow(f17, 1.0d / f16)) : 0L : f17 * f16) * f19));
                        }
                        i7++;
                        i6 = i9;
                        i = 4;
                        i5 = 5;
                    }
                }
            }
        }
        ewfVar = null;
        this.n = ewfVar;
        if (ewfVar == null) {
            return true;
        }
        rlf rlfVar2 = (rlf) ewfVar.b;
        ArrayList arrayList = new ArrayList();
        arrayList.add(rlfVar2.g);
        arrayList.add((byte[]) ewfVar.d);
        jm7 a = slf.a(dv5.r(((qlf) ewfVar.c).a));
        ct4 ct4Var = new ct4();
        ct4Var.r = sm7.n("audio/ogg");
        ct4Var.s = sm7.n("audio/vorbis");
        ct4Var.i = rlfVar2.d;
        ct4Var.j = rlfVar2.c;
        ct4Var.M = rlfVar2.a;
        ct4Var.O = rlfVar2.b;
        ct4Var.v = arrayList;
        ct4Var.l = a;
        ck9Var.b = new dt4(ct4Var);
        return true;
    }

    @Override // zkb
    public final void d(boolean z) {
        super.d(z);
        if (z) {
            this.n = null;
            this.q = null;
            this.r = null;
        }
        this.o = 0;
        this.p = false;
    }
}
