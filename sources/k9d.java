// default package

import java.util.ArrayList;
import java.util.Arrays;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class k9d extends tub {
    public zjd n;
    public int o;
    public boolean p;
    public l9d q;
    public it8 r;

    @Override // tub
    public final void a(long j) {
        this.g = j;
        this.p = j != 0;
        l9d l9dVar = this.q;
        this.o = l9dVar != null ? l9dVar.e : 0;
    }

    @Override // tub
    public final long b(jd8 jd8Var) {
        if ((jd8Var.a[0] & 1) == 1) {
            return -1L;
        }
        zjd zjdVar = this.n;
        zjdVar.getClass();
        byte b = jd8Var.a[0];
        l9d l9dVar = (l9d) zjdVar.b;
        q06[] q06VarArr = (q06[]) zjdVar.e;
        int i = q06VarArr[(b >> 1) & (v18.d4 >>> (8 - cpf.a(q06VarArr.length - 1)))].b ? l9dVar.f : l9dVar.e;
        long j = this.p ? (this.o + i) / 4 : 0;
        byte[] bArr = jd8Var.a;
        int length = bArr.length;
        int i2 = jd8Var.c + 4;
        if (length < i2) {
            byte[] copyOf = Arrays.copyOf(bArr, i2);
            jd8Var.L(copyOf.length, copyOf);
        } else {
            jd8Var.M(i2);
        }
        byte[] bArr2 = jd8Var.a;
        int i3 = jd8Var.c;
        bArr2[i3 - 4] = (byte) (j & 255);
        bArr2[i3 - 3] = (byte) ((j >>> 8) & 255);
        bArr2[i3 - 2] = (byte) ((j >>> 16) & 255);
        bArr2[i3 - 1] = (byte) ((j >>> 24) & 255);
        this.p = true;
        this.o = i;
        return j;
    }

    @Override // tub
    public final boolean c(jd8 jd8Var, long j, iga igaVar) {
        zjd zjdVar;
        int i;
        long j2;
        if (this.n != null) {
            ((ew4) igaVar.b).getClass();
            return false;
        }
        l9d l9dVar = this.q;
        int i2 = 4;
        if (l9dVar == null) {
            cpf.c(1, jd8Var, false);
            jd8Var.s();
            int A = jd8Var.A();
            int s = jd8Var.s();
            int o = jd8Var.o();
            int i3 = o <= 0 ? -1 : o;
            int o2 = jd8Var.o();
            int i4 = o2 <= 0 ? -1 : o2;
            jd8Var.o();
            int A2 = jd8Var.A();
            int pow = (int) Math.pow(2.0d, A2 & 15);
            int pow2 = (int) Math.pow(2.0d, (A2 & 240) >> 4);
            jd8Var.A();
            this.q = new l9d(A, s, i3, i4, pow, pow2, Arrays.copyOf(jd8Var.a, jd8Var.c));
        } else {
            it8 it8Var = this.r;
            if (it8Var == null) {
                this.r = cpf.b(jd8Var, true, true);
            } else {
                int i5 = jd8Var.c;
                byte[] bArr = new byte[i5];
                System.arraycopy(jd8Var.a, 0, bArr, 0, i5);
                short s2 = l9dVar.a;
                int i6 = 5;
                cpf.c(5, jd8Var, false);
                int A3 = jd8Var.A() + 1;
                eg1 eg1Var = new eg1(jd8Var.a);
                int i7 = 3;
                eg1Var.n(jd8Var.b << 3);
                int i8 = 0;
                while (true) {
                    int i9 = 2;
                    int i10 = i7;
                    int i11 = 16;
                    if (i8 >= A3) {
                        int i12 = 6;
                        int f = eg1Var.f(6) + 1;
                        for (int i13 = 0; i13 < f; i13++) {
                            if (eg1Var.f(16) != 0) {
                                throw md8.a("placeholder of time domain transforms not zeroed out", null);
                            }
                        }
                        int i14 = 1;
                        int f2 = eg1Var.f(6) + 1;
                        int i15 = 0;
                        while (i15 < f2) {
                            int f3 = eg1Var.f(i11);
                            if (f3 == 0) {
                                int i16 = 8;
                                eg1Var.n(8);
                                eg1Var.n(16);
                                eg1Var.n(16);
                                eg1Var.n(6);
                                eg1Var.n(8);
                                int f4 = eg1Var.f(4) + 1;
                                int i17 = 0;
                                while (i17 < f4) {
                                    eg1Var.n(i16);
                                    i17++;
                                    i16 = 8;
                                }
                            } else {
                                if (f3 != i14) {
                                    throw md8.a("floor type greater than 1 not decodable: " + f3, null);
                                }
                                int f5 = eg1Var.f(5);
                                int[] iArr = new int[f5];
                                int i18 = -1;
                                for (int i19 = 0; i19 < f5; i19++) {
                                    int f6 = eg1Var.f(4);
                                    iArr[i19] = f6;
                                    if (f6 > i18) {
                                        i18 = f6;
                                    }
                                }
                                int i20 = i18 + 1;
                                int[] iArr2 = new int[i20];
                                int i21 = 0;
                                while (i21 < i20) {
                                    iArr2[i21] = eg1Var.f(i10) + 1;
                                    int f7 = eg1Var.f(i9);
                                    if (f7 > 0) {
                                        eg1Var.n(8);
                                    }
                                    int i22 = i20;
                                    int i23 = 0;
                                    for (int i24 = 1; i23 < (i24 << f7); i24 = 1) {
                                        eg1Var.n(8);
                                        i23++;
                                    }
                                    i21++;
                                    i20 = i22;
                                    i10 = 3;
                                    i9 = 2;
                                }
                                eg1Var.n(i9);
                                int f8 = eg1Var.f(4);
                                int i25 = 0;
                                int i26 = 0;
                                for (int i27 = 0; i27 < f5; i27++) {
                                    i25 += iArr2[iArr[i27]];
                                    while (i26 < i25) {
                                        eg1Var.n(f8);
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
                        int f9 = eg1Var.f(i28) + 1;
                        int i29 = 0;
                        while (i29 < f9) {
                            if (eg1Var.f(16) > 2) {
                                throw md8.a("residueType greater than 2 is not decodable", null);
                            }
                            eg1Var.n(24);
                            eg1Var.n(24);
                            eg1Var.n(24);
                            int f10 = eg1Var.f(i28) + 1;
                            eg1Var.n(8);
                            int[] iArr3 = new int[f10];
                            for (int i30 = 0; i30 < f10; i30++) {
                                iArr3[i30] = ((eg1Var.e() ? eg1Var.f(5) : 0) << 3) + eg1Var.f(3);
                            }
                            for (int i31 = 0; i31 < f10; i31++) {
                                for (int i32 = 0; i32 < 8; i32++) {
                                    if ((iArr3[i31] & (1 << i32)) != 0) {
                                        eg1Var.n(8);
                                    }
                                }
                            }
                            i29++;
                            i28 = 6;
                        }
                        int f11 = eg1Var.f(i28) + 1;
                        for (int i33 = 0; i33 < f11; i33++) {
                            int f12 = eg1Var.f(16);
                            if (f12 != 0) {
                                v0e.d("VorbisUtil", "mapping type other than 0 not supported: " + f12);
                            } else {
                                int f13 = eg1Var.e() ? eg1Var.f(4) + 1 : 1;
                                if (eg1Var.e()) {
                                    int f14 = eg1Var.f(8) + 1;
                                    for (int i34 = 0; i34 < f14; i34++) {
                                        int i35 = s2 - 1;
                                        eg1Var.n(cpf.a(i35));
                                        eg1Var.n(cpf.a(i35));
                                    }
                                }
                                if (eg1Var.f(2) != 0) {
                                    throw md8.a("to reserved bits must be zero after mapping coupling steps", null);
                                }
                                if (f13 > 1) {
                                    for (int i36 = 0; i36 < s2; i36++) {
                                        eg1Var.n(4);
                                    }
                                }
                                for (int i37 = 0; i37 < f13; i37++) {
                                    eg1Var.n(8);
                                    eg1Var.n(8);
                                    eg1Var.n(8);
                                }
                            }
                        }
                        int f15 = eg1Var.f(6) + 1;
                        q06[] q06VarArr = new q06[f15];
                        for (int i38 = 0; i38 < f15; i38++) {
                            boolean e = eg1Var.e();
                            eg1Var.f(16);
                            eg1Var.f(16);
                            eg1Var.f(8);
                            q06VarArr[i38] = new q06((byte) 4, e);
                        }
                        if (!eg1Var.e()) {
                            throw md8.a("framing bit after modes not set as expected", null);
                        }
                        zjdVar = new zjd(l9dVar, it8Var, bArr, q06VarArr, (byte) 19);
                    } else {
                        if (eg1Var.f(24) != 5653314) {
                            throw md8.a("expected code book to start with [0x56, 0x43, 0x42] at " + ((eg1Var.d << 3) + eg1Var.e), null);
                        }
                        int f16 = eg1Var.f(16);
                        int f17 = eg1Var.f(24);
                        if (eg1Var.e()) {
                            eg1Var.n(i6);
                            for (int i39 = 0; i39 < f17; i39 += eg1Var.f(cpf.a(f17 - i39))) {
                            }
                        } else {
                            boolean e2 = eg1Var.e();
                            for (int i40 = 0; i40 < f17; i40++) {
                                if (!e2) {
                                    eg1Var.n(i6);
                                } else if (eg1Var.e()) {
                                    eg1Var.n(i6);
                                }
                            }
                        }
                        int f18 = eg1Var.f(i2);
                        if (f18 > 2) {
                            throw md8.a("lookup type greater than 2 not decodable: " + f18, null);
                        }
                        if (f18 == 1 || f18 == 2) {
                            eg1Var.n(32);
                            eg1Var.n(32);
                            int f19 = eg1Var.f(i2) + 1;
                            eg1Var.n(1);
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
                            eg1Var.n((int) (j2 * f19));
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
        zjdVar = null;
        this.n = zjdVar;
        if (zjdVar == null) {
            return true;
        }
        l9d l9dVar2 = (l9d) zjdVar.b;
        ArrayList arrayList = new ArrayList();
        arrayList.add(l9dVar2.g);
        arrayList.add((byte[]) zjdVar.d);
        es7 a = m9d.a(uz5.r((String[]) ((it8) zjdVar.c).b));
        dw4 dw4Var = new dw4();
        dw4Var.r = ns7.n("audio/ogg");
        dw4Var.s = ns7.n("audio/vorbis");
        dw4Var.i = l9dVar2.d;
        dw4Var.j = l9dVar2.c;
        dw4Var.M = l9dVar2.a;
        dw4Var.O = l9dVar2.b;
        dw4Var.v = arrayList;
        dw4Var.l = a;
        igaVar.b = new ew4(dw4Var);
        return true;
    }

    @Override // tub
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
