// default package

import java.util.ArrayList;
import java.util.Arrays;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes.dex */
public final class ouc extends rib {
    public hea n;
    public int o;
    public boolean p;
    public puc q;
    public gw8 r;

    @Override // rib
    public final void a(long j) {
        this.g = j;
        this.p = j != 0;
        puc pucVar = this.q;
        this.o = pucVar != null ? pucVar.e : 0;
    }

    @Override // rib
    public final long b(d38 d38Var) {
        if ((d38Var.a[0] & 1) == 1) {
            return -1L;
        }
        hea heaVar = this.n;
        heaVar.getClass();
        byte b = d38Var.a[0];
        puc pucVar = (puc) heaVar.a;
        et5[] et5VarArr = (et5[]) heaVar.d;
        int i = et5VarArr[(b >> 1) & (es7.d4 >>> (8 - o9f.a(et5VarArr.length - 1)))].b ? pucVar.f : pucVar.e;
        long j = this.p ? (this.o + i) / 4 : 0;
        byte[] bArr = d38Var.a;
        int length = bArr.length;
        int i2 = d38Var.c + 4;
        if (length < i2) {
            byte[] copyOf = Arrays.copyOf(bArr, i2);
            d38Var.L(copyOf.length, copyOf);
        } else {
            d38Var.M(i2);
        }
        byte[] bArr2 = d38Var.a;
        int i3 = d38Var.c;
        bArr2[i3 - 4] = (byte) (j & 255);
        bArr2[i3 - 3] = (byte) ((j >>> 8) & 255);
        bArr2[i3 - 2] = (byte) ((j >>> 16) & 255);
        bArr2[i3 - 1] = (byte) ((j >>> 24) & 255);
        this.p = true;
        this.o = i;
        return j;
    }

