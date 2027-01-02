// default package

import java.util.ArrayList;
import java.util.Arrays;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class kxf extends cab {
    public m7g n;
    public int o;
    public boolean p;
    public mxf q;
    public lxf r;

    @Override // cab
    public final void a(long j) {
        this.g = j;
        this.p = j != 0;
        mxf mxfVar = this.q;
        this.o = mxfVar != null ? mxfVar.e : 0;
    }

    @Override // cab
    public final long b(r18 r18Var) {
        if ((r18Var.a[0] & 1) == 1) {
            return -1L;
        }
        m7g m7gVar = this.n;
        m7gVar.getClass();
        byte b = r18Var.a[0];
        mxf mxfVar = (mxf) m7gVar.b;
        tq5[] tq5VarArr = (tq5[]) m7gVar.e;
        int i = tq5VarArr[(b >> 1) & (jq7.d4 >>> (8 - ifi.a(tq5VarArr.length - 1)))].b ? mxfVar.f : mxfVar.e;
        long j = this.p ? (this.o + i) / 4 : 0;
        byte[] bArr = r18Var.a;
        int length = bArr.length;
        int i2 = r18Var.c + 4;
        if (length < i2) {
            byte[] copyOf = Arrays.copyOf(bArr, i2);
            r18Var.L(copyOf.length, copyOf);
        } else {
            r18Var.M(i2);
        }
        byte[] bArr2 = r18Var.a;
        int i3 = r18Var.c;
        bArr2[i3 - 4] = (byte) (j & 255);
        bArr2[i3 - 3] = (byte) ((j >>> 8) & 255);
        bArr2[i3 - 2] = (byte) ((j >>> 16) & 255);
        bArr2[i3 - 1] = (byte) ((j >>> 24) & 255);
        this.p = true;
        this.o = i;
        return j;
    }

    @Override // cab
    public final boolean c(r18 r18Var, long j, lq8 lq8Var) {
        m7g m7gVar;
        int i;
        long j2;
        if (this.n != null) {
            ((wo4) lq8Var.b).getClass();
            return false;
        }
        mxf mxfVar = this.q;
        int i2 = 4;
        if (mxfVar == null) {
            ifi.c(1, r18Var, false);
            r18Var.s();
            int A = r18Var.A();
            int s = r18Var.s();
            int o = r18Var.o();
            int i3 = o <= 0 ? -1 : o;
            int o2 = r18Var.o();
            int i4 = o2 <= 0 ? -1 : o2;
            r18Var.o();
            int A2 = r18Var.A();
            int pow = (int) Math.pow(2.0d, A2 & 15);
            int pow2 = (int) Math.pow(2.0d, (A2 & 240) >> 4);
            r18Var.A();
            this.q = new mxf(A, s, i3, i4, pow, pow2, Arrays.copyOf(r18Var.a, r18Var.c));
        } else {
            lxf lxfVar = this.r;
            if (lxfVar == null) {
                this.r = ifi.b(r18Var, true, true);
            } else {
                int i5 = r18Var.c;
                byte[] bArr = new byte[i5];
                System.arraycopy(r18Var.a, 0, bArr, 0, i5);
                short s2 = mxfVar.a;
                int i6 = 5;
                ifi.c(5, r18Var, false);
                int A3 = r18Var.A() + 1;
                ue1 ue1Var = new ue1(r18Var.a);
                int i7 = 3;
                ue1Var.n(r18Var.b << 3);
                int i8 = 0;
                while (true) {
                    int i9 = 2;
                    int i10 = i7;
                    int i11 = 16;
                    if (i8 >= A3) {
                        int i12 = 6;
                        int f = ue1Var.f(6) + 1;
                        for (int i13 = 0; i13 < f; i13++) {
                            if (ue1Var.f(16) != 0) {
                                throw u18.a("placeholder of time domain transforms not zeroed out", null);
                            }
                        }
                        int i14 = 1;
                        int f2 = ue1Var.f(6) + 1;
                        int i15 = 0;
                        while (i15 < f2) {
                            int f3 = ue1Var.f(i11);
                            if (f3 == 0) {
                                int i16 = 8;
                                ue1Var.n(8);
                                ue1Var.n(16);
                                ue1Var.n(16);
                                ue1Var.n(6);
                                ue1Var.n(8);
                                int f4 = ue1Var.f(4) + 1;
                                int i17 = 0;
                                while (i17 < f4) {
                                    ue1Var.n(i16);
                                    i17++;
                                    i16 = 8;
                                }
                            } else {
                                if (f3 != i14) {
                                    throw u18.a("floor type greater than 1 not decodable: " + f3, null);
                                }
                                int f5 = ue1Var.f(5);
                                int[] iArr = new int[f5];
                                int i18 = -1;
                                for (int i19 = 0; i19 < f5; i19++) {
                                    int f6 = ue1Var.f(4);
                                    iArr[i19] = f6;
                                    if (f6 > i18) {
                                        i18 = f6;
                                    }
                                }
                                int i20 = i18 + 1;
                                int[] iArr2 = new int[i20];
                                int i21 = 0;
                                while (i21 < i20) {
                                    iArr2[i21] = ue1Var.f(i10) + 1;
                                    int f7 = ue1Var.f(i9);
                                    if (f7 > 0) {
                                        ue1Var.n(8);
                                    }
                                    int i22 = i20;
                                    int i23 = 0;
                                    for (int i24 = 1; i23 < (i24 << f7); i24 = 1) {
                                        ue1Var.n(8);
                                        i23++;
                                    }
                                    i21++;
                                    i20 = i22;
                                    i10 = 3;
                                    i9 = 2;
                                }
                                ue1Var.n(i9);
                                int f8 = ue1Var.f(4);
                                int i25 = 0;
                                int i26 = 0;
                                for (int i27 = 0; i27 < f5; i27++) {
                                    i25 += iArr2[iArr[i27]];
                                    while (i26 < i25) {
                                        ue1Var.n(f8);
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
                        int f9 = ue1Var.f(i28) + 1;
                        int i29 = 0;
                        while (i29 < f9) {
                            if (ue1Var.f(16) > 2) {
                                throw u18.a("residueType greater than 2 is not decodable", null);
                            }
                            ue1Var.n(24);
                            ue1Var.n(24);
                            ue1Var.n(24);
                            int f10 = ue1Var.f(i28) + 1;
                            ue1Var.n(8);
                            int[] iArr3 = new int[f10];
                            for (int i30 = 0; i30 < f10; i30++) {
                                iArr3[i30] = ((ue1Var.e() ? ue1Var.f(5) : 0) << 3) + ue1Var.f(3);
                            }
                            for (int i31 = 0; i31 < f10; i31++) {
                                for (int i32 = 0; i32 < 8; i32++) {
                                    if ((iArr3[i31] & (1 << i32)) != 0) {
                                        ue1Var.n(8);
                                    }
                                }
                            }
                            i29++;
                            i28 = 6;
                        }
                        int f11 = ue1Var.f(i28) + 1;
                        for (int i33 = 0; i33 < f11; i33++) {
                            int f12 = ue1Var.f(16);
                            if (f12 != 0) {
                                dog.d("VorbisUtil", "mapping type other than 0 not supported: " + f12);
                            } else {
                                int f13 = ue1Var.e() ? ue1Var.f(4) + 1 : 1;
                                if (ue1Var.e()) {
                                    int f14 = ue1Var.f(8) + 1;
                                    for (int i34 = 0; i34 < f14; i34++) {
                                        int i35 = s2 - 1;
                                        ue1Var.n(ifi.a(i35));
                                        ue1Var.n(ifi.a(i35));
                                    }
                                }
                                if (ue1Var.f(2) != 0) {
                                    throw u18.a("to reserved bits must be zero after mapping coupling steps", null);
                                }
                                if (f13 > 1) {
                                    for (int i36 = 0; i36 < s2; i36++) {
                                        ue1Var.n(4);
                                    }
                                }
                                for (int i37 = 0; i37 < f13; i37++) {
                                    ue1Var.n(8);
                                    ue1Var.n(8);
                                    ue1Var.n(8);
                                }
                            }
                        }
                        int f15 = ue1Var.f(6) + 1;
                        tq5[] tq5VarArr = new tq5[f15];
                        for (int i38 = 0; i38 < f15; i38++) {
                            boolean e = ue1Var.e();
                            ue1Var.f(16);
                            ue1Var.f(16);
                            ue1Var.f(8);
                            tq5VarArr[i38] = new tq5((byte) 4, e);
                        }
                        if (!ue1Var.e()) {
                            throw u18.a("framing bit after modes not set as expected", null);
                        }
                        m7gVar = new m7g(mxfVar, lxfVar, bArr, tq5VarArr, (byte) 23);
                    } else {
                        if (ue1Var.f(24) != 5653314) {
                            throw u18.a("expected code book to start with [0x56, 0x43, 0x42] at " + ((ue1Var.d << 3) + ue1Var.e), null);
                        }
                        int f16 = ue1Var.f(16);
                        int f17 = ue1Var.f(24);
                        if (ue1Var.e()) {
                            ue1Var.n(i6);
                            for (int i39 = 0; i39 < f17; i39 += ue1Var.f(ifi.a(f17 - i39))) {
                            }
                        } else {
                            boolean e2 = ue1Var.e();
                            for (int i40 = 0; i40 < f17; i40++) {
                                if (!e2) {
                                    ue1Var.n(i6);
                                } else if (ue1Var.e()) {
                                    ue1Var.n(i6);
                                }
                            }
                        }
                        int f18 = ue1Var.f(i2);
                        if (f18 > 2) {
                            throw u18.a("lookup type greater than 2 not decodable: " + f18, null);
                        }
                        if (f18 == 1 || f18 == 2) {
                            ue1Var.n(32);
                            ue1Var.n(32);
                            int f19 = ue1Var.f(i2) + 1;
                            ue1Var.n(1);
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
                            ue1Var.n((int) (j2 * f19));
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
        m7gVar = null;
        this.n = m7gVar;
        if (m7gVar == null) {
            return true;
        }
        mxf mxfVar2 = (mxf) m7gVar.b;
        ArrayList arrayList = new ArrayList();
        arrayList.add(mxfVar2.g);
        arrayList.add((byte[]) m7gVar.d);
        tg7 a = nxf.a(xp5.r(((lxf) m7gVar.c).a));
        vo4 vo4Var = new vo4();
        vo4Var.r = ch7.n("audio/ogg");
        vo4Var.s = ch7.n("audio/vorbis");
        vo4Var.i = mxfVar2.d;
        vo4Var.j = mxfVar2.c;
        vo4Var.M = mxfVar2.a;
        vo4Var.O = mxfVar2.b;
        vo4Var.v = arrayList;
        vo4Var.l = a;
        lq8Var.b = new wo4(vo4Var);
        return true;
    }

    @Override // cab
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
