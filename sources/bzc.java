// default package

import java.util.ArrayList;
import java.util.Arrays;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class bzc extends bnb {
    public s9d n;
    public int o;
    public boolean p;
    public czc q;
    public u89 r;

    @Override // bnb
    public final void a(long j) {
        this.g = j;
        this.p = j != 0;
        czc czcVar = this.q;
        this.o = czcVar != null ? czcVar.e : 0;
    }

    @Override // bnb
    public final long b(v68 v68Var) {
        if ((v68Var.a[0] & 1) == 1) {
            return -1L;
        }
        s9d s9dVar = this.n;
        s9dVar.getClass();
        byte b = v68Var.a[0];
        czc czcVar = (czc) s9dVar.a;
        vv5[] vv5VarArr = (vv5[]) s9dVar.d;
        int i = vv5VarArr[(b >> 1) & (uv7.d4 >>> (8 - hef.a(vv5VarArr.length - 1)))].b ? czcVar.f : czcVar.e;
        long j = this.p ? (this.o + i) / 4 : 0;
        byte[] bArr = v68Var.a;
        int length = bArr.length;
        int i2 = v68Var.c + 4;
        if (length < i2) {
            byte[] copyOf = Arrays.copyOf(bArr, i2);
            v68Var.L(copyOf.length, copyOf);
        } else {
            v68Var.M(i2);
        }
        byte[] bArr2 = v68Var.a;
        int i3 = v68Var.c;
        bArr2[i3 - 4] = (byte) (j & 255);
        bArr2[i3 - 3] = (byte) ((j >>> 8) & 255);
        bArr2[i3 - 2] = (byte) ((j >>> 16) & 255);
        bArr2[i3 - 1] = (byte) ((j >>> 24) & 255);
        this.p = true;
        this.o = i;
        return j;
    }

    @Override // bnb
    public final boolean c(v68 v68Var, long j, rq4 rq4Var) {
        s9d s9dVar;
        if (this.n != null) {
            ((is4) rq4Var.b).getClass();
            return false;
        }
        czc czcVar = this.q;
        int i = 4;
        if (czcVar == null) {
            hef.c(1, v68Var, false);
            v68Var.s();
            int A = v68Var.A();
            int s = v68Var.s();
            int o = v68Var.o();
            int i2 = o <= 0 ? -1 : o;
            int o2 = v68Var.o();
            int i3 = o2 <= 0 ? -1 : o2;
            v68Var.o();
            int A2 = v68Var.A();
            int pow = (int) Math.pow(2.0d, A2 & 15);
            int pow2 = (int) Math.pow(2.0d, (A2 & uv7.O3) >> 4);
            v68Var.A();
            this.q = new czc(A, s, i2, i3, pow, pow2, Arrays.copyOf(v68Var.a, v68Var.c));
        } else {
            u89 u89Var = this.r;
            if (u89Var == null) {
                this.r = hef.b(v68Var, true, true);
            } else {
                int i4 = v68Var.c;
                byte[] bArr = new byte[i4];
                System.arraycopy(v68Var.a, 0, bArr, 0, i4);
                short s2 = czcVar.a;
                int i5 = 5;
                hef.c(5, v68Var, false);
                int A3 = v68Var.A() + 1;
                nf1 nf1Var = new nf1(v68Var.a);
                int i6 = 3;
                nf1Var.n(v68Var.b << 3);
                int i7 = 0;
                while (true) {
                    int i8 = 2;
                    int i9 = 16;
                    int i10 = i6;
                    if (i7 >= A3) {
                        int i11 = 6;
                        int f = nf1Var.f(6) + 1;
                        for (int i12 = 0; i12 < f; i12++) {
                            if (nf1Var.f(16) != 0) {
                                throw y68.a("placeholder of time domain transforms not zeroed out", null);
                            }
                        }
                        int i13 = 1;
                        int f2 = nf1Var.f(6) + 1;
                        int i14 = 0;
                        while (i14 < f2) {
                            int f3 = nf1Var.f(i9);
                            if (f3 == 0) {
                                int i15 = 8;
                                nf1Var.n(8);
                                nf1Var.n(16);
                                nf1Var.n(16);
                                nf1Var.n(6);
                                nf1Var.n(8);
                                int f4 = nf1Var.f(4) + 1;
                                int i16 = 0;
                                while (i16 < f4) {
                                    nf1Var.n(i15);
                                    i16++;
                                    i15 = 8;
                                }
                            } else {
                                if (f3 != i13) {
                                    throw y68.a("floor type greater than 1 not decodable: " + f3, null);
                                }
                                int f5 = nf1Var.f(i5);
                                int[] iArr = new int[f5];
                                int i17 = -1;
                                for (int i18 = 0; i18 < f5; i18++) {
                                    int f6 = nf1Var.f(i);
                                    iArr[i18] = f6;
                                    if (f6 > i17) {
                                        i17 = f6;
                                    }
                                }
                                int i19 = i17 + 1;
                                int[] iArr2 = new int[i19];
                                int i20 = 0;
                                while (i20 < i19) {
                                    iArr2[i20] = nf1Var.f(i10) + 1;
                                    int f7 = nf1Var.f(i8);
                                    if (f7 > 0) {
                                        nf1Var.n(8);
                                    }
                                    int i21 = 0;
                                    for (int i22 = 1; i21 < (i22 << f7); i22 = 1) {
                                        nf1Var.n(8);
                                        i21++;
                                    }
                                    i20++;
                                    i10 = 3;
                                    i8 = 2;
                                }
                                nf1Var.n(i8);
                                int f8 = nf1Var.f(4);
                                int i23 = 0;
                                int i24 = 0;
                                for (int i25 = 0; i25 < f5; i25++) {
                                    i23 += iArr2[iArr[i25]];
                                    while (i24 < i23) {
                                        nf1Var.n(f8);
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
                        int f9 = nf1Var.f(i11) + 1;
                        int i26 = 0;
                        while (i26 < f9) {
                            if (nf1Var.f(16) > 2) {
                                throw y68.a("residueType greater than 2 is not decodable", null);
                            }
                            nf1Var.n(24);
                            nf1Var.n(24);
                            nf1Var.n(24);
                            int f10 = nf1Var.f(i11) + 1;
                            nf1Var.n(8);
                            int[] iArr3 = new int[f10];
                            for (int i27 = 0; i27 < f10; i27++) {
                                iArr3[i27] = ((nf1Var.e() ? nf1Var.f(5) : 0) << 3) + nf1Var.f(3);
                            }
                            for (int i28 = 0; i28 < f10; i28++) {
                                for (int i29 = 0; i29 < 8; i29++) {
                                    if ((iArr3[i28] & (1 << i29)) != 0) {
                                        nf1Var.n(8);
                                    }
                                }
                            }
                            i26++;
                            i11 = 6;
                        }
                        int f11 = nf1Var.f(i11) + 1;
                        for (int i30 = 0; i30 < f11; i30++) {
                            int f12 = nf1Var.f(16);
                            if (f12 != 0) {
                                nqd.c("VorbisUtil", "mapping type other than 0 not supported: " + f12);
                            } else {
                                int f13 = nf1Var.e() ? nf1Var.f(4) + 1 : 1;
                                if (nf1Var.e()) {
                                    int f14 = nf1Var.f(8) + 1;
                                    for (int i31 = 0; i31 < f14; i31++) {
                                        int i32 = s2 - 1;
                                        nf1Var.n(hef.a(i32));
                                        nf1Var.n(hef.a(i32));
                                    }
                                }
                                if (nf1Var.f(2) != 0) {
                                    throw y68.a("to reserved bits must be zero after mapping coupling steps", null);
                                }
                                if (f13 > 1) {
                                    for (int i33 = 0; i33 < s2; i33++) {
                                        nf1Var.n(4);
                                    }
                                }
                                for (int i34 = 0; i34 < f13; i34++) {
                                    nf1Var.n(8);
                                    nf1Var.n(8);
                                    nf1Var.n(8);
                                }
                            }
                        }
                        int f15 = nf1Var.f(6) + 1;
                        vv5[] vv5VarArr = new vv5[f15];
                        for (int i35 = 0; i35 < f15; i35++) {
                            boolean e = nf1Var.e();
                            nf1Var.f(16);
                            nf1Var.f(16);
                            nf1Var.f(8);
                            vv5VarArr[i35] = new vv5((byte) 4, e);
                        }
                        if (!nf1Var.e()) {
                            throw y68.a("framing bit after modes not set as expected", null);
                        }
                        s9dVar = new s9d(czcVar, u89Var, bArr, vv5VarArr);
                    } else {
                        if (nf1Var.f(24) != 5653314) {
                            throw y68.a("expected code book to start with [0x56, 0x43, 0x42] at " + ((nf1Var.d << 3) + nf1Var.e), null);
                        }
                        int f16 = nf1Var.f(16);
                        int f17 = nf1Var.f(24);
                        if (nf1Var.e()) {
                            nf1Var.n(5);
                            for (int i36 = 0; i36 < f17; i36 += nf1Var.f(hef.a(f17 - i36))) {
                            }
                        } else {
                            boolean e2 = nf1Var.e();
                            for (int i37 = 0; i37 < f17; i37++) {
                                if (!e2) {
                                    nf1Var.n(5);
                                } else if (nf1Var.e()) {
                                    nf1Var.n(5);
                                }
                            }
                        }
                        int f18 = nf1Var.f(4);
                        if (f18 > 2) {
                            throw y68.a("lookup type greater than 2 not decodable: " + f18, null);
                        }
                        if (f18 == 1 || f18 == 2) {
                            nf1Var.n(32);
                            nf1Var.n(32);
                            int f19 = nf1Var.f(4) + 1;
                            nf1Var.n(1);
                            nf1Var.n((int) ((f18 == 1 ? f16 != 0 ? (long) Math.floor(Math.pow(f17, 1.0d / f16)) : 0L : f16 * f17) * f19));
                        }
                        i7++;
                        i6 = i10;
                    }
                }
            }
        }
        s9dVar = null;
        this.n = s9dVar;
        if (s9dVar == null) {
            return true;
        }
        czc czcVar2 = (czc) s9dVar.a;
        ArrayList arrayList = new ArrayList();
        arrayList.add(czcVar2.g);
        arrayList.add((byte[]) s9dVar.c);
        nm7 a = dzc.a(bv5.r((String[]) ((u89) s9dVar.b).b));
        hs4 hs4Var = new hs4();
        hs4Var.r = wm7.n("audio/ogg");
        hs4Var.s = wm7.n("audio/vorbis");
        hs4Var.i = czcVar2.d;
        hs4Var.j = czcVar2.c;
        hs4Var.M = czcVar2.a;
        hs4Var.O = czcVar2.b;
        hs4Var.v = arrayList;
        hs4Var.l = a;
        rq4Var.b = new is4(hs4Var);
        return true;
    }

    @Override // bnb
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
