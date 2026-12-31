// default package

import java.util.ArrayList;
import java.util.Arrays;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class mxf extends lfb {
    public sca n;
    public int o;
    public boolean p;
    public oxf q;
    public nxf r;

    @Override // lfb
    public final void a(long j) {
        this.g = j;
        this.p = j != 0;
        oxf oxfVar = this.q;
        this.o = oxfVar != null ? oxfVar.e : 0;
    }

    @Override // lfb
    public final long b(h48 h48Var) {
        if ((h48Var.a[0] & 1) == 1) {
            return -1L;
        }
        sca scaVar = this.n;
        scaVar.getClass();
        byte b = h48Var.a[0];
        oxf oxfVar = (oxf) scaVar.b;
        rs5[] rs5VarArr = (rs5[]) scaVar.e;
        int i = rs5VarArr[(b >> 1) & (ws7.d4 >>> (8 - tei.a(rs5VarArr.length - 1)))].b ? oxfVar.f : oxfVar.e;
        long j = this.p ? (this.o + i) / 4 : 0;
        byte[] bArr = h48Var.a;
        int length = bArr.length;
        int i2 = h48Var.c + 4;
        if (length < i2) {
            byte[] copyOf = Arrays.copyOf(bArr, i2);
            h48Var.L(copyOf.length, copyOf);
        } else {
            h48Var.M(i2);
        }
        byte[] bArr2 = h48Var.a;
        int i3 = h48Var.c;
        bArr2[i3 - 4] = (byte) (j & 255);
        bArr2[i3 - 3] = (byte) ((j >>> 8) & 255);
        bArr2[i3 - 2] = (byte) ((j >>> 16) & 255);
        bArr2[i3 - 1] = (byte) ((j >>> 24) & 255);
        this.p = true;
        this.o = i;
        return j;
    }

    @Override // lfb
    public final boolean c(h48 h48Var, long j, xc9 xc9Var) {
        sca scaVar;
        int i;
        long j2;
        if (this.n != null) {
            ((qq4) xc9Var.b).getClass();
            return false;
        }
        oxf oxfVar = this.q;
        int i2 = 4;
        if (oxfVar == null) {
            tei.c(1, h48Var, false);
            h48Var.s();
            int A = h48Var.A();
            int s = h48Var.s();
            int o = h48Var.o();
            int i3 = o <= 0 ? -1 : o;
            int o2 = h48Var.o();
            int i4 = o2 <= 0 ? -1 : o2;
            h48Var.o();
            int A2 = h48Var.A();
            int pow = (int) Math.pow(2.0d, A2 & 15);
            int pow2 = (int) Math.pow(2.0d, (A2 & 240) >> 4);
            h48Var.A();
            this.q = new oxf(A, s, i3, i4, pow, pow2, Arrays.copyOf(h48Var.a, h48Var.c));
        } else {
            nxf nxfVar = this.r;
            if (nxfVar == null) {
                this.r = tei.b(h48Var, true, true);
            } else {
                int i5 = h48Var.c;
                byte[] bArr = new byte[i5];
                System.arraycopy(h48Var.a, 0, bArr, 0, i5);
                short s2 = oxfVar.a;
                int i6 = 5;
                tei.c(5, h48Var, false);
                int A3 = h48Var.A() + 1;
                af1 af1Var = new af1(h48Var.a);
                int i7 = 3;
                af1Var.n(h48Var.b << 3);
                int i8 = 0;
                while (true) {
                    int i9 = 2;
                    int i10 = i7;
                    int i11 = 16;
                    if (i8 >= A3) {
                        int i12 = 6;
                        int f = af1Var.f(6) + 1;
                        for (int i13 = 0; i13 < f; i13++) {
                            if (af1Var.f(16) != 0) {
                                throw k48.a("placeholder of time domain transforms not zeroed out", null);
                            }
                        }
                        int i14 = 1;
                        int f2 = af1Var.f(6) + 1;
                        int i15 = 0;
                        while (i15 < f2) {
                            int f3 = af1Var.f(i11);
                            if (f3 == 0) {
                                int i16 = 8;
                                af1Var.n(8);
                                af1Var.n(16);
                                af1Var.n(16);
                                af1Var.n(6);
                                af1Var.n(8);
                                int f4 = af1Var.f(4) + 1;
                                int i17 = 0;
                                while (i17 < f4) {
                                    af1Var.n(i16);
                                    i17++;
                                    i16 = 8;
                                }
                            } else {
                                if (f3 != i14) {
                                    throw k48.a("floor type greater than 1 not decodable: " + f3, null);
                                }
                                int f5 = af1Var.f(5);
                                int[] iArr = new int[f5];
                                int i18 = -1;
                                for (int i19 = 0; i19 < f5; i19++) {
                                    int f6 = af1Var.f(4);
                                    iArr[i19] = f6;
                                    if (f6 > i18) {
                                        i18 = f6;
                                    }
                                }
                                int i20 = i18 + 1;
                                int[] iArr2 = new int[i20];
                                int i21 = 0;
                                while (i21 < i20) {
                                    iArr2[i21] = af1Var.f(i10) + 1;
                                    int f7 = af1Var.f(i9);
                                    if (f7 > 0) {
                                        af1Var.n(8);
                                    }
                                    int i22 = i20;
                                    int i23 = 0;
                                    for (int i24 = 1; i23 < (i24 << f7); i24 = 1) {
                                        af1Var.n(8);
                                        i23++;
                                    }
                                    i21++;
                                    i20 = i22;
                                    i10 = 3;
                                    i9 = 2;
                                }
                                af1Var.n(i9);
                                int f8 = af1Var.f(4);
                                int i25 = 0;
                                int i26 = 0;
                                for (int i27 = 0; i27 < f5; i27++) {
                                    i25 += iArr2[iArr[i27]];
                                    while (i26 < i25) {
                                        af1Var.n(f8);
                                        i26++;
                                    }
                                }
                            }
                            i15++;
                            i10 = 3;
                            i12 = 6;
                            i9 = 2;
                            i14 = 1;
                            i11 = 16;
                        }
                        int i28 = i12;
                        int f9 = af1Var.f(i28) + 1;
                        int i29 = 0;
                        while (i29 < f9) {
                            if (af1Var.f(16) > 2) {
                                throw k48.a("residueType greater than 2 is not decodable", null);
                            }
                            af1Var.n(24);
                            af1Var.n(24);
                            af1Var.n(24);
                            int f10 = af1Var.f(i28) + 1;
                            af1Var.n(8);
                            int[] iArr3 = new int[f10];
                            for (int i30 = 0; i30 < f10; i30++) {
                                iArr3[i30] = ((af1Var.e() ? af1Var.f(5) : 0) << 3) + af1Var.f(3);
                            }
                            for (int i31 = 0; i31 < f10; i31++) {
                                for (int i32 = 0; i32 < 8; i32++) {
                                    if ((iArr3[i31] & (1 << i32)) != 0) {
                                        af1Var.n(8);
                                    }
                                }
                            }
                            i29++;
                            i28 = 6;
                        }
                        int f11 = af1Var.f(i28) + 1;
                        for (int i33 = 0; i33 < f11; i33++) {
                            int f12 = af1Var.f(16);
                            if (f12 != 0) {
                                log.d("VorbisUtil", "mapping type other than 0 not supported: " + f12);
                            } else {
                                int f13 = af1Var.e() ? af1Var.f(4) + 1 : 1;
                                if (af1Var.e()) {
                                    int f14 = af1Var.f(8) + 1;
                                    for (int i34 = 0; i34 < f14; i34++) {
                                        int i35 = s2 - 1;
                                        af1Var.n(tei.a(i35));
                                        af1Var.n(tei.a(i35));
                                    }
                                }
                                if (af1Var.f(2) != 0) {
                                    throw k48.a("to reserved bits must be zero after mapping coupling steps", null);
                                }
                                if (f13 > 1) {
                                    for (int i36 = 0; i36 < s2; i36++) {
                                        af1Var.n(4);
                                    }
                                }
                                for (int i37 = 0; i37 < f13; i37++) {
                                    af1Var.n(8);
                                    af1Var.n(8);
                                    af1Var.n(8);
                                }
                            }
                        }
                        int f15 = af1Var.f(6) + 1;
                        rs5[] rs5VarArr = new rs5[f15];
                        for (int i38 = 0; i38 < f15; i38++) {
                            boolean e = af1Var.e();
                            af1Var.f(16);
                            af1Var.f(16);
                            af1Var.f(8);
                            rs5VarArr[i38] = new rs5((byte) 4, e);
                        }
                        if (!af1Var.e()) {
                            throw k48.a("framing bit after modes not set as expected", null);
                        }
                        scaVar = new sca(oxfVar, nxfVar, bArr, rs5VarArr, (byte) 22);
                    } else {
                        if (af1Var.f(24) != 5653314) {
                            throw k48.a("expected code book to start with [0x56, 0x43, 0x42] at " + ((af1Var.d << 3) + af1Var.e), null);
                        }
                        int f16 = af1Var.f(16);
                        int f17 = af1Var.f(24);
                        if (af1Var.e()) {
                            af1Var.n(i6);
                            for (int i39 = 0; i39 < f17; i39 += af1Var.f(tei.a(f17 - i39))) {
                            }
                        } else {
                            boolean e2 = af1Var.e();
                            for (int i40 = 0; i40 < f17; i40++) {
                                if (!e2) {
                                    af1Var.n(i6);
                                } else if (af1Var.e()) {
                                    af1Var.n(i6);
                                }
                            }
                        }
                        int f18 = af1Var.f(i2);
                        if (f18 > 2) {
                            throw k48.a("lookup type greater than 2 not decodable: " + f18, null);
                        }
                        if (f18 == 1 || f18 == 2) {
                            af1Var.n(32);
                            af1Var.n(32);
                            int f19 = af1Var.f(i2) + 1;
                            af1Var.n(1);
                            if (f18 != 1) {
                                i = A3;
                                j2 = f17 * f16;
                            } else if (f16 != 0) {
                                i = A3;
                                j2 = (long) Math.floor(Math.pow(f17, 1.0d / f16));
                            } else {
                                i = A3;
                                j2 = 0;
                            }
                            af1Var.n((int) (j2 * f19));
                        } else {
                            i = A3;
                        }
                        i8++;
                        i7 = i10;
                        A3 = i;
                        i2 = 4;
                        i6 = 5;
                    }
                }
            }
        }
        scaVar = null;
        this.n = scaVar;
        if (scaVar == null) {
            return true;
        }
        oxf oxfVar2 = (oxf) scaVar.b;
        ArrayList arrayList = new ArrayList();
        arrayList.add(oxfVar2.g);
        arrayList.add((byte[]) scaVar.d);
        ij7 a = pxf.a(vr5.r(((nxf) scaVar.c).a));
        pq4 pq4Var = new pq4();
        pq4Var.r = rj7.n("audio/ogg");
        pq4Var.s = rj7.n("audio/vorbis");
        pq4Var.i = oxfVar2.d;
        pq4Var.j = oxfVar2.c;
        pq4Var.M = oxfVar2.a;
        pq4Var.O = oxfVar2.b;
        pq4Var.v = arrayList;
        pq4Var.l = a;
        xc9Var.b = new qq4(pq4Var);
        return true;
    }

    @Override // lfb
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
