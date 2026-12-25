// default package

import java.util.ArrayList;
import java.util.Arrays;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class mad extends wvb {
    public fld n;
    public int o;
    public boolean p;
    public nad q;
    public dv8 r;

    @Override // wvb
    public final void a(long j) {
        this.g = j;
        this.p = j != 0;
        nad nadVar = this.q;
        this.o = nadVar != null ? nadVar.e : 0;
    }

    @Override // wvb
    public final long b(yd8 yd8Var) {
        if ((yd8Var.a[0] & 1) == 1) {
            return -1L;
        }
        fld fldVar = this.n;
        fldVar.getClass();
        byte b = yd8Var.a[0];
        nad nadVar = (nad) fldVar.b;
        t16[] t16VarArr = (t16[]) fldVar.e;
        int i = t16VarArr[(b >> 1) & (v28.d4 >>> (8 - iqf.a(t16VarArr.length - 1)))].b ? nadVar.f : nadVar.e;
        long j = this.p ? (this.o + i) / 4 : 0;
        byte[] bArr = yd8Var.a;
        int length = bArr.length;
        int i2 = yd8Var.c + 4;
        if (length < i2) {
            byte[] copyOf = Arrays.copyOf(bArr, i2);
            yd8Var.L(copyOf.length, copyOf);
        } else {
            yd8Var.M(i2);
        }
        byte[] bArr2 = yd8Var.a;
        int i3 = yd8Var.c;
        bArr2[i3 - 4] = (byte) (j & 255);
        bArr2[i3 - 3] = (byte) ((j >>> 8) & 255);
        bArr2[i3 - 2] = (byte) ((j >>> 16) & 255);
        bArr2[i3 - 1] = (byte) ((j >>> 24) & 255);
        this.p = true;
        this.o = i;
        return j;
    }

    @Override // wvb
    public final boolean c(yd8 yd8Var, long j, t7b t7bVar) {
        fld fldVar;
        int i;
        long j2;
        if (this.n != null) {
            ((gx4) t7bVar.b).getClass();
            return false;
        }
        nad nadVar = this.q;
        int i2 = 4;
        if (nadVar == null) {
            iqf.c(1, yd8Var, false);
            yd8Var.s();
            int A = yd8Var.A();
            int s = yd8Var.s();
            int o = yd8Var.o();
            int i3 = o <= 0 ? -1 : o;
            int o2 = yd8Var.o();
            int i4 = o2 <= 0 ? -1 : o2;
            yd8Var.o();
            int A2 = yd8Var.A();
            int pow = (int) Math.pow(2.0d, A2 & 15);
            int pow2 = (int) Math.pow(2.0d, (A2 & v28.P3) >> 4);
            yd8Var.A();
            this.q = new nad(A, s, i3, i4, pow, pow2, Arrays.copyOf(yd8Var.a, yd8Var.c));
        } else {
            dv8 dv8Var = this.r;
            if (dv8Var == null) {
                this.r = iqf.b(yd8Var, true, true);
            } else {
                int i5 = yd8Var.c;
                byte[] bArr = new byte[i5];
                System.arraycopy(yd8Var.a, 0, bArr, 0, i5);
                short s2 = nadVar.a;
                int i6 = 5;
                iqf.c(5, yd8Var, false);
                int A3 = yd8Var.A() + 1;
                bh1 bh1Var = new bh1(yd8Var.a);
                int i7 = 3;
                bh1Var.n(yd8Var.b << 3);
                int i8 = 0;
                while (true) {
                    int i9 = 2;
                    int i10 = i7;
                    int i11 = 16;
                    if (i8 >= A3) {
                        int i12 = 6;
                        int f = bh1Var.f(6) + 1;
                        for (int i13 = 0; i13 < f; i13++) {
                            if (bh1Var.f(16) != 0) {
                                throw be8.a("placeholder of time domain transforms not zeroed out", null);
                            }
                        }
                        int i14 = 1;
                        int f2 = bh1Var.f(6) + 1;
                        int i15 = 0;
                        while (i15 < f2) {
                            int f3 = bh1Var.f(i11);
                            if (f3 == 0) {
                                int i16 = 8;
                                bh1Var.n(8);
                                bh1Var.n(16);
                                bh1Var.n(16);
                                bh1Var.n(6);
                                bh1Var.n(8);
                                int f4 = bh1Var.f(4) + 1;
                                int i17 = 0;
                                while (i17 < f4) {
                                    bh1Var.n(i16);
                                    i17++;
                                    i16 = 8;
                                }
                            } else {
                                if (f3 != i14) {
                                    throw be8.a("floor type greater than 1 not decodable: " + f3, null);
                                }
                                int f5 = bh1Var.f(5);
                                int[] iArr = new int[f5];
                                int i18 = -1;
                                for (int i19 = 0; i19 < f5; i19++) {
                                    int f6 = bh1Var.f(4);
                                    iArr[i19] = f6;
                                    if (f6 > i18) {
                                        i18 = f6;
                                    }
                                }
                                int i20 = i18 + 1;
                                int[] iArr2 = new int[i20];
                                int i21 = 0;
                                while (i21 < i20) {
                                    iArr2[i21] = bh1Var.f(i10) + 1;
                                    int f7 = bh1Var.f(i9);
                                    if (f7 > 0) {
                                        bh1Var.n(8);
                                    }
                                    int i22 = i20;
                                    int i23 = 0;
                                    for (int i24 = 1; i23 < (i24 << f7); i24 = 1) {
                                        bh1Var.n(8);
                                        i23++;
                                    }
                                    i21++;
                                    i20 = i22;
                                    i10 = 3;
                                    i9 = 2;
                                }
                                bh1Var.n(i9);
                                int f8 = bh1Var.f(4);
                                int i25 = 0;
                                int i26 = 0;
                                for (int i27 = 0; i27 < f5; i27++) {
                                    i25 += iArr2[iArr[i27]];
                                    while (i26 < i25) {
                                        bh1Var.n(f8);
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
                        int f9 = bh1Var.f(i28) + 1;
                        int i29 = 0;
                        while (i29 < f9) {
                            if (bh1Var.f(16) > 2) {
                                throw be8.a("residueType greater than 2 is not decodable", null);
                            }
                            bh1Var.n(24);
                            bh1Var.n(24);
                            bh1Var.n(24);
                            int f10 = bh1Var.f(i28) + 1;
                            bh1Var.n(8);
                            int[] iArr3 = new int[f10];
                            for (int i30 = 0; i30 < f10; i30++) {
                                iArr3[i30] = ((bh1Var.e() ? bh1Var.f(5) : 0) << 3) + bh1Var.f(3);
                            }
                            for (int i31 = 0; i31 < f10; i31++) {
                                for (int i32 = 0; i32 < 8; i32++) {
                                    if ((iArr3[i31] & (1 << i32)) != 0) {
                                        bh1Var.n(8);
                                    }
                                }
                            }
                            i29++;
                            i28 = 6;
                        }
                        int f11 = bh1Var.f(i28) + 1;
                        for (int i33 = 0; i33 < f11; i33++) {
                            int f12 = bh1Var.f(16);
                            if (f12 != 0) {
                                b2e.d("VorbisUtil", "mapping type other than 0 not supported: " + f12);
                            } else {
                                int f13 = bh1Var.e() ? bh1Var.f(4) + 1 : 1;
                                if (bh1Var.e()) {
                                    int f14 = bh1Var.f(8) + 1;
                                    for (int i34 = 0; i34 < f14; i34++) {
                                        int i35 = s2 - 1;
                                        bh1Var.n(iqf.a(i35));
                                        bh1Var.n(iqf.a(i35));
                                    }
                                }
                                if (bh1Var.f(2) != 0) {
                                    throw be8.a("to reserved bits must be zero after mapping coupling steps", null);
                                }
                                if (f13 > 1) {
                                    for (int i36 = 0; i36 < s2; i36++) {
                                        bh1Var.n(4);
                                    }
                                }
                                for (int i37 = 0; i37 < f13; i37++) {
                                    bh1Var.n(8);
                                    bh1Var.n(8);
                                    bh1Var.n(8);
                                }
                            }
                        }
                        int f15 = bh1Var.f(6) + 1;
                        t16[] t16VarArr = new t16[f15];
                        for (int i38 = 0; i38 < f15; i38++) {
                            boolean e = bh1Var.e();
                            bh1Var.f(16);
                            bh1Var.f(16);
                            bh1Var.f(8);
                            t16VarArr[i38] = new t16((byte) 4, e);
                        }
                        if (!bh1Var.e()) {
                            throw be8.a("framing bit after modes not set as expected", null);
                        }
                        fldVar = new fld(nadVar, dv8Var, bArr, t16VarArr, (byte) 19);
                    } else {
                        if (bh1Var.f(24) != 5653314) {
                            throw be8.a("expected code book to start with [0x56, 0x43, 0x42] at " + ((bh1Var.d << 3) + bh1Var.e), null);
                        }
                        int f16 = bh1Var.f(16);
                        int f17 = bh1Var.f(24);
                        if (bh1Var.e()) {
                            bh1Var.n(i6);
                            for (int i39 = 0; i39 < f17; i39 += bh1Var.f(iqf.a(f17 - i39))) {
                            }
                        } else {
                            boolean e2 = bh1Var.e();
                            for (int i40 = 0; i40 < f17; i40++) {
                                if (!e2) {
                                    bh1Var.n(i6);
                                } else if (bh1Var.e()) {
                                    bh1Var.n(i6);
                                }
                            }
                        }
                        int f18 = bh1Var.f(i2);
                        if (f18 > 2) {
                            throw be8.a("lookup type greater than 2 not decodable: " + f18, null);
                        }
                        if (f18 == 1 || f18 == 2) {
                            bh1Var.n(32);
                            bh1Var.n(32);
                            int f19 = bh1Var.f(i2) + 1;
                            bh1Var.n(1);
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
                            bh1Var.n((int) (j2 * f19));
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
        fldVar = null;
        this.n = fldVar;
        if (fldVar == null) {
            return true;
        }
        nad nadVar2 = (nad) fldVar.b;
        ArrayList arrayList = new ArrayList();
        arrayList.add(nadVar2.g);
        arrayList.add((byte[]) fldVar.d);
        ct7 a = oad.a(x06.r((String[]) ((dv8) fldVar.c).b));
        fx4 fx4Var = new fx4();
        fx4Var.r = lt7.n("audio/ogg");
        fx4Var.s = lt7.n("audio/vorbis");
        fx4Var.i = nadVar2.d;
        fx4Var.j = nadVar2.c;
        fx4Var.M = nadVar2.a;
        fx4Var.O = nadVar2.b;
        fx4Var.v = arrayList;
        fx4Var.l = a;
        t7bVar.b = new gx4(fx4Var);
        return true;
    }

    @Override // wvb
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
