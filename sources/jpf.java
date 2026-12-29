// default package

import java.util.ArrayList;
import java.util.Arrays;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class jpf extends umb {
    public zzf n;
    public int o;
    public boolean p;
    public lpf q;
    public kpf r;

    @Override // umb
    public final void a(long j) {
        this.g = j;
        this.p = j != 0;
        lpf lpfVar = this.q;
        this.o = lpfVar != null ? lpfVar.e : 0;
    }

    @Override // umb
    public final long b(r88 r88Var) {
        if ((r88Var.a[0] & 1) == 1) {
            return -1L;
        }
        zzf zzfVar = this.n;
        zzfVar.getClass();
        byte b = r88Var.a[0];
        lpf lpfVar = (lpf) zzfVar.b;
        bw5[] bw5VarArr = (bw5[]) zzfVar.e;
        int i = bw5VarArr[(b >> 1) & (ex7.d4 >>> (8 - b6i.a(bw5VarArr.length - 1)))].b ? lpfVar.f : lpfVar.e;
        long j = this.p ? (this.o + i) / 4 : 0;
        byte[] bArr = r88Var.a;
        int length = bArr.length;
        int i2 = r88Var.c + 4;
        if (length < i2) {
            byte[] copyOf = Arrays.copyOf(bArr, i2);
            r88Var.L(copyOf.length, copyOf);
        } else {
            r88Var.M(i2);
        }
        byte[] bArr2 = r88Var.a;
        int i3 = r88Var.c;
        bArr2[i3 - 4] = (byte) (j & 255);
        bArr2[i3 - 3] = (byte) ((j >>> 8) & 255);
        bArr2[i3 - 2] = (byte) ((j >>> 16) & 255);
        bArr2[i3 - 1] = (byte) ((j >>> 24) & 255);
        this.p = true;
        this.o = i;
        return j;
    }

    @Override // umb
    public final boolean c(r88 r88Var, long j, ul9 ul9Var) {
        zzf zzfVar;
        if (this.n != null) {
            ((et4) ul9Var.b).getClass();
            return false;
        }
        lpf lpfVar = this.q;
        int i = 4;
        if (lpfVar == null) {
            b6i.c(1, r88Var, false);
            r88Var.s();
            int A = r88Var.A();
            int s = r88Var.s();
            int o = r88Var.o();
            int i2 = o <= 0 ? -1 : o;
            int o2 = r88Var.o();
            int i3 = o2 <= 0 ? -1 : o2;
            r88Var.o();
            int A2 = r88Var.A();
            int pow = (int) Math.pow(2.0d, A2 & 15);
            int pow2 = (int) Math.pow(2.0d, (A2 & 240) >> 4);
            r88Var.A();
            this.q = new lpf(A, s, i2, i3, pow, pow2, Arrays.copyOf(r88Var.a, r88Var.c));
        } else {
            kpf kpfVar = this.r;
            if (kpfVar == null) {
                this.r = b6i.b(r88Var, true, true);
            } else {
                int i4 = r88Var.c;
                byte[] bArr = new byte[i4];
                System.arraycopy(r88Var.a, 0, bArr, 0, i4);
                short s2 = lpfVar.a;
                int i5 = 5;
                b6i.c(5, r88Var, false);
                int A3 = r88Var.A() + 1;
                pf1 pf1Var = new pf1(r88Var.a);
                int i6 = 3;
                pf1Var.n(r88Var.b << 3);
                int i7 = 0;
                while (true) {
                    int i8 = 2;
                    int i9 = i6;
                    int i10 = 16;
                    if (i7 >= A3) {
                        int i11 = 6;
                        int f = pf1Var.f(6) + 1;
                        for (int i12 = 0; i12 < f; i12++) {
                            if (pf1Var.f(16) != 0) {
                                throw u88.a("placeholder of time domain transforms not zeroed out", null);
                            }
                        }
                        int i13 = 1;
                        int f2 = pf1Var.f(6) + 1;
                        int i14 = 0;
                        while (i14 < f2) {
                            int f3 = pf1Var.f(i10);
                            if (f3 == 0) {
                                int i15 = 8;
                                pf1Var.n(8);
                                pf1Var.n(16);
                                pf1Var.n(16);
                                pf1Var.n(6);
                                pf1Var.n(8);
                                int f4 = pf1Var.f(4) + 1;
                                int i16 = 0;
                                while (i16 < f4) {
                                    pf1Var.n(i15);
                                    i16++;
                                    i15 = 8;
                                }
                            } else {
                                if (f3 != i13) {
                                    throw u88.a("floor type greater than 1 not decodable: " + f3, null);
                                }
                                int f5 = pf1Var.f(5);
                                int[] iArr = new int[f5];
                                int i17 = -1;
                                for (int i18 = 0; i18 < f5; i18++) {
                                    int f6 = pf1Var.f(4);
                                    iArr[i18] = f6;
                                    if (f6 > i17) {
                                        i17 = f6;
                                    }
                                }
                                int i19 = i17 + 1;
                                int[] iArr2 = new int[i19];
                                int i20 = 0;
                                while (i20 < i19) {
                                    iArr2[i20] = pf1Var.f(i9) + 1;
                                    int f7 = pf1Var.f(i8);
                                    if (f7 > 0) {
                                        pf1Var.n(8);
                                    }
                                    int i21 = i19;
                                    int i22 = 0;
                                    for (int i23 = 1; i22 < (i23 << f7); i23 = 1) {
                                        pf1Var.n(8);
                                        i22++;
                                    }
                                    i20++;
                                    i19 = i21;
                                    i9 = 3;
                                    i8 = 2;
                                }
                                pf1Var.n(i8);
                                int f8 = pf1Var.f(4);
                                int i24 = 0;
                                int i25 = 0;
                                for (int i26 = 0; i26 < f5; i26++) {
                                    i24 += iArr2[iArr[i26]];
                                    while (i25 < i24) {
                                        pf1Var.n(f8);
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
                        int f9 = pf1Var.f(i27) + 1;
                        int i28 = 0;
                        while (i28 < f9) {
                            if (pf1Var.f(16) > 2) {
                                throw u88.a("residueType greater than 2 is not decodable", null);
                            }
                            pf1Var.n(24);
                            pf1Var.n(24);
                            pf1Var.n(24);
                            int f10 = pf1Var.f(i27) + 1;
                            pf1Var.n(8);
                            int[] iArr3 = new int[f10];
                            for (int i29 = 0; i29 < f10; i29++) {
                                iArr3[i29] = ((pf1Var.e() ? pf1Var.f(5) : 0) << 3) + pf1Var.f(3);
                            }
                            for (int i30 = 0; i30 < f10; i30++) {
                                for (int i31 = 0; i31 < 8; i31++) {
                                    if ((iArr3[i30] & (1 << i31)) != 0) {
                                        pf1Var.n(8);
                                    }
                                }
                            }
                            i28++;
                            i27 = 6;
                        }
                        int f11 = pf1Var.f(i27) + 1;
                        for (int i32 = 0; i32 < f11; i32++) {
                            int f12 = pf1Var.f(16);
                            if (f12 != 0) {
                                tgg.d("VorbisUtil", "mapping type other than 0 not supported: " + f12);
                            } else {
                                int f13 = pf1Var.e() ? pf1Var.f(4) + 1 : 1;
                                if (pf1Var.e()) {
                                    int f14 = pf1Var.f(8) + 1;
                                    for (int i33 = 0; i33 < f14; i33++) {
                                        int i34 = s2 - 1;
                                        pf1Var.n(b6i.a(i34));
                                        pf1Var.n(b6i.a(i34));
                                    }
                                }
                                if (pf1Var.f(2) != 0) {
                                    throw u88.a("to reserved bits must be zero after mapping coupling steps", null);
                                }
                                if (f13 > 1) {
                                    for (int i35 = 0; i35 < s2; i35++) {
                                        pf1Var.n(4);
                                    }
                                }
                                for (int i36 = 0; i36 < f13; i36++) {
                                    pf1Var.n(8);
                                    pf1Var.n(8);
                                    pf1Var.n(8);
                                }
                            }
                        }
                        int f15 = pf1Var.f(6) + 1;
                        bw5[] bw5VarArr = new bw5[f15];
                        for (int i37 = 0; i37 < f15; i37++) {
                            boolean e = pf1Var.e();
                            pf1Var.f(16);
                            pf1Var.f(16);
                            pf1Var.f(8);
                            bw5VarArr[i37] = new bw5((byte) 4, e);
                        }
                        if (!pf1Var.e()) {
                            throw u88.a("framing bit after modes not set as expected", null);
                        }
                        zzfVar = new zzf(lpfVar, kpfVar, bArr, bw5VarArr, false, (byte) 21);
                    } else {
                        if (pf1Var.f(24) != 5653314) {
                            throw u88.a("expected code book to start with [0x56, 0x43, 0x42] at " + ((pf1Var.d << 3) + pf1Var.e), null);
                        }
                        int f16 = pf1Var.f(16);
                        int f17 = pf1Var.f(24);
                        if (pf1Var.e()) {
                            pf1Var.n(i5);
                            for (int i38 = 0; i38 < f17; i38 += pf1Var.f(b6i.a(f17 - i38))) {
                            }
                        } else {
                            boolean e2 = pf1Var.e();
                            for (int i39 = 0; i39 < f17; i39++) {
                                if (!e2) {
                                    pf1Var.n(i5);
                                } else if (pf1Var.e()) {
                                    pf1Var.n(i5);
                                }
                            }
                        }
                        int f18 = pf1Var.f(i);
                        if (f18 > 2) {
                            throw u88.a("lookup type greater than 2 not decodable: " + f18, null);
                        }
                        if (f18 == 1 || f18 == 2) {
                            pf1Var.n(32);
                            pf1Var.n(32);
                            int f19 = pf1Var.f(i) + 1;
                            pf1Var.n(1);
                            pf1Var.n((int) ((f18 == 1 ? f16 != 0 ? (long) Math.floor(Math.pow(f17, 1.0d / f16)) : 0L : f17 * f16) * f19));
                        }
                        i7++;
                        i6 = i9;
                        i = 4;
                        i5 = 5;
                    }
                }
            }
        }
        zzfVar = null;
        this.n = zzfVar;
        if (zzfVar == null) {
            return true;
        }
        lpf lpfVar2 = (lpf) zzfVar.b;
        ArrayList arrayList = new ArrayList();
        arrayList.add(lpfVar2.g);
        arrayList.add((byte[]) zzfVar.d);
        on7 a = mpf.a(fv5.r(((kpf) zzfVar.c).a));
        dt4 dt4Var = new dt4();
        dt4Var.r = xn7.n("audio/ogg");
        dt4Var.s = xn7.n("audio/vorbis");
        dt4Var.i = lpfVar2.d;
        dt4Var.j = lpfVar2.c;
        dt4Var.M = lpfVar2.a;
        dt4Var.O = lpfVar2.b;
        dt4Var.v = arrayList;
        dt4Var.l = a;
        ul9Var.b = new et4(dt4Var);
        return true;
    }

    @Override // umb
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
