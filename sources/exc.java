// default package

import java.util.ArrayList;
import java.util.Arrays;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class exc extends ilb {
    public t7d n;
    public int o;
    public boolean p;
    public fxc q;
    public wl8 r;

    @Override // ilb
    public final void a(long j) {
        this.g = j;
        this.p = j != 0;
        fxc fxcVar = this.q;
        this.o = fxcVar != null ? fxcVar.e : 0;
    }

    @Override // ilb
    public final long b(z58 z58Var) {
        if ((z58Var.a[0] & 1) == 1) {
            return -1L;
        }
        t7d t7dVar = this.n;
        t7dVar.getClass();
        byte b = z58Var.a[0];
        fxc fxcVar = (fxc) t7dVar.a;
        wu5[] wu5VarArr = (wu5[]) t7dVar.d;
        int i = wu5VarArr[(b >> 1) & (dv7.d4 >>> (8 - hcf.a(wu5VarArr.length - 1)))].b ? fxcVar.f : fxcVar.e;
        long j = this.p ? (this.o + i) / 4 : 0;
        byte[] bArr = z58Var.a;
        int length = bArr.length;
        int i2 = z58Var.c + 4;
        if (length < i2) {
            byte[] copyOf = Arrays.copyOf(bArr, i2);
            z58Var.L(copyOf.length, copyOf);
        } else {
            z58Var.M(i2);
        }
        byte[] bArr2 = z58Var.a;
        int i3 = z58Var.c;
        bArr2[i3 - 4] = (byte) (j & 255);
        bArr2[i3 - 3] = (byte) ((j >>> 8) & 255);
        bArr2[i3 - 2] = (byte) ((j >>> 16) & 255);
        bArr2[i3 - 1] = (byte) ((j >>> 24) & 255);
        this.p = true;
        this.o = i;
        return j;
    }

    @Override // ilb
    public final boolean c(z58 z58Var, long j, dq4 dq4Var) {
        t7d t7dVar;
        if (this.n != null) {
            ((ur4) dq4Var.b).getClass();
            return false;
        }
        fxc fxcVar = this.q;
        int i = 4;
        if (fxcVar == null) {
            hcf.c(1, z58Var, false);
            z58Var.s();
            int A = z58Var.A();
            int s = z58Var.s();
            int o = z58Var.o();
            int i2 = o <= 0 ? -1 : o;
            int o2 = z58Var.o();
            int i3 = o2 <= 0 ? -1 : o2;
            z58Var.o();
            int A2 = z58Var.A();
            int pow = (int) Math.pow(2.0d, A2 & 15);
            int pow2 = (int) Math.pow(2.0d, (A2 & dv7.O3) >> 4);
            z58Var.A();
            this.q = new fxc(A, s, i2, i3, pow, pow2, Arrays.copyOf(z58Var.a, z58Var.c));
        } else {
            wl8 wl8Var = this.r;
            if (wl8Var == null) {
                this.r = hcf.b(z58Var, true, true);
            } else {
                int i4 = z58Var.c;
                byte[] bArr = new byte[i4];
                System.arraycopy(z58Var.a, 0, bArr, 0, i4);
                short s2 = fxcVar.a;
                int i5 = 5;
                hcf.c(5, z58Var, false);
                int A3 = z58Var.A() + 1;
                kf1 kf1Var = new kf1(z58Var.a);
                int i6 = 3;
                kf1Var.n(z58Var.b << 3);
                int i7 = 0;
                while (true) {
                    int i8 = 2;
                    int i9 = 16;
                    int i10 = i6;
                    if (i7 >= A3) {
                        int i11 = 6;
                        int f = kf1Var.f(6) + 1;
                        for (int i12 = 0; i12 < f; i12++) {
                            if (kf1Var.f(16) != 0) {
                                throw c68.a("placeholder of time domain transforms not zeroed out", null);
                            }
                        }
                        int i13 = 1;
                        int f2 = kf1Var.f(6) + 1;
                        int i14 = 0;
                        while (i14 < f2) {
                            int f3 = kf1Var.f(i9);
                            if (f3 == 0) {
                                int i15 = 8;
                                kf1Var.n(8);
                                kf1Var.n(16);
                                kf1Var.n(16);
                                kf1Var.n(6);
                                kf1Var.n(8);
                                int f4 = kf1Var.f(4) + 1;
                                int i16 = 0;
                                while (i16 < f4) {
                                    kf1Var.n(i15);
                                    i16++;
                                    i15 = 8;
                                }
                            } else {
                                if (f3 != i13) {
                                    throw c68.a("floor type greater than 1 not decodable: " + f3, null);
                                }
                                int f5 = kf1Var.f(i5);
                                int[] iArr = new int[f5];
                                int i17 = -1;
                                for (int i18 = 0; i18 < f5; i18++) {
                                    int f6 = kf1Var.f(i);
                                    iArr[i18] = f6;
                                    if (f6 > i17) {
                                        i17 = f6;
                                    }
                                }
                                int i19 = i17 + 1;
                                int[] iArr2 = new int[i19];
                                int i20 = 0;
                                while (i20 < i19) {
                                    iArr2[i20] = kf1Var.f(i10) + 1;
                                    int f7 = kf1Var.f(i8);
                                    if (f7 > 0) {
                                        kf1Var.n(8);
                                    }
                                    int i21 = 0;
                                    for (int i22 = 1; i21 < (i22 << f7); i22 = 1) {
                                        kf1Var.n(8);
                                        i21++;
                                    }
                                    i20++;
                                    i10 = 3;
                                    i8 = 2;
                                }
                                kf1Var.n(i8);
                                int f8 = kf1Var.f(4);
                                int i23 = 0;
                                int i24 = 0;
                                for (int i25 = 0; i25 < f5; i25++) {
                                    i23 += iArr2[iArr[i25]];
                                    while (i24 < i23) {
                                        kf1Var.n(f8);
                                        i24++;
                                    }
                                }
                            }
                            i14++;
                            i10 = 3;
                            i11 = 6;
                            i8 = 2;
                            i = 4;
                            i9 = 16;
                            i5 = 5;
                            i13 = 1;
                        }
                        int f9 = kf1Var.f(i11) + 1;
                        int i26 = 0;
                        while (i26 < f9) {
                            if (kf1Var.f(16) > 2) {
                                throw c68.a("residueType greater than 2 is not decodable", null);
                            }
                            kf1Var.n(24);
                            kf1Var.n(24);
                            kf1Var.n(24);
                            int f10 = kf1Var.f(i11) + 1;
                            kf1Var.n(8);
                            int[] iArr3 = new int[f10];
                            for (int i27 = 0; i27 < f10; i27++) {
                                iArr3[i27] = ((kf1Var.e() ? kf1Var.f(5) : 0) << 3) + kf1Var.f(3);
                            }
                            for (int i28 = 0; i28 < f10; i28++) {
                                for (int i29 = 0; i29 < 8; i29++) {
                                    if ((iArr3[i28] & (1 << i29)) != 0) {
                                        kf1Var.n(8);
                                    }
                                }
                            }
                            i26++;
                            i11 = 6;
                        }
                        int f11 = kf1Var.f(i11) + 1;
                        for (int i30 = 0; i30 < f11; i30++) {
                            int f12 = kf1Var.f(16);
                            if (f12 != 0) {
                                ood.c("VorbisUtil", "mapping type other than 0 not supported: " + f12);
                            } else {
                                int f13 = kf1Var.e() ? kf1Var.f(4) + 1 : 1;
                                if (kf1Var.e()) {
                                    int f14 = kf1Var.f(8) + 1;
                                    for (int i31 = 0; i31 < f14; i31++) {
                                        int i32 = s2 - 1;
                                        kf1Var.n(hcf.a(i32));
                                        kf1Var.n(hcf.a(i32));
                                    }
                                }
                                if (kf1Var.f(2) != 0) {
                                    throw c68.a("to reserved bits must be zero after mapping coupling steps", null);
                                }
                                if (f13 > 1) {
                                    for (int i33 = 0; i33 < s2; i33++) {
                                        kf1Var.n(4);
                                    }
                                }
                                for (int i34 = 0; i34 < f13; i34++) {
                                    kf1Var.n(8);
                                    kf1Var.n(8);
                                    kf1Var.n(8);
                                }
                            }
                        }
                        int f15 = kf1Var.f(6) + 1;
                        wu5[] wu5VarArr = new wu5[f15];
                        for (int i35 = 0; i35 < f15; i35++) {
                            boolean e = kf1Var.e();
                            kf1Var.f(16);
                            kf1Var.f(16);
                            kf1Var.f(8);
                            wu5VarArr[i35] = new wu5((byte) 4, e);
                        }
                        if (!kf1Var.e()) {
                            throw c68.a("framing bit after modes not set as expected", null);
                        }
                        t7dVar = new t7d(fxcVar, wl8Var, bArr, wu5VarArr);
                    } else {
                        if (kf1Var.f(24) != 5653314) {
                            throw c68.a("expected code book to start with [0x56, 0x43, 0x42] at " + ((kf1Var.d << 3) + kf1Var.e), null);
                        }
                        int f16 = kf1Var.f(16);
                        int f17 = kf1Var.f(24);
                        if (kf1Var.e()) {
                            kf1Var.n(5);
                            for (int i36 = 0; i36 < f17; i36 += kf1Var.f(hcf.a(f17 - i36))) {
                            }
                        } else {
                            boolean e2 = kf1Var.e();
                            for (int i37 = 0; i37 < f17; i37++) {
                                if (!e2) {
                                    kf1Var.n(5);
                                } else if (kf1Var.e()) {
                                    kf1Var.n(5);
                                }
                            }
                        }
                        int f18 = kf1Var.f(4);
                        if (f18 > 2) {
                            throw c68.a("lookup type greater than 2 not decodable: " + f18, null);
                        }
                        if (f18 == 1 || f18 == 2) {
                            kf1Var.n(32);
                            kf1Var.n(32);
                            int f19 = kf1Var.f(4) + 1;
                            kf1Var.n(1);
                            kf1Var.n((int) ((f18 == 1 ? f16 != 0 ? (long) Math.floor(Math.pow(f17, 1.0d / f16)) : 0L : f16 * f17) * f19));
                        }
                        i7++;
                        i6 = i10;
                    }
                }
            }
        }
        t7dVar = null;
        this.n = t7dVar;
        if (t7dVar == null) {
            return true;
        }
        fxc fxcVar2 = (fxc) t7dVar.a;
        ArrayList arrayList = new ArrayList();
        arrayList.add(fxcVar2.g);
        arrayList.add((byte[]) t7dVar.c);
        xl7 a = gxc.a(cu5.r((String[]) ((wl8) t7dVar.b).b));
        tr4 tr4Var = new tr4();
        tr4Var.r = gm7.n("audio/ogg");
        tr4Var.s = gm7.n("audio/vorbis");
        tr4Var.i = fxcVar2.d;
        tr4Var.j = fxcVar2.c;
        tr4Var.M = fxcVar2.a;
        tr4Var.O = fxcVar2.b;
        tr4Var.v = arrayList;
        tr4Var.l = a;
        dq4Var.b = new ur4(tr4Var);
        return true;
    }

    @Override // ilb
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
