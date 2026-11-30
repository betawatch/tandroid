// default package

import java.util.ArrayList;
import java.util.Arrays;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class osc extends sgb {
    public nca n;
    public int o;
    public boolean p;
    public psc q;
    public eb9 r;

    @Override // sgb
    public final void a(long j) {
        this.g = j;
        this.p = j != 0;
        psc pscVar = this.q;
        this.o = pscVar != null ? pscVar.e : 0;
    }

    @Override // sgb
    public final long b(i18 i18Var) {
        if ((i18Var.a[0] & 1) == 1) {
            return -1L;
        }
        nca ncaVar = this.n;
        ncaVar.getClass();
        byte b = i18Var.a[0];
        psc pscVar = (psc) ncaVar.a;
        mr5[] mr5VarArr = (mr5[]) ncaVar.d;
        int i = mr5VarArr[(b >> 1) & (lq7.d4 >>> (8 - k7f.a(mr5VarArr.length - 1)))].b ? pscVar.f : pscVar.e;
        long j = this.p ? (this.o + i) / 4 : 0;
        byte[] bArr = i18Var.a;
        int length = bArr.length;
        int i2 = i18Var.c + 4;
        if (length < i2) {
            byte[] copyOf = Arrays.copyOf(bArr, i2);
            i18Var.L(copyOf.length, copyOf);
        } else {
            i18Var.M(i2);
        }
        byte[] bArr2 = i18Var.a;
        int i3 = i18Var.c;
        bArr2[i3 - 4] = (byte) (j & 255);
        bArr2[i3 - 3] = (byte) ((j >>> 8) & 255);
        bArr2[i3 - 2] = (byte) ((j >>> 16) & 255);
        bArr2[i3 - 1] = (byte) ((j >>> 24) & 255);
        this.p = true;
        this.o = i;
        return j;
    }

    @Override // sgb
    public final boolean c(i18 i18Var, long j, gbb gbbVar) {
        nca ncaVar;
        if (this.n != null) {
            ((np4) gbbVar.b).getClass();
            return false;
        }
        psc pscVar = this.q;
        int i = 4;
        if (pscVar == null) {
            k7f.c(1, i18Var, false);
            i18Var.s();
            int A = i18Var.A();
            int s = i18Var.s();
            int o = i18Var.o();
            int i2 = o <= 0 ? -1 : o;
            int o2 = i18Var.o();
            int i3 = o2 <= 0 ? -1 : o2;
            i18Var.o();
            int A2 = i18Var.A();
            int pow = (int) Math.pow(2.0d, A2 & 15);
            int pow2 = (int) Math.pow(2.0d, (A2 & lq7.O3) >> 4);
            i18Var.A();
            this.q = new psc(A, s, i2, i3, pow, pow2, Arrays.copyOf(i18Var.a, i18Var.c));
        } else {
            eb9 eb9Var = this.r;
            if (eb9Var == null) {
                this.r = k7f.b(i18Var, true, true);
            } else {
                int i4 = i18Var.c;
                byte[] bArr = new byte[i4];
                System.arraycopy(i18Var.a, 0, bArr, 0, i4);
                short s2 = pscVar.a;
                int i5 = 5;
                k7f.c(5, i18Var, false);
                int A3 = i18Var.A() + 1;
                ae1 ae1Var = new ae1(i18Var.a);
                int i6 = 3;
                ae1Var.n(i18Var.b << 3);
                int i7 = 0;
                while (true) {
                    int i8 = 2;
                    int i9 = 16;
                    int i10 = i6;
                    if (i7 >= A3) {
                        int i11 = 6;
                        int f = ae1Var.f(6) + 1;
                        for (int i12 = 0; i12 < f; i12++) {
                            if (ae1Var.f(16) != 0) {
                                throw l18.a("placeholder of time domain transforms not zeroed out", null);
                            }
                        }
                        int i13 = 1;
                        int f2 = ae1Var.f(6) + 1;
                        int i14 = 0;
                        while (i14 < f2) {
                            int f3 = ae1Var.f(i9);
                            if (f3 == 0) {
                                int i15 = 8;
                                ae1Var.n(8);
                                ae1Var.n(16);
                                ae1Var.n(16);
                                ae1Var.n(6);
                                ae1Var.n(8);
                                int f4 = ae1Var.f(4) + 1;
                                int i16 = 0;
                                while (i16 < f4) {
                                    ae1Var.n(i15);
                                    i16++;
                                    i15 = 8;
                                }
                            } else {
                                if (f3 != i13) {
                                    throw l18.a("floor type greater than 1 not decodable: " + f3, null);
                                }
                                int f5 = ae1Var.f(i5);
                                int[] iArr = new int[f5];
                                int i17 = -1;
                                for (int i18 = 0; i18 < f5; i18++) {
                                    int f6 = ae1Var.f(i);
                                    iArr[i18] = f6;
                                    if (f6 > i17) {
                                        i17 = f6;
                                    }
                                }
                                int i19 = i17 + 1;
                                int[] iArr2 = new int[i19];
                                int i20 = 0;
                                while (i20 < i19) {
                                    iArr2[i20] = ae1Var.f(i10) + 1;
                                    int f7 = ae1Var.f(i8);
                                    if (f7 > 0) {
                                        ae1Var.n(8);
                                    }
                                    int i21 = 0;
                                    for (int i22 = 1; i21 < (i22 << f7); i22 = 1) {
                                        ae1Var.n(8);
                                        i21++;
                                    }
                                    i20++;
                                    i10 = 3;
                                    i8 = 2;
                                }
                                ae1Var.n(i8);
                                int f8 = ae1Var.f(4);
                                int i23 = 0;
                                int i24 = 0;
                                for (int i25 = 0; i25 < f5; i25++) {
                                    i23 += iArr2[iArr[i25]];
                                    while (i24 < i23) {
                                        ae1Var.n(f8);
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
                        int f9 = ae1Var.f(i11) + 1;
                        int i26 = 0;
                        while (i26 < f9) {
                            if (ae1Var.f(16) > 2) {
                                throw l18.a("residueType greater than 2 is not decodable", null);
                            }
                            ae1Var.n(24);
                            ae1Var.n(24);
                            ae1Var.n(24);
                            int f10 = ae1Var.f(i11) + 1;
                            ae1Var.n(8);
                            int[] iArr3 = new int[f10];
                            for (int i27 = 0; i27 < f10; i27++) {
                                iArr3[i27] = ((ae1Var.e() ? ae1Var.f(5) : 0) << 3) + ae1Var.f(3);
                            }
                            for (int i28 = 0; i28 < f10; i28++) {
                                for (int i29 = 0; i29 < 8; i29++) {
                                    if ((iArr3[i28] & (1 << i29)) != 0) {
                                        ae1Var.n(8);
                                    }
                                }
                            }
                            i26++;
                            i11 = 6;
                        }
                        int f11 = ae1Var.f(i11) + 1;
                        for (int i30 = 0; i30 < f11; i30++) {
                            int f12 = ae1Var.f(16);
                            if (f12 != 0) {
                                xjd.c("VorbisUtil", "mapping type other than 0 not supported: " + f12);
                            } else {
                                int f13 = ae1Var.e() ? ae1Var.f(4) + 1 : 1;
                                if (ae1Var.e()) {
                                    int f14 = ae1Var.f(8) + 1;
                                    for (int i31 = 0; i31 < f14; i31++) {
                                        int i32 = s2 - 1;
                                        ae1Var.n(k7f.a(i32));
                                        ae1Var.n(k7f.a(i32));
                                    }
                                }
                                if (ae1Var.f(2) != 0) {
                                    throw l18.a("to reserved bits must be zero after mapping coupling steps", null);
                                }
                                if (f13 > 1) {
                                    for (int i33 = 0; i33 < s2; i33++) {
                                        ae1Var.n(4);
                                    }
                                }
                                for (int i34 = 0; i34 < f13; i34++) {
                                    ae1Var.n(8);
                                    ae1Var.n(8);
                                    ae1Var.n(8);
                                }
                            }
                        }
                        int f15 = ae1Var.f(6) + 1;
                        mr5[] mr5VarArr = new mr5[f15];
                        for (int i35 = 0; i35 < f15; i35++) {
                            boolean e = ae1Var.e();
                            ae1Var.f(16);
                            ae1Var.f(16);
                            ae1Var.f(8);
                            mr5VarArr[i35] = new mr5((byte) 4, e);
                        }
                        if (!ae1Var.e()) {
                            throw l18.a("framing bit after modes not set as expected", null);
                        }
                        ncaVar = new nca(pscVar, eb9Var, bArr, mr5VarArr);
                    } else {
                        if (ae1Var.f(24) != 5653314) {
                            throw l18.a("expected code book to start with [0x56, 0x43, 0x42] at " + ((ae1Var.d << 3) + ae1Var.e), null);
                        }
                        int f16 = ae1Var.f(16);
                        int f17 = ae1Var.f(24);
                        if (ae1Var.e()) {
                            ae1Var.n(5);
                            for (int i36 = 0; i36 < f17; i36 += ae1Var.f(k7f.a(f17 - i36))) {
                            }
                        } else {
                            boolean e2 = ae1Var.e();
                            for (int i37 = 0; i37 < f17; i37++) {
                                if (!e2) {
                                    ae1Var.n(5);
                                } else if (ae1Var.e()) {
                                    ae1Var.n(5);
                                }
                            }
                        }
                        int f18 = ae1Var.f(4);
                        if (f18 > 2) {
                            throw l18.a("lookup type greater than 2 not decodable: " + f18, null);
                        }
                        if (f18 == 1 || f18 == 2) {
                            ae1Var.n(32);
                            ae1Var.n(32);
                            int f19 = ae1Var.f(4) + 1;
                            ae1Var.n(1);
                            ae1Var.n((int) ((f18 == 1 ? f16 != 0 ? (long) Math.floor(Math.pow(f17, 1.0d / f16)) : 0L : f16 * f17) * f19));
                        }
                        i7++;
                        i6 = i10;
                    }
                }
            }
        }
        ncaVar = null;
        this.n = ncaVar;
        if (ncaVar == null) {
            return true;
        }
        psc pscVar2 = (psc) ncaVar.a;
        ArrayList arrayList = new ArrayList();
        arrayList.add(pscVar2.g);
        arrayList.add((byte[]) ncaVar.c);
        fi7 a = qsc.a(sq5.r((String[]) ((eb9) ncaVar.b).b));
        mp4 mp4Var = new mp4();
        mp4Var.r = oi7.n("audio/ogg");
        mp4Var.s = oi7.n("audio/vorbis");
        mp4Var.i = pscVar2.d;
        mp4Var.j = pscVar2.c;
        mp4Var.M = pscVar2.a;
        mp4Var.O = pscVar2.b;
        mp4Var.v = arrayList;
        mp4Var.l = a;
        gbbVar.b = new np4(mp4Var);
        return true;
    }

    @Override // sgb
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
