// default package

import java.util.ArrayList;
import java.util.Arrays;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class orc extends vfb {
    public nba n;
    public int o;
    public boolean p;
    public prc q;
    public ha9 r;

    @Override // vfb
    public final void a(long j) {
        this.g = j;
        this.p = j != 0;
        prc prcVar = this.q;
        this.o = prcVar != null ? prcVar.e : 0;
    }

    @Override // vfb
    public final long b(n08 n08Var) {
        if ((n08Var.a[0] & 1) == 1) {
            return -1L;
        }
        nba nbaVar = this.n;
        nbaVar.getClass();
        byte b = n08Var.a[0];
        prc prcVar = (prc) nbaVar.a;
        er5[] er5VarArr = (er5[]) nbaVar.d;
        int i = er5VarArr[(b >> 1) & (op7.d4 >>> (8 - d6f.a(er5VarArr.length - 1)))].b ? prcVar.f : prcVar.e;
        long j = this.p ? (this.o + i) / 4 : 0;
        byte[] bArr = n08Var.a;
        int length = bArr.length;
        int i2 = n08Var.c + 4;
        if (length < i2) {
            byte[] copyOf = Arrays.copyOf(bArr, i2);
            n08Var.L(copyOf.length, copyOf);
        } else {
            n08Var.M(i2);
        }
        byte[] bArr2 = n08Var.a;
        int i3 = n08Var.c;
        bArr2[i3 - 4] = (byte) (j & 255);
        bArr2[i3 - 3] = (byte) ((j >>> 8) & 255);
        bArr2[i3 - 2] = (byte) ((j >>> 16) & 255);
        bArr2[i3 - 1] = (byte) ((j >>> 24) & 255);
        this.p = true;
        this.o = i;
        return j;
    }

    @Override // vfb
    public final boolean c(n08 n08Var, long j, ufb ufbVar) {
        nba nbaVar;
        if (this.n != null) {
            ((np4) ufbVar.b).getClass();
            return false;
        }
        prc prcVar = this.q;
        int i = 4;
        if (prcVar == null) {
            d6f.c(1, n08Var, false);
            n08Var.s();
            int A = n08Var.A();
            int s = n08Var.s();
            int o = n08Var.o();
            int i2 = o <= 0 ? -1 : o;
            int o2 = n08Var.o();
            int i3 = o2 <= 0 ? -1 : o2;
            n08Var.o();
            int A2 = n08Var.A();
            int pow = (int) Math.pow(2.0d, A2 & 15);
            int pow2 = (int) Math.pow(2.0d, (A2 & op7.O3) >> 4);
            n08Var.A();
            this.q = new prc(A, s, i2, i3, pow, pow2, Arrays.copyOf(n08Var.a, n08Var.c));
        } else {
            ha9 ha9Var = this.r;
            if (ha9Var == null) {
                this.r = d6f.b(n08Var, true, true);
            } else {
                int i4 = n08Var.c;
                byte[] bArr = new byte[i4];
                System.arraycopy(n08Var.a, 0, bArr, 0, i4);
                short s2 = prcVar.a;
                int i5 = 5;
                d6f.c(5, n08Var, false);
                int A3 = n08Var.A() + 1;
                ze1 ze1Var = new ze1(n08Var.a);
                int i6 = 3;
                ze1Var.n(n08Var.b << 3);
                int i7 = 0;
                while (true) {
                    int i8 = 2;
                    int i9 = 16;
                    int i10 = i6;
                    if (i7 >= A3) {
                        int i11 = 6;
                        int f = ze1Var.f(6) + 1;
                        for (int i12 = 0; i12 < f; i12++) {
                            if (ze1Var.f(16) != 0) {
                                throw q08.a("placeholder of time domain transforms not zeroed out", null);
                            }
                        }
                        int i13 = 1;
                        int f2 = ze1Var.f(6) + 1;
                        int i14 = 0;
                        while (i14 < f2) {
                            int f3 = ze1Var.f(i9);
                            if (f3 == 0) {
                                int i15 = 8;
                                ze1Var.n(8);
                                ze1Var.n(16);
                                ze1Var.n(16);
                                ze1Var.n(6);
                                ze1Var.n(8);
                                int f4 = ze1Var.f(4) + 1;
                                int i16 = 0;
                                while (i16 < f4) {
                                    ze1Var.n(i15);
                                    i16++;
                                    i15 = 8;
                                }
                            } else {
                                if (f3 != i13) {
                                    throw q08.a("floor type greater than 1 not decodable: " + f3, null);
                                }
                                int f5 = ze1Var.f(i5);
                                int[] iArr = new int[f5];
                                int i17 = -1;
                                for (int i18 = 0; i18 < f5; i18++) {
                                    int f6 = ze1Var.f(i);
                                    iArr[i18] = f6;
                                    if (f6 > i17) {
                                        i17 = f6;
                                    }
                                }
                                int i19 = i17 + 1;
                                int[] iArr2 = new int[i19];
                                int i20 = 0;
                                while (i20 < i19) {
                                    iArr2[i20] = ze1Var.f(i10) + 1;
                                    int f7 = ze1Var.f(i8);
                                    if (f7 > 0) {
                                        ze1Var.n(8);
                                    }
                                    int i21 = 0;
                                    for (int i22 = 1; i21 < (i22 << f7); i22 = 1) {
                                        ze1Var.n(8);
                                        i21++;
                                    }
                                    i20++;
                                    i10 = 3;
                                    i8 = 2;
                                }
                                ze1Var.n(i8);
                                int f8 = ze1Var.f(4);
                                int i23 = 0;
                                int i24 = 0;
                                for (int i25 = 0; i25 < f5; i25++) {
                                    i23 += iArr2[iArr[i25]];
                                    while (i24 < i23) {
                                        ze1Var.n(f8);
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
                        int f9 = ze1Var.f(i11) + 1;
                        int i26 = 0;
                        while (i26 < f9) {
                            if (ze1Var.f(16) > 2) {
                                throw q08.a("residueType greater than 2 is not decodable", null);
                            }
                            ze1Var.n(24);
                            ze1Var.n(24);
                            ze1Var.n(24);
                            int f10 = ze1Var.f(i11) + 1;
                            ze1Var.n(8);
                            int[] iArr3 = new int[f10];
                            for (int i27 = 0; i27 < f10; i27++) {
                                iArr3[i27] = ((ze1Var.e() ? ze1Var.f(5) : 0) << 3) + ze1Var.f(3);
                            }
                            for (int i28 = 0; i28 < f10; i28++) {
                                for (int i29 = 0; i29 < 8; i29++) {
                                    if ((iArr3[i28] & (1 << i29)) != 0) {
                                        ze1Var.n(8);
                                    }
                                }
                            }
                            i26++;
                            i11 = 6;
                        }
                        int f11 = ze1Var.f(i11) + 1;
                        for (int i30 = 0; i30 < f11; i30++) {
                            int f12 = ze1Var.f(16);
                            if (f12 != 0) {
                                rid.c("VorbisUtil", "mapping type other than 0 not supported: " + f12);
                            } else {
                                int f13 = ze1Var.e() ? ze1Var.f(4) + 1 : 1;
                                if (ze1Var.e()) {
                                    int f14 = ze1Var.f(8) + 1;
                                    for (int i31 = 0; i31 < f14; i31++) {
                                        int i32 = s2 - 1;
                                        ze1Var.n(d6f.a(i32));
                                        ze1Var.n(d6f.a(i32));
                                    }
                                }
                                if (ze1Var.f(2) != 0) {
                                    throw q08.a("to reserved bits must be zero after mapping coupling steps", null);
                                }
                                if (f13 > 1) {
                                    for (int i33 = 0; i33 < s2; i33++) {
                                        ze1Var.n(4);
                                    }
                                }
                                for (int i34 = 0; i34 < f13; i34++) {
                                    ze1Var.n(8);
                                    ze1Var.n(8);
                                    ze1Var.n(8);
                                }
                            }
                        }
                        int f15 = ze1Var.f(6) + 1;
                        er5[] er5VarArr = new er5[f15];
                        for (int i35 = 0; i35 < f15; i35++) {
                            boolean e = ze1Var.e();
                            ze1Var.f(16);
                            ze1Var.f(16);
                            ze1Var.f(8);
                            er5VarArr[i35] = new er5((byte) 4, e);
                        }
                        if (!ze1Var.e()) {
                            throw q08.a("framing bit after modes not set as expected", null);
                        }
                        nbaVar = new nba(prcVar, ha9Var, bArr, er5VarArr);
                    } else {
                        if (ze1Var.f(24) != 5653314) {
                            throw q08.a("expected code book to start with [0x56, 0x43, 0x42] at " + ((ze1Var.d << 3) + ze1Var.e), null);
                        }
                        int f16 = ze1Var.f(16);
                        int f17 = ze1Var.f(24);
                        if (ze1Var.e()) {
                            ze1Var.n(5);
                            for (int i36 = 0; i36 < f17; i36 += ze1Var.f(d6f.a(f17 - i36))) {
                            }
                        } else {
                            boolean e2 = ze1Var.e();
                            for (int i37 = 0; i37 < f17; i37++) {
                                if (!e2) {
                                    ze1Var.n(5);
                                } else if (ze1Var.e()) {
                                    ze1Var.n(5);
                                }
                            }
                        }
                        int f18 = ze1Var.f(4);
                        if (f18 > 2) {
                            throw q08.a("lookup type greater than 2 not decodable: " + f18, null);
                        }
                        if (f18 == 1 || f18 == 2) {
                            ze1Var.n(32);
                            ze1Var.n(32);
                            int f19 = ze1Var.f(4) + 1;
                            ze1Var.n(1);
                            ze1Var.n((int) ((f18 == 1 ? f16 != 0 ? (long) Math.floor(Math.pow(f17, 1.0d / f16)) : 0L : f16 * f17) * f19));
                        }
                        i7++;
                        i6 = i10;
                    }
                }
            }
        }
        nbaVar = null;
        this.n = nbaVar;
        if (nbaVar == null) {
            return true;
        }
        prc prcVar2 = (prc) nbaVar.a;
        ArrayList arrayList = new ArrayList();
        arrayList.add(prcVar2.g);
        arrayList.add((byte[]) nbaVar.c);
        yh7 a = qrc.a(kq5.r((String[]) ((ha9) nbaVar.b).b));
        mp4 mp4Var = new mp4();
        mp4Var.r = hi7.n("audio/ogg");
        mp4Var.s = hi7.n("audio/vorbis");
        mp4Var.i = prcVar2.d;
        mp4Var.j = prcVar2.c;
        mp4Var.M = prcVar2.a;
        mp4Var.O = prcVar2.b;
        mp4Var.v = arrayList;
        mp4Var.l = a;
        ufbVar.b = new np4(mp4Var);
        return true;
    }

    @Override // vfb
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
