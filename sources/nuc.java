// default package

import java.util.ArrayList;
import java.util.Arrays;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class nuc extends qib {
    public gea n;
    public int o;
    public boolean p;
    public ouc q;
    public fw8 r;

    @Override // qib
    public final void a(long j) {
        this.g = j;
        this.p = j != 0;
        ouc oucVar = this.q;
        this.o = oucVar != null ? oucVar.e : 0;
    }

    @Override // qib
    public final long b(c38 c38Var) {
        if ((c38Var.a[0] & 1) == 1) {
            return -1L;
        }
        gea geaVar = this.n;
        geaVar.getClass();
        byte b = c38Var.a[0];
        ouc oucVar = (ouc) geaVar.a;
        ct5[] ct5VarArr = (ct5[]) geaVar.d;
        int i = ct5VarArr[(b >> 1) & (ds7.d4 >>> (8 - o9f.a(ct5VarArr.length - 1)))].b ? oucVar.f : oucVar.e;
        long j = this.p ? (this.o + i) / 4 : 0;
        byte[] bArr = c38Var.a;
        int length = bArr.length;
        int i2 = c38Var.c + 4;
        if (length < i2) {
            byte[] copyOf = Arrays.copyOf(bArr, i2);
            c38Var.L(copyOf.length, copyOf);
        } else {
            c38Var.M(i2);
        }
        byte[] bArr2 = c38Var.a;
        int i3 = c38Var.c;
        bArr2[i3 - 4] = (byte) (j & 255);
        bArr2[i3 - 3] = (byte) ((j >>> 8) & 255);
        bArr2[i3 - 2] = (byte) ((j >>> 16) & 255);
        bArr2[i3 - 1] = (byte) ((j >>> 24) & 255);
        this.p = true;
        this.o = i;
        return j;
    }

    @Override // qib
    public final boolean c(c38 c38Var, long j, pib pibVar) {
        gea geaVar;
        if (this.n != null) {
            ((cr4) pibVar.b).getClass();
            return false;
        }
        ouc oucVar = this.q;
        int i = 4;
        if (oucVar == null) {
            o9f.c(1, c38Var, false);
            c38Var.s();
            int A = c38Var.A();
            int s = c38Var.s();
            int o = c38Var.o();
            int i2 = o <= 0 ? -1 : o;
            int o2 = c38Var.o();
            int i3 = o2 <= 0 ? -1 : o2;
            c38Var.o();
            int A2 = c38Var.A();
            int pow = (int) Math.pow(2.0d, A2 & 15);
            int pow2 = (int) Math.pow(2.0d, (A2 & ds7.O3) >> 4);
            c38Var.A();
            this.q = new ouc(A, s, i2, i3, pow, pow2, Arrays.copyOf(c38Var.a, c38Var.c));
        } else {
            fw8 fw8Var = this.r;
            if (fw8Var == null) {
                this.r = o9f.b(c38Var, true, true);
            } else {
                int i4 = c38Var.c;
                byte[] bArr = new byte[i4];
                System.arraycopy(c38Var.a, 0, bArr, 0, i4);
                short s2 = oucVar.a;
                int i5 = 5;
                o9f.c(5, c38Var, false);
                int A3 = c38Var.A() + 1;
                ze1 ze1Var = new ze1(c38Var.a);
                int i6 = 3;
                ze1Var.n(c38Var.b << 3);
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
                                throw f38.a("placeholder of time domain transforms not zeroed out", null);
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
                                    throw f38.a("floor type greater than 1 not decodable: " + f3, null);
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
                                throw f38.a("residueType greater than 2 is not decodable", null);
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
                                amd.c("VorbisUtil", "mapping type other than 0 not supported: " + f12);
                            } else {
                                int f13 = ze1Var.e() ? ze1Var.f(4) + 1 : 1;
                                if (ze1Var.e()) {
                                    int f14 = ze1Var.f(8) + 1;
                                    for (int i31 = 0; i31 < f14; i31++) {
                                        int i32 = s2 - 1;
                                        ze1Var.n(o9f.a(i32));
                                        ze1Var.n(o9f.a(i32));
                                    }
                                }
                                if (ze1Var.f(2) != 0) {
                                    throw f38.a("to reserved bits must be zero after mapping coupling steps", null);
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
                        ct5[] ct5VarArr = new ct5[f15];
                        for (int i35 = 0; i35 < f15; i35++) {
                            boolean e = ze1Var.e();
                            ze1Var.f(16);
                            ze1Var.f(16);
                            ze1Var.f(8);
                            ct5VarArr[i35] = new ct5((byte) 4, e);
                        }
                        if (!ze1Var.e()) {
                            throw f38.a("framing bit after modes not set as expected", null);
                        }
                        geaVar = new gea(oucVar, fw8Var, bArr, ct5VarArr);
                    } else {
                        if (ze1Var.f(24) != 5653314) {
                            throw f38.a("expected code book to start with [0x56, 0x43, 0x42] at " + ((ze1Var.d << 3) + ze1Var.e), null);
                        }
                        int f16 = ze1Var.f(16);
                        int f17 = ze1Var.f(24);
                        if (ze1Var.e()) {
                            ze1Var.n(5);
                            for (int i36 = 0; i36 < f17; i36 += ze1Var.f(o9f.a(f17 - i36))) {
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
                            throw f38.a("lookup type greater than 2 not decodable: " + f18, null);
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
        geaVar = null;
        this.n = geaVar;
        if (geaVar == null) {
            return true;
        }
        ouc oucVar2 = (ouc) geaVar.a;
        ArrayList arrayList = new ArrayList();
        arrayList.add(oucVar2.g);
        arrayList.add((byte[]) geaVar.c);
        zj7 a = puc.a(is5.r((String[]) ((fw8) geaVar.b).b));
        br4 br4Var = new br4();
        br4Var.r = ik7.n("audio/ogg");
        br4Var.s = ik7.n("audio/vorbis");
        br4Var.i = oucVar2.d;
        br4Var.j = oucVar2.c;
        br4Var.M = oucVar2.a;
        br4Var.O = oucVar2.b;
        br4Var.v = arrayList;
        br4Var.l = a;
        pibVar.b = new cr4(br4Var);
        return true;
    }

    @Override // qib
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
