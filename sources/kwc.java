// default package

import java.util.ArrayList;
import java.util.Arrays;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class kwc extends mkb {
    public zfa n;
    public int o;
    public boolean p;
    public lwc q;
    public n59 r;

    @Override // mkb
    public final void a(long j) {
        this.g = j;
        this.p = j != 0;
        lwc lwcVar = this.q;
        this.o = lwcVar != null ? lwcVar.e : 0;
    }

    @Override // mkb
    public final long b(r48 r48Var) {
        if ((r48Var.a[0] & 1) == 1) {
            return -1L;
        }
        zfa zfaVar = this.n;
        zfaVar.getClass();
        byte b = r48Var.a[0];
        lwc lwcVar = (lwc) zfaVar.a;
        st5[] st5VarArr = (st5[]) zfaVar.d;
        int i = st5VarArr[(b >> 1) & (yt7.d4 >>> (8 - nbf.a(st5VarArr.length - 1)))].b ? lwcVar.f : lwcVar.e;
        long j = this.p ? (this.o + i) / 4 : 0;
        byte[] bArr = r48Var.a;
        int length = bArr.length;
        int i2 = r48Var.c + 4;
        if (length < i2) {
            byte[] copyOf = Arrays.copyOf(bArr, i2);
            r48Var.L(copyOf.length, copyOf);
        } else {
            r48Var.M(i2);
        }
        byte[] bArr2 = r48Var.a;
        int i3 = r48Var.c;
        bArr2[i3 - 4] = (byte) (j & 255);
        bArr2[i3 - 3] = (byte) ((j >>> 8) & 255);
        bArr2[i3 - 2] = (byte) ((j >>> 16) & 255);
        bArr2[i3 - 1] = (byte) ((j >>> 24) & 255);
        this.p = true;
        this.o = i;
        return j;
    }

    @Override // mkb
    public final boolean c(r48 r48Var, long j, xp4 xp4Var) {
        zfa zfaVar;
        if (this.n != null) {
            ((or4) xp4Var.b).getClass();
            return false;
        }
        lwc lwcVar = this.q;
        int i = 4;
        if (lwcVar == null) {
            nbf.c(1, r48Var, false);
            r48Var.s();
            int A = r48Var.A();
            int s = r48Var.s();
            int o = r48Var.o();
            int i2 = o <= 0 ? -1 : o;
            int o2 = r48Var.o();
            int i3 = o2 <= 0 ? -1 : o2;
            r48Var.o();
            int A2 = r48Var.A();
            int pow = (int) Math.pow(2.0d, A2 & 15);
            int pow2 = (int) Math.pow(2.0d, (A2 & yt7.O3) >> 4);
            r48Var.A();
            this.q = new lwc(A, s, i2, i3, pow, pow2, Arrays.copyOf(r48Var.a, r48Var.c));
        } else {
            n59 n59Var = this.r;
            if (n59Var == null) {
                this.r = nbf.b(r48Var, true, true);
            } else {
                int i4 = r48Var.c;
                byte[] bArr = new byte[i4];
                System.arraycopy(r48Var.a, 0, bArr, 0, i4);
                short s2 = lwcVar.a;
                int i5 = 5;
                nbf.c(5, r48Var, false);
                int A3 = r48Var.A() + 1;
                ef1 ef1Var = new ef1(r48Var.a);
                int i6 = 3;
                ef1Var.n(r48Var.b << 3);
                int i7 = 0;
                while (true) {
                    int i8 = 2;
                    int i9 = 16;
                    int i10 = i6;
                    if (i7 >= A3) {
                        int i11 = 6;
                        int f = ef1Var.f(6) + 1;
                        for (int i12 = 0; i12 < f; i12++) {
                            if (ef1Var.f(16) != 0) {
                                throw u48.a("placeholder of time domain transforms not zeroed out", null);
                            }
                        }
                        int i13 = 1;
                        int f2 = ef1Var.f(6) + 1;
                        int i14 = 0;
                        while (i14 < f2) {
                            int f3 = ef1Var.f(i9);
                            if (f3 == 0) {
                                int i15 = 8;
                                ef1Var.n(8);
                                ef1Var.n(16);
                                ef1Var.n(16);
                                ef1Var.n(6);
                                ef1Var.n(8);
                                int f4 = ef1Var.f(4) + 1;
                                int i16 = 0;
                                while (i16 < f4) {
                                    ef1Var.n(i15);
                                    i16++;
                                    i15 = 8;
                                }
                            } else {
                                if (f3 != i13) {
                                    throw u48.a("floor type greater than 1 not decodable: " + f3, null);
                                }
                                int f5 = ef1Var.f(i5);
                                int[] iArr = new int[f5];
                                int i17 = -1;
                                for (int i18 = 0; i18 < f5; i18++) {
                                    int f6 = ef1Var.f(i);
                                    iArr[i18] = f6;
                                    if (f6 > i17) {
                                        i17 = f6;
                                    }
                                }
                                int i19 = i17 + 1;
                                int[] iArr2 = new int[i19];
                                int i20 = 0;
                                while (i20 < i19) {
                                    iArr2[i20] = ef1Var.f(i10) + 1;
                                    int f7 = ef1Var.f(i8);
                                    if (f7 > 0) {
                                        ef1Var.n(8);
                                    }
                                    int i21 = 0;
                                    for (int i22 = 1; i21 < (i22 << f7); i22 = 1) {
                                        ef1Var.n(8);
                                        i21++;
                                    }
                                    i20++;
                                    i10 = 3;
                                    i8 = 2;
                                }
                                ef1Var.n(i8);
                                int f8 = ef1Var.f(4);
                                int i23 = 0;
                                int i24 = 0;
                                for (int i25 = 0; i25 < f5; i25++) {
                                    i23 += iArr2[iArr[i25]];
                                    while (i24 < i23) {
                                        ef1Var.n(f8);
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
                        int f9 = ef1Var.f(i11) + 1;
                        int i26 = 0;
                        while (i26 < f9) {
                            if (ef1Var.f(16) > 2) {
                                throw u48.a("residueType greater than 2 is not decodable", null);
                            }
                            ef1Var.n(24);
                            ef1Var.n(24);
                            ef1Var.n(24);
                            int f10 = ef1Var.f(i11) + 1;
                            ef1Var.n(8);
                            int[] iArr3 = new int[f10];
                            for (int i27 = 0; i27 < f10; i27++) {
                                iArr3[i27] = ((ef1Var.e() ? ef1Var.f(5) : 0) << 3) + ef1Var.f(3);
                            }
                            for (int i28 = 0; i28 < f10; i28++) {
                                for (int i29 = 0; i29 < 8; i29++) {
                                    if ((iArr3[i28] & (1 << i29)) != 0) {
                                        ef1Var.n(8);
                                    }
                                }
                            }
                            i26++;
                            i11 = 6;
                        }
                        int f11 = ef1Var.f(i11) + 1;
                        for (int i30 = 0; i30 < f11; i30++) {
                            int f12 = ef1Var.f(16);
                            if (f12 != 0) {
                                vnd.c("VorbisUtil", "mapping type other than 0 not supported: " + f12);
                            } else {
                                int f13 = ef1Var.e() ? ef1Var.f(4) + 1 : 1;
                                if (ef1Var.e()) {
                                    int f14 = ef1Var.f(8) + 1;
                                    for (int i31 = 0; i31 < f14; i31++) {
                                        int i32 = s2 - 1;
                                        ef1Var.n(nbf.a(i32));
                                        ef1Var.n(nbf.a(i32));
                                    }
                                }
                                if (ef1Var.f(2) != 0) {
                                    throw u48.a("to reserved bits must be zero after mapping coupling steps", null);
                                }
                                if (f13 > 1) {
                                    for (int i33 = 0; i33 < s2; i33++) {
                                        ef1Var.n(4);
                                    }
                                }
                                for (int i34 = 0; i34 < f13; i34++) {
                                    ef1Var.n(8);
                                    ef1Var.n(8);
                                    ef1Var.n(8);
                                }
                            }
                        }
                        int f15 = ef1Var.f(6) + 1;
                        st5[] st5VarArr = new st5[f15];
                        for (int i35 = 0; i35 < f15; i35++) {
                            boolean e = ef1Var.e();
                            ef1Var.f(16);
                            ef1Var.f(16);
                            ef1Var.f(8);
                            st5VarArr[i35] = new st5((byte) 4, e);
                        }
                        if (!ef1Var.e()) {
                            throw u48.a("framing bit after modes not set as expected", null);
                        }
                        zfaVar = new zfa(lwcVar, n59Var, bArr, st5VarArr);
                    } else {
                        if (ef1Var.f(24) != 5653314) {
                            throw u48.a("expected code book to start with [0x56, 0x43, 0x42] at " + ((ef1Var.d << 3) + ef1Var.e), null);
                        }
                        int f16 = ef1Var.f(16);
                        int f17 = ef1Var.f(24);
                        if (ef1Var.e()) {
                            ef1Var.n(5);
                            for (int i36 = 0; i36 < f17; i36 += ef1Var.f(nbf.a(f17 - i36))) {
                            }
                        } else {
                            boolean e2 = ef1Var.e();
                            for (int i37 = 0; i37 < f17; i37++) {
                                if (!e2) {
                                    ef1Var.n(5);
                                } else if (ef1Var.e()) {
                                    ef1Var.n(5);
                                }
                            }
                        }
                        int f18 = ef1Var.f(4);
                        if (f18 > 2) {
                            throw u48.a("lookup type greater than 2 not decodable: " + f18, null);
                        }
                        if (f18 == 1 || f18 == 2) {
                            ef1Var.n(32);
                            ef1Var.n(32);
                            int f19 = ef1Var.f(4) + 1;
                            ef1Var.n(1);
                            ef1Var.n((int) ((f18 == 1 ? f16 != 0 ? (long) Math.floor(Math.pow(f17, 1.0d / f16)) : 0L : f16 * f17) * f19));
                        }
                        i7++;
                        i6 = i10;
                    }
                }
            }
        }
        zfaVar = null;
        this.n = zfaVar;
        if (zfaVar == null) {
            return true;
        }
        lwc lwcVar2 = (lwc) zfaVar.a;
        ArrayList arrayList = new ArrayList();
        arrayList.add(lwcVar2.g);
        arrayList.add((byte[]) zfaVar.c);
        rk7 a = mwc.a(ys5.r((String[]) ((n59) zfaVar.b).b));
        nr4 nr4Var = new nr4();
        nr4Var.r = al7.n("audio/ogg");
        nr4Var.s = al7.n("audio/vorbis");
        nr4Var.i = lwcVar2.d;
        nr4Var.j = lwcVar2.c;
        nr4Var.M = lwcVar2.a;
        nr4Var.O = lwcVar2.b;
        nr4Var.v = arrayList;
        nr4Var.l = a;
        xp4Var.b = new or4(nr4Var);
        return true;
    }

    @Override // mkb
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
