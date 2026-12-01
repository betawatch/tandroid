// default package

import java.util.ArrayList;
import java.util.Arrays;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes.dex */
public final class ttc extends yhb {
    public sda n;
    public int o;
    public boolean p;
    public utc q;
    public bc9 r;

    @Override // yhb
    public final void a(long j) {
        this.g = j;
        this.p = j != 0;
        utc utcVar = this.q;
        this.o = utcVar != null ? utcVar.e : 0;
    }

    @Override // yhb
    public final long b(n28 n28Var) {
        if ((n28Var.a[0] & 1) == 1) {
            return -1L;
        }
        sda sdaVar = this.n;
        sdaVar.getClass();
        byte b = n28Var.a[0];
        utc utcVar = (utc) sdaVar.a;
        is5[] is5VarArr = (is5[]) sdaVar.d;
        int i = is5VarArr[(b >> 1) & (or7.d4 >>> (8 - p8f.a(is5VarArr.length - 1)))].b ? utcVar.f : utcVar.e;
        long j = this.p ? (this.o + i) / 4 : 0;
        byte[] bArr = n28Var.a;
        int length = bArr.length;
        int i2 = n28Var.c + 4;
        if (length < i2) {
            byte[] copyOf = Arrays.copyOf(bArr, i2);
            n28Var.L(copyOf.length, copyOf);
        } else {
            n28Var.M(i2);
        }
        byte[] bArr2 = n28Var.a;
        int i3 = n28Var.c;
        bArr2[i3 - 4] = (byte) (j & 255);
        bArr2[i3 - 3] = (byte) ((j >>> 8) & 255);
        bArr2[i3 - 2] = (byte) ((j >>> 16) & 255);
        bArr2[i3 - 1] = (byte) ((j >>> 24) & 255);
        this.p = true;
        this.o = i;
        return j;
    }

    @Override // yhb
    public final boolean c(n28 n28Var, long j, xhb xhbVar) {
        sda sdaVar;
        if (this.n != null) {
            ((jq4) xhbVar.b).getClass();
            return false;
        }
        utc utcVar = this.q;
        int i = 4;
        if (utcVar == null) {
            p8f.c(1, n28Var, false);
            n28Var.s();
            int A = n28Var.A();
            int s = n28Var.s();
            int o = n28Var.o();
            int i2 = o <= 0 ? -1 : o;
            int o2 = n28Var.o();
            int i3 = o2 <= 0 ? -1 : o2;
            n28Var.o();
            int A2 = n28Var.A();
            int pow = (int) Math.pow(2.0d, A2 & 15);
            int pow2 = (int) Math.pow(2.0d, (A2 & or7.O3) >> 4);
            n28Var.A();
            this.q = new utc(A, s, i2, i3, pow, pow2, Arrays.copyOf(n28Var.a, n28Var.c));
        } else {
            bc9 bc9Var = this.r;
            if (bc9Var == null) {
                this.r = p8f.b(n28Var, true, true);
            } else {
                int i4 = n28Var.c;
                byte[] bArr = new byte[i4];
                System.arraycopy(n28Var.a, 0, bArr, 0, i4);
                short s2 = utcVar.a;
                int i5 = 5;
                p8f.c(5, n28Var, false);
                int A3 = n28Var.A() + 1;
                ne1 ne1Var = new ne1(n28Var.a);
                int i6 = 3;
                ne1Var.n(n28Var.b << 3);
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
                                throw q28.a("placeholder of time domain transforms not zeroed out", null);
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
                                    throw q28.a("floor type greater than 1 not decodable: " + f3, null);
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
                                throw q28.a("residueType greater than 2 is not decodable", null);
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
                                bld.c("VorbisUtil", "mapping type other than 0 not supported: " + f12);
                            } else {
                                int f13 = ne1Var.e() ? ne1Var.f(4) + 1 : 1;
                                if (ne1Var.e()) {
                                    int f14 = ne1Var.f(8) + 1;
                                    for (int i31 = 0; i31 < f14; i31++) {
                                        int i32 = s2 - 1;
                                        ne1Var.n(p8f.a(i32));
                                        ne1Var.n(p8f.a(i32));
                                    }
                                }
                                if (ne1Var.f(2) != 0) {
                                    throw q28.a("to reserved bits must be zero after mapping coupling steps", null);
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
                        is5[] is5VarArr = new is5[f15];
                        for (int i35 = 0; i35 < f15; i35++) {
                            boolean e = ne1Var.e();
                            ne1Var.f(16);
                            ne1Var.f(16);
                            ne1Var.f(8);
                            is5VarArr[i35] = new is5((byte) 4, e);
                        }
                        if (!ne1Var.e()) {
                            throw q28.a("framing bit after modes not set as expected", null);
                        }
                        sdaVar = new sda(utcVar, bc9Var, bArr, is5VarArr);
                    } else {
                        if (ne1Var.f(24) != 5653314) {
                            throw q28.a("expected code book to start with [0x56, 0x43, 0x42] at " + ((ne1Var.d << 3) + ne1Var.e), null);
                        }
                        int f16 = ne1Var.f(16);
                        int f17 = ne1Var.f(24);
                        if (ne1Var.e()) {
                            ne1Var.n(5);
                            for (int i36 = 0; i36 < f17; i36 += ne1Var.f(p8f.a(f17 - i36))) {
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
                            throw q28.a("lookup type greater than 2 not decodable: " + f18, null);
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
        sdaVar = null;
        this.n = sdaVar;
        if (sdaVar == null) {
            return true;
        }
        utc utcVar2 = (utc) sdaVar.a;
        ArrayList arrayList = new ArrayList();
        arrayList.add(utcVar2.g);
        arrayList.add((byte[]) sdaVar.c);
        gj7 a = vtc.a(or5.r((String[]) ((bc9) sdaVar.b).b));
        iq4 iq4Var = new iq4();
        iq4Var.r = pj7.n("audio/ogg");
        iq4Var.s = pj7.n("audio/vorbis");
        iq4Var.i = utcVar2.d;
        iq4Var.j = utcVar2.c;
        iq4Var.M = utcVar2.a;
        iq4Var.O = utcVar2.b;
        iq4Var.v = arrayList;
        iq4Var.l = a;
        xhbVar.b = new jq4(iq4Var);
        return true;
    }

    @Override // yhb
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
