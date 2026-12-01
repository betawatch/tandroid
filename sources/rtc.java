// default package

import java.util.ArrayList;
import java.util.Arrays;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class rtc extends xhb {
    public rda n;
    public int o;
    public boolean p;
    public stc q;
    public ac9 r;

    @Override // xhb
    public final void a(long j) {
        this.g = j;
        this.p = j != 0;
        stc stcVar = this.q;
        this.o = stcVar != null ? stcVar.e : 0;
    }

    @Override // xhb
    public final long b(m28 m28Var) {
        if ((m28Var.a[0] & 1) == 1) {
            return -1L;
        }
        rda rdaVar = this.n;
        rdaVar.getClass();
        byte b = m28Var.a[0];
        stc stcVar = (stc) rdaVar.a;
        js5[] js5VarArr = (js5[]) rdaVar.d;
        int i = js5VarArr[(b >> 1) & (nr7.d4 >>> (8 - o8f.a(js5VarArr.length - 1)))].b ? stcVar.f : stcVar.e;
        long j = this.p ? (this.o + i) / 4 : 0;
        byte[] bArr = m28Var.a;
        int length = bArr.length;
        int i2 = m28Var.c + 4;
        if (length < i2) {
            byte[] copyOf = Arrays.copyOf(bArr, i2);
            m28Var.L(copyOf.length, copyOf);
        } else {
            m28Var.M(i2);
        }
        byte[] bArr2 = m28Var.a;
        int i3 = m28Var.c;
        bArr2[i3 - 4] = (byte) (j & 255);
        bArr2[i3 - 3] = (byte) ((j >>> 8) & 255);
        bArr2[i3 - 2] = (byte) ((j >>> 16) & 255);
        bArr2[i3 - 1] = (byte) ((j >>> 24) & 255);
        this.p = true;
        this.o = i;
        return j;
    }

    @Override // xhb
    public final boolean c(m28 m28Var, long j, whb whbVar) {
        rda rdaVar;
        if (this.n != null) {
            ((kq4) whbVar.b).getClass();
            return false;
        }
        stc stcVar = this.q;
        int i = 4;
        if (stcVar == null) {
            o8f.c(1, m28Var, false);
            m28Var.s();
            int A = m28Var.A();
            int s = m28Var.s();
            int o = m28Var.o();
            int i2 = o <= 0 ? -1 : o;
            int o2 = m28Var.o();
            int i3 = o2 <= 0 ? -1 : o2;
            m28Var.o();
            int A2 = m28Var.A();
            int pow = (int) Math.pow(2.0d, A2 & 15);
            int pow2 = (int) Math.pow(2.0d, (A2 & nr7.O3) >> 4);
            m28Var.A();
            this.q = new stc(A, s, i2, i3, pow, pow2, Arrays.copyOf(m28Var.a, m28Var.c));
        } else {
            ac9 ac9Var = this.r;
            if (ac9Var == null) {
                this.r = o8f.b(m28Var, true, true);
            } else {
                int i4 = m28Var.c;
                byte[] bArr = new byte[i4];
                System.arraycopy(m28Var.a, 0, bArr, 0, i4);
                short s2 = stcVar.a;
                int i5 = 5;
                o8f.c(5, m28Var, false);
                int A3 = m28Var.A() + 1;
                ne1 ne1Var = new ne1(m28Var.a);
                int i6 = 3;
                ne1Var.n(m28Var.b << 3);
                int i7 = 0;
                while (true) {
                    int i8 = 2;
                    int i9 = 16;
                    int i10 = i6;
                    if (i7 >= A3) {
                        int i11 = 6;
                        int f = ne1Var.f(6) + 1;
                        for (int i12 = 0; i12 < f; i12++) {
                            if (ne1Var.f(16) != 0) {
                                throw p28.a("placeholder of time domain transforms not zeroed out", null);
                            }
                        }
                        int i13 = 1;
                        int f2 = ne1Var.f(6) + 1;
                        int i14 = 0;
                        while (i14 < f2) {
                            int f3 = ne1Var.f(i9);
                            if (f3 == 0) {
                                int i15 = 8;
                                ne1Var.n(8);
                                ne1Var.n(16);
                                ne1Var.n(16);
                                ne1Var.n(6);
                                ne1Var.n(8);
                                int f4 = ne1Var.f(4) + 1;
                                int i16 = 0;
                                while (i16 < f4) {
                                    ne1Var.n(i15);
                                    i16++;
                                    i15 = 8;
                                }
                            } else {
                                if (f3 != i13) {
                                    throw p28.a("floor type greater than 1 not decodable: " + f3, null);
                                }
                                int f5 = ne1Var.f(i5);
                                int[] iArr = new int[f5];
                                int i17 = -1;
                                for (int i18 = 0; i18 < f5; i18++) {
                                    int f6 = ne1Var.f(i);
                                    iArr[i18] = f6;
                                    if (f6 > i17) {
                                        i17 = f6;
                                    }
                                }
                                int i19 = i17 + 1;
                                int[] iArr2 = new int[i19];
                                int i20 = 0;
                                while (i20 < i19) {
                                    iArr2[i20] = ne1Var.f(i10) + 1;
                                    int f7 = ne1Var.f(i8);
                                    if (f7 > 0) {
                                        ne1Var.n(8);
                                    }
                                    int i21 = 0;
                                    for (int i22 = 1; i21 < (i22 << f7); i22 = 1) {
                                        ne1Var.n(8);
                                        i21++;
                                    }
                                    i20++;
                                    i10 = 3;
                                    i8 = 2;
                                }
                                ne1Var.n(i8);
                                int f8 = ne1Var.f(4);
                                int i23 = 0;
                                int i24 = 0;
                                for (int i25 = 0; i25 < f5; i25++) {
                                    i23 += iArr2[iArr[i25]];
                                    while (i24 < i23) {
                                        ne1Var.n(f8);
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
                        int f9 = ne1Var.f(i11) + 1;
                        int i26 = 0;
                        while (i26 < f9) {
                            if (ne1Var.f(16) > 2) {
                                throw p28.a("residueType greater than 2 is not decodable", null);
                            }
                            ne1Var.n(24);
                            ne1Var.n(24);
                            ne1Var.n(24);
                            int f10 = ne1Var.f(i11) + 1;
                            ne1Var.n(8);
                            int[] iArr3 = new int[f10];
                            for (int i27 = 0; i27 < f10; i27++) {
                                iArr3[i27] = ((ne1Var.e() ? ne1Var.f(5) : 0) << 3) + ne1Var.f(3);
                            }
                            for (int i28 = 0; i28 < f10; i28++) {
                                for (int i29 = 0; i29 < 8; i29++) {
                                    if ((iArr3[i28] & (1 << i29)) != 0) {
                                        ne1Var.n(8);
                                    }
                                }
                            }
                            i26++;
                            i11 = 6;
                        }
                        int f11 = ne1Var.f(i11) + 1;
                        for (int i30 = 0; i30 < f11; i30++) {
                            int f12 = ne1Var.f(16);
                            if (f12 != 0) {
                                ald.c("VorbisUtil", "mapping type other than 0 not supported: " + f12);
                            } else {
                                int f13 = ne1Var.e() ? ne1Var.f(4) + 1 : 1;
                                if (ne1Var.e()) {
                                    int f14 = ne1Var.f(8) + 1;
                                    for (int i31 = 0; i31 < f14; i31++) {
                                        int i32 = s2 - 1;
                                        ne1Var.n(o8f.a(i32));
                                        ne1Var.n(o8f.a(i32));
                                    }
                                }
                                if (ne1Var.f(2) != 0) {
                                    throw p28.a("to reserved bits must be zero after mapping coupling steps", null);
                                }
                                if (f13 > 1) {
                                    for (int i33 = 0; i33 < s2; i33++) {
                                        ne1Var.n(4);
                                    }
                                }
                                for (int i34 = 0; i34 < f13; i34++) {
                                    ne1Var.n(8);
                                    ne1Var.n(8);
                                    ne1Var.n(8);
                                }
                            }
                        }
                        int f15 = ne1Var.f(6) + 1;
                        js5[] js5VarArr = new js5[f15];
                        for (int i35 = 0; i35 < f15; i35++) {
                            boolean e = ne1Var.e();
                            ne1Var.f(16);
                            ne1Var.f(16);
                            ne1Var.f(8);
                            js5VarArr[i35] = new js5((byte) 4, e);
                        }
                        if (!ne1Var.e()) {
                            throw p28.a("framing bit after modes not set as expected", null);
                        }
                        rdaVar = new rda(stcVar, ac9Var, bArr, js5VarArr);
                    } else {
                        if (ne1Var.f(24) != 5653314) {
                            throw p28.a("expected code book to start with [0x56, 0x43, 0x42] at " + ((ne1Var.d << 3) + ne1Var.e), null);
                        }
                        int f16 = ne1Var.f(16);
                        int f17 = ne1Var.f(24);
                        if (ne1Var.e()) {
                            ne1Var.n(5);
                            for (int i36 = 0; i36 < f17; i36 += ne1Var.f(o8f.a(f17 - i36))) {
                            }
                        } else {
                            boolean e2 = ne1Var.e();
                            for (int i37 = 0; i37 < f17; i37++) {
                                if (!e2) {
                                    ne1Var.n(5);
                                } else if (ne1Var.e()) {
                                    ne1Var.n(5);
                                }
                            }
                        }
                        int f18 = ne1Var.f(4);
                        if (f18 > 2) {
                            throw p28.a("lookup type greater than 2 not decodable: " + f18, null);
                        }
                        if (f18 == 1 || f18 == 2) {
                            ne1Var.n(32);
                            ne1Var.n(32);
                            int f19 = ne1Var.f(4) + 1;
                            ne1Var.n(1);
                            ne1Var.n((int) ((f18 == 1 ? f16 != 0 ? (long) Math.floor(Math.pow(f17, 1.0d / f16)) : 0L : f16 * f17) * f19));
                        }
                        i7++;
                        i6 = i10;
                    }
                }
            }
        }
        rdaVar = null;
        this.n = rdaVar;
        if (rdaVar == null) {
            return true;
        }
        stc stcVar2 = (stc) rdaVar.a;
        ArrayList arrayList = new ArrayList();
        arrayList.add(stcVar2.g);
        arrayList.add((byte[]) rdaVar.c);
        gj7 a = ttc.a(pr5.r((String[]) ((ac9) rdaVar.b).b));
        jq4 jq4Var = new jq4();
        jq4Var.r = pj7.n("audio/ogg");
        jq4Var.s = pj7.n("audio/vorbis");
        jq4Var.i = stcVar2.d;
        jq4Var.j = stcVar2.c;
        jq4Var.M = stcVar2.a;
        jq4Var.O = stcVar2.b;
        jq4Var.v = arrayList;
        jq4Var.l = a;
        whbVar.b = new kq4(jq4Var);
        return true;
    }

    @Override // xhb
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
