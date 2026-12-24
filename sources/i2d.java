// default package

import java.util.ArrayList;
import java.util.Arrays;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public final class i2d extends apb {
    public xcd n;
    public int o;
    public boolean p;
    public j2d q;
    public k59 r;

    @Override // apb
    public final void a(long j) {
        this.g = j;
        this.p = j != 0;
        j2d j2dVar = this.q;
        this.o = j2dVar != null ? j2dVar.e : 0;
    }

    @Override // apb
    public final long b(m88 m88Var) {
        if ((m88Var.a[0] & 1) == 1) {
            return -1L;
        }
        xcd xcdVar = this.n;
        xcdVar.getClass();
        byte b = m88Var.a[0];
        j2d j2dVar = (j2d) xcdVar.a;
        fw5[] fw5VarArr = (fw5[]) xcdVar.d;
        int i = fw5VarArr[(b >> 1) & (xw7.d4 >>> (8 - nhf.a(fw5VarArr.length - 1)))].b ? j2dVar.f : j2dVar.e;
        long j = this.p ? (this.o + i) / 4 : 0;
        byte[] bArr = m88Var.a;
        int length = bArr.length;
        int i2 = m88Var.c + 4;
        if (length < i2) {
            byte[] copyOf = Arrays.copyOf(bArr, i2);
            m88Var.L(copyOf.length, copyOf);
        } else {
            m88Var.M(i2);
        }
        byte[] bArr2 = m88Var.a;
        int i3 = m88Var.c;
        bArr2[i3 - 4] = (byte) (j & 255);
        bArr2[i3 - 3] = (byte) ((j >>> 8) & 255);
        bArr2[i3 - 2] = (byte) ((j >>> 16) & 255);
        bArr2[i3 - 1] = (byte) ((j >>> 24) & 255);
        this.p = true;
        this.o = i;
        return j;
    }

    @Override // apb
    public final boolean c(m88 m88Var, long j, zob zobVar) {
        xcd xcdVar;
        if (this.n != null) {
            ((is4) zobVar.b).getClass();
            return false;
        }
        j2d j2dVar = this.q;
        int i = 4;
        if (j2dVar == null) {
            nhf.c(1, m88Var, false);
            m88Var.s();
            int A = m88Var.A();
            int s = m88Var.s();
            int o = m88Var.o();
            int i2 = o <= 0 ? -1 : o;
            int o2 = m88Var.o();
            int i3 = o2 <= 0 ? -1 : o2;
            m88Var.o();
            int A2 = m88Var.A();
            int pow = (int) Math.pow(2.0d, A2 & 15);
            int pow2 = (int) Math.pow(2.0d, (A2 & xw7.P3) >> 4);
            m88Var.A();
            this.q = new j2d(A, s, i2, i3, pow, pow2, Arrays.copyOf(m88Var.a, m88Var.c));
        } else {
            k59 k59Var = this.r;
            if (k59Var == null) {
                this.r = nhf.b(m88Var, true, true);
            } else {
                int i4 = m88Var.c;
                byte[] bArr = new byte[i4];
                System.arraycopy(m88Var.a, 0, bArr, 0, i4);
                short s2 = j2dVar.a;
                int i5 = 5;
                nhf.c(5, m88Var, false);
                int A3 = m88Var.A() + 1;
                jf1 jf1Var = new jf1(m88Var.a);
                int i6 = 3;
                jf1Var.n(m88Var.b << 3);
                int i7 = 0;
                while (true) {
                    int i8 = 2;
                    int i9 = 16;
                    int i10 = i6;
                    if (i7 >= A3) {
                        int i11 = 6;
                        int f = jf1Var.f(6) + 1;
                        for (int i12 = 0; i12 < f; i12++) {
                            if (jf1Var.f(16) != 0) {
                                throw p88.a("placeholder of time domain transforms not zeroed out", null);
                            }
                        }
                        int i13 = 1;
                        int f2 = jf1Var.f(6) + 1;
                        int i14 = 0;
                        while (i14 < f2) {
                            int f3 = jf1Var.f(i9);
                            if (f3 == 0) {
                                int i15 = 8;
                                jf1Var.n(8);
                                jf1Var.n(16);
                                jf1Var.n(16);
                                jf1Var.n(6);
                                jf1Var.n(8);
                                int f4 = jf1Var.f(4) + 1;
                                int i16 = 0;
                                while (i16 < f4) {
                                    jf1Var.n(i15);
                                    i16++;
                                    i15 = 8;
                                }
                            } else {
                                if (f3 != i13) {
                                    throw p88.a("floor type greater than 1 not decodable: " + f3, null);
                                }
                                int f5 = jf1Var.f(i5);
                                int[] iArr = new int[f5];
                                int i17 = -1;
                                for (int i18 = 0; i18 < f5; i18++) {
                                    int f6 = jf1Var.f(i);
                                    iArr[i18] = f6;
                                    if (f6 > i17) {
                                        i17 = f6;
                                    }
                                }
                                int i19 = i17 + 1;
                                int[] iArr2 = new int[i19];
                                int i20 = 0;
                                while (i20 < i19) {
                                    iArr2[i20] = jf1Var.f(i10) + 1;
                                    int f7 = jf1Var.f(i8);
                                    if (f7 > 0) {
                                        jf1Var.n(8);
                                    }
                                    int i21 = 0;
                                    for (int i22 = 1; i21 < (i22 << f7); i22 = 1) {
                                        jf1Var.n(8);
                                        i21++;
                                    }
                                    i20++;
                                    i10 = 3;
                                    i8 = 2;
                                }
                                jf1Var.n(i8);
                                int f8 = jf1Var.f(4);
                                int i23 = 0;
                                int i24 = 0;
                                for (int i25 = 0; i25 < f5; i25++) {
                                    i23 += iArr2[iArr[i25]];
                                    while (i24 < i23) {
                                        jf1Var.n(f8);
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
                        int f9 = jf1Var.f(i11) + 1;
                        int i26 = 0;
                        while (i26 < f9) {
                            if (jf1Var.f(16) > 2) {
                                throw p88.a("residueType greater than 2 is not decodable", null);
                            }
                            jf1Var.n(24);
                            jf1Var.n(24);
                            jf1Var.n(24);
                            int f10 = jf1Var.f(i11) + 1;
                            jf1Var.n(8);
                            int[] iArr3 = new int[f10];
                            for (int i27 = 0; i27 < f10; i27++) {
                                iArr3[i27] = ((jf1Var.e() ? jf1Var.f(5) : 0) << 3) + jf1Var.f(3);
                            }
                            for (int i28 = 0; i28 < f10; i28++) {
                                for (int i29 = 0; i29 < 8; i29++) {
                                    if ((iArr3[i28] & (1 << i29)) != 0) {
                                        jf1Var.n(8);
                                    }
                                }
                            }
                            i26++;
                            i11 = 6;
                        }
                        int f11 = jf1Var.f(i11) + 1;
                        for (int i30 = 0; i30 < f11; i30++) {
                            int f12 = jf1Var.f(16);
                            if (f12 != 0) {
                                rtd.c("VorbisUtil", "mapping type other than 0 not supported: " + f12);
                            } else {
                                int f13 = jf1Var.e() ? jf1Var.f(4) + 1 : 1;
                                if (jf1Var.e()) {
                                    int f14 = jf1Var.f(8) + 1;
                                    for (int i31 = 0; i31 < f14; i31++) {
                                        int i32 = s2 - 1;
                                        jf1Var.n(nhf.a(i32));
                                        jf1Var.n(nhf.a(i32));
                                    }
                                }
                                if (jf1Var.f(2) != 0) {
                                    throw p88.a("to reserved bits must be zero after mapping coupling steps", null);
                                }
                                if (f13 > 1) {
                                    for (int i33 = 0; i33 < s2; i33++) {
                                        jf1Var.n(4);
                                    }
                                }
                                for (int i34 = 0; i34 < f13; i34++) {
                                    jf1Var.n(8);
                                    jf1Var.n(8);
                                    jf1Var.n(8);
                                }
                            }
                        }
                        int f15 = jf1Var.f(6) + 1;
                        fw5[] fw5VarArr = new fw5[f15];
                        for (int i35 = 0; i35 < f15; i35++) {
                            boolean e = jf1Var.e();
                            jf1Var.f(16);
                            jf1Var.f(16);
                            jf1Var.f(8);
                            fw5VarArr[i35] = new fw5((byte) 4, e);
                        }
                        if (!jf1Var.e()) {
                            throw p88.a("framing bit after modes not set as expected", null);
                        }
                        xcdVar = new xcd(j2dVar, k59Var, bArr, fw5VarArr);
                    } else {
                        if (jf1Var.f(24) != 5653314) {
                            throw p88.a("expected code book to start with [0x56, 0x43, 0x42] at " + ((jf1Var.d << 3) + jf1Var.e), null);
                        }
                        int f16 = jf1Var.f(16);
                        int f17 = jf1Var.f(24);
                        if (jf1Var.e()) {
                            jf1Var.n(5);
                            for (int i36 = 0; i36 < f17; i36 += jf1Var.f(nhf.a(f17 - i36))) {
                            }
                        } else {
                            boolean e2 = jf1Var.e();
                            for (int i37 = 0; i37 < f17; i37++) {
                                if (!e2) {
                                    jf1Var.n(5);
                                } else if (jf1Var.e()) {
                                    jf1Var.n(5);
                                }
                            }
                        }
                        int f18 = jf1Var.f(4);
                        if (f18 > 2) {
                            throw p88.a("lookup type greater than 2 not decodable: " + f18, null);
                        }
                        if (f18 == 1 || f18 == 2) {
                            jf1Var.n(32);
                            jf1Var.n(32);
                            int f19 = jf1Var.f(4) + 1;
                            jf1Var.n(1);
                            jf1Var.n((int) ((f18 == 1 ? f16 != 0 ? (long) Math.floor(Math.pow(f17, 1.0d / f16)) : 0L : f16 * f17) * f19));
                        }
                        i7++;
                        i6 = i10;
                    }
                }
            }
        }
        xcdVar = null;
        this.n = xcdVar;
        if (xcdVar == null) {
            return true;
        }
        j2d j2dVar2 = (j2d) xcdVar.a;
        ArrayList arrayList = new ArrayList();
        arrayList.add(j2dVar2.g);
        arrayList.add((byte[]) xcdVar.c);
        pn7 a = k2d.a(lv5.r((String[]) ((k59) xcdVar.b).b));
        hs4 hs4Var = new hs4();
        hs4Var.r = yn7.n("audio/ogg");
        hs4Var.s = yn7.n("audio/vorbis");
        hs4Var.i = j2dVar2.d;
        hs4Var.j = j2dVar2.c;
        hs4Var.M = j2dVar2.a;
        hs4Var.O = j2dVar2.b;
        hs4Var.v = arrayList;
        hs4Var.l = a;
        zobVar.b = new is4(hs4Var);
        return true;
    }

    @Override // apb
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