    @Override // rib
    public final boolean c(d38 d38Var, long j, qib qibVar) {
        hea heaVar;
        if (this.n != null) {
            ((er4) qibVar.b).getClass();
            return false;
        }
        puc pucVar = this.q;
        int i = 4;
        if (pucVar == null) {
            o9f.c(1, d38Var, false);
            d38Var.s();
            int A = d38Var.A();
            int s = d38Var.s();
            int o = d38Var.o();
            int i2 = o <= 0 ? -1 : o;
            int o2 = d38Var.o();
            int i3 = o2 <= 0 ? -1 : o2;
            d38Var.o();
            int A2 = d38Var.A();
            int pow = (int) Math.pow(2.0d, A2 & 15);
            int pow2 = (int) Math.pow(2.0d, (A2 & es7.O3) >> 4);
            d38Var.A();
            this.q = new puc(A, s, i2, i3, pow, pow2, Arrays.copyOf(d38Var.a, d38Var.c));
        } else {
            gw8 gw8Var = this.r;
            if (gw8Var == null) {
                this.r = o9f.b(d38Var, true, true);
            } else {
                int i4 = d38Var.c;
                byte[] bArr = new byte[i4];
                System.arraycopy(d38Var.a, 0, bArr, 0, i4);
                short s2 = pucVar.a;
                int i5 = 5;
                o9f.c(5, d38Var, false);
                int A3 = d38Var.A() + 1;
                af1 af1Var = new af1(d38Var.a);
                int i6 = 3;
                af1Var.n(d38Var.b << 3);
                int i7 = 0;
                while (true) {
                    int i8 = 2;
                    int i9 = 16;
                    int i10 = i6;
                    if (i7 >= A3) {
                        int i11 = 6;
                        int f = af1Var.f(6) + 1;
                        for (int i12 = 0; i12 < f; i12++) {
                            if (af1Var.f(16) != 0) {
                                throw g38.a("placeholder of time domain transforms not zeroed out", null);
                            }
                        }
                        int i13 = 1;
                        int f2 = af1Var.f(6) + 1;
                        int i14 = 0;
                        while (i14 < f2) {
                            int f3 = af1Var.f(i9);
                            if (f3 == 0) {
                                int i15 = 8;
                                af1Var.n(8);
                                af1Var.n(16);
                                af1Var.n(16);
                                af1Var.n(6);
                                af1Var.n(8);
                                int f4 = af1Var.f(4) + 1;
                                int i16 = 0;
                                while (i16 < f4) {
                                    af1Var.n(i15);
                                    i16++;
                                    i15 = 8;
                                }
                            } else {
                                if (f3 != i13) {
                                    throw g38.a("floor type greater than 1 not decodable: " + f3, null);
                                }
                                int f5 = af1Var.f(i5);
                                int[] iArr = new int[f5];
                                int i17 = -1;
                                for (int i18 = 0; i18 < f5; i18++) {
                                    int f6 = af1Var.f(i);
                                    iArr[i18] = f6;
                                    if (f6 > i17) {
                                        i17 = f6;
                                    }
                                }
                                int i19 = i17 + 1;
                                int[] iArr2 = new int[i19];
                                int i20 = 0;
                                while (i20 < i19) {
                                    iArr2[i20] = af1Var.f(i10) + 1;
                                    int f7 = af1Var.f(i8);
                                    if (f7 > 0) {
                                        af1Var.n(8);
                                    }
                                    int i21 = 0;
                                    for (int i22 = 1; i21 < (i22 << f7); i22 = 1) {
                                        af1Var.n(8);
                                        i21++;
                                    }
                                    i20++;
                                    i10 = 3;
                                    i8 = 2;
                                }
                                af1Var.n(i8);
                                int f8 = af1Var.f(4);
                                int i23 = 0;
                                int i24 = 0;
                                for (int i25 = 0; i25 < f5; i25++) {
                                    i23 += iArr2[iArr[i25]];
                                    while (i24 < i23) {
                                        af1Var.n(f8);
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
                        int f9 = af1Var.f(i11) + 1;
                        int i26 = 0;
                        while (i26 < f9) {
                            if (af1Var.f(16) > 2) {
                                throw g38.a("residueType greater than 2 is not decodable", null);
                            }
                            af1Var.n(24);
                            af1Var.n(24);
                            af1Var.n(24);
                            int f10 = af1Var.f(i11) + 1;
                            af1Var.n(8);
                            int[] iArr3 = new int[f10];
                            for (int i27 = 0; i27 < f10; i27++) {
                                iArr3[i27] = ((af1Var.e() ? af1Var.f(5) : 0) << 3) + af1Var.f(3);
                            }
                            for (int i28 = 0; i28 < f10; i28++) {
                                for (int i29 = 0; i29 < 8; i29++) {
                                    if ((iArr3[i28] & (1 << i29)) != 0) {
                                        af1Var.n(8);
                                    }
                                }
                            }
                            i26++;
                            i11 = 6;
                        }
                        int f11 = af1Var.f(i11) + 1;
                        for (int i30 = 0; i30 < f11; i30++) {
                            int f12 = af1Var.f(16);
                            if (f12 != 0) {
                                amd.c("VorbisUtil", "mapping type other than 0 not supported: " + f12);
                            } else {
                                int f13 = af1Var.e() ? af1Var.f(4) + 1 : 1;
                                if (af1Var.e()) {
                                    int f14 = af1Var.f(8) + 1;
                                    for (int i31 = 0; i31 < f14; i31++) {
                                        int i32 = s2 - 1;
                                        af1Var.n(o9f.a(i32));
                                        af1Var.n(o9f.a(i32));
                                    }
                                }
                                if (af1Var.f(2) != 0) {
                                    throw g38.a("to reserved bits must be zero after mapping coupling steps", null);
                                }
                                if (f13 > 1) {
                                    for (int i33 = 0; i33 < s2; i33++) {
                                        af1Var.n(4);
                                    }
                                }
                                for (int i34 = 0; i34 < f13; i34++) {
                                    af1Var.n(8);
                                    af1Var.n(8);
                                    af1Var.n(8);
                                }
                            }
                        }
                        int f15 = af1Var.f(6) + 1;
                        et5[] et5VarArr = new et5[f15];
                        for (int i35 = 0; i35 < f15; i35++) {
                            boolean e = af1Var.e();
                            af1Var.f(16);
                            af1Var.f(16);
                            af1Var.f(8);
                            et5VarArr[i35] = new et5((byte) 4, e);
                        }
                        if (!af1Var.e()) {
                            throw g38.a("framing bit after modes not set as expected", null);
                        }
                        heaVar = new hea(pucVar, gw8Var, bArr, et5VarArr);
                    } else {
                        if (af1Var.f(24) != 5653314) {
                            throw g38.a("expected code book to start with [0x56, 0x43, 0x42] at " + ((af1Var.d << 3) + af1Var.e), null);
                        }
                        int f16 = af1Var.f(16);
                        int f17 = af1Var.f(24);
                        if (af1Var.e()) {
                            af1Var.n(5);
                            for (int i36 = 0; i36 < f17; i36 += af1Var.f(o9f.a(f17 - i36))) {
                            }
                        } else {
                            boolean e2 = af1Var.e();
                            for (int i37 = 0; i37 < f17; i37++) {
                                if (!e2) {
                                    af1Var.n(5);
                                } else if (af1Var.e()) {
                                    af1Var.n(5);
                                }
                            }
                        }
                        int f18 = af1Var.f(4);
                        if (f18 > 2) {
                            throw g38.a("lookup type greater than 2 not decodable: " + f18, null);
                        }
                        if (f18 == 1 || f18 == 2) {
                            af1Var.n(32);
                            af1Var.n(32);
                            int f19 = af1Var.f(4) + 1;
                            af1Var.n(1);
                            af1Var.n((int) ((f18 == 1 ? f16 != 0 ? (long) Math.floor(Math.pow(f17, 1.0d / f16)) : 0L : f16 * f17) * f19));
                        }
                        i7++;
                        i6 = i10;
                    }
                }
            }
        }
        heaVar = null;
        this.n = heaVar;
        if (heaVar == null) {
            return true;
        }
        puc pucVar2 = (puc) heaVar.a;
        ArrayList arrayList = new ArrayList();
        arrayList.add(pucVar2.g);
        arrayList.add((byte[]) heaVar.c);
        ak7 a = quc.a(ks5.r((String[]) ((gw8) heaVar.b).b));
        dr4 dr4Var = new dr4();
        dr4Var.r = jk7.n("audio/ogg");
        dr4Var.s = jk7.n("audio/vorbis");
        dr4Var.i = pucVar2.d;
        dr4Var.j = pucVar2.c;
        dr4Var.M = pucVar2.a;
        dr4Var.O = pucVar2.b;
        dr4Var.v = arrayList;
        dr4Var.l = a;
        qibVar.b = new er4(dr4Var);
        return true;
    }

    @Override // rib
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
