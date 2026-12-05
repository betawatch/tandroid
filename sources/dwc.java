// default package

import java.util.ArrayList;
import java.util.Arrays;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class dwc extends ekb {
    public ofa n;
    public int o;
    public boolean p;
    public ewc q;
    public e59 r;

    @Override // ekb
    public final void a(long j) {
        this.g = j;
        this.p = j != 0;
        ewc ewcVar = this.q;
        this.o = ewcVar != null ? ewcVar.e : 0;
    }

    @Override // ekb
    public final long b(l48 l48Var) {
        if ((l48Var.a[0] & 1) == 1) {
            return -1L;
        }
        ofa ofaVar = this.n;
        ofaVar.getClass();
        byte b = l48Var.a[0];
        ewc ewcVar = (ewc) ofaVar.a;
        lt5[] lt5VarArr = (lt5[]) ofaVar.d;
        int i = lt5VarArr[(b >> 1) & (rt7.d4 >>> (8 - hbf.a(lt5VarArr.length - 1)))].b ? ewcVar.f : ewcVar.e;
        long j = this.p ? (this.o + i) / 4 : 0;
        byte[] bArr = l48Var.a;
        int length = bArr.length;
        int i2 = l48Var.c + 4;
        if (length < i2) {
            byte[] copyOf = Arrays.copyOf(bArr, i2);
            l48Var.L(copyOf.length, copyOf);
        } else {
            l48Var.M(i2);
        }
        byte[] bArr2 = l48Var.a;
        int i3 = l48Var.c;
        bArr2[i3 - 4] = (byte) (j & 255);
        bArr2[i3 - 3] = (byte) ((j >>> 8) & 255);
        bArr2[i3 - 2] = (byte) ((j >>> 16) & 255);
        bArr2[i3 - 1] = (byte) ((j >>> 24) & 255);
        this.p = true;
        this.o = i;
        return j;
    }

    @Override // ekb
    public final boolean c(l48 l48Var, long j, dkb dkbVar) {
        ofa ofaVar;
        if (this.n != null) {
            ((mr4) dkbVar.b).getClass();
            return false;
        }
        ewc ewcVar = this.q;
        int i = 4;
        if (ewcVar == null) {
            hbf.c(1, l48Var, false);
            l48Var.s();
            int A = l48Var.A();
            int s = l48Var.s();
            int o = l48Var.o();
            int i2 = o <= 0 ? -1 : o;
            int o2 = l48Var.o();
            int i3 = o2 <= 0 ? -1 : o2;
            l48Var.o();
            int A2 = l48Var.A();
            int pow = (int) Math.pow(2.0d, A2 & 15);
            int pow2 = (int) Math.pow(2.0d, (A2 & rt7.O3) >> 4);
            l48Var.A();
            this.q = new ewc(A, s, i2, i3, pow, pow2, Arrays.copyOf(l48Var.a, l48Var.c));
        } else {
            e59 e59Var = this.r;
            if (e59Var == null) {
                this.r = hbf.b(l48Var, true, true);
            } else {
                int i4 = l48Var.c;
                byte[] bArr = new byte[i4];
                System.arraycopy(l48Var.a, 0, bArr, 0, i4);
                short s2 = ewcVar.a;
                int i5 = 5;
                hbf.c(5, l48Var, false);
                int A3 = l48Var.A() + 1;
                af1 af1Var = new af1(l48Var.a);
                int i6 = 3;
                af1Var.n(l48Var.b << 3);
                int i7 = 0;
                while (true) {
                    int i8 = 2;
                    int i9 = 16;
                    int i10 = i6;
                    if (i7 >= A3) {
                        int i11 = 6;
                        int f = af1Var.f(6) + 1;
                        for (int i12 = 0; i12 < f; i12++) {
                            if (af1Var.f(16) != 0) {
                                throw o48.a("placeholder of time domain transforms not zeroed out", null);
                            }
                        }
                        int i13 = 1;
                        int f2 = af1Var.f(6) + 1;
                        int i14 = 0;
                        while (i14 < f2) {
                            int f3 = af1Var.f(i9);
                            if (f3 == 0) {
                                int i15 = 8;
                                af1Var.n(8);
                                af1Var.n(16);
                                af1Var.n(16);
                                af1Var.n(6);
                                af1Var.n(8);
                                int f4 = af1Var.f(4) + 1;
                                int i16 = 0;
                                while (i16 < f4) {
                                    af1Var.n(i15);
                                    i16++;
                                    i15 = 8;
                                }
                            } else {
                                if (f3 != i13) {
                                    throw o48.a("floor type greater than 1 not decodable: " + f3, null);
                                }
                                int f5 = af1Var.f(i5);
                                int[] iArr = new int[f5];
                                int i17 = -1;
                                for (int i18 = 0; i18 < f5; i18++) {
                                    int f6 = af1Var.f(i);
                                    iArr[i18] = f6;
                                    if (f6 > i17) {
                                        i17 = f6;
                                    }
                                }
                                int i19 = i17 + 1;
                                int[] iArr2 = new int[i19];
                                int i20 = 0;
                                while (i20 < i19) {
                                    iArr2[i20] = af1Var.f(i10) + 1;
                                    int f7 = af1Var.f(i8);
                                    if (f7 > 0) {
                                        af1Var.n(8);
                                    }
                                    int i21 = 0;
                                    for (int i22 = 1; i21 < (i22 << f7); i22 = 1) {
                                        af1Var.n(8);
                                        i21++;
                                    }
                                    i20++;
                                    i10 = 3;
                                    i8 = 2;
                                }
                                af1Var.n(i8);
                                int f8 = af1Var.f(4);
                                int i23 = 0;
                                int i24 = 0;
                                for (int i25 = 0; i25 < f5; i25++) {
                                    i23 += iArr2[iArr[i25]];
                                    while (i24 < i23) {
                                        af1Var.n(f8);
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
                        int f9 = af1Var.f(i11) + 1;
                        int i26 = 0;
                        while (i26 < f9) {
                            if (af1Var.f(16) > 2) {
                                throw o48.a("residueType greater than 2 is not decodable", null);
                            }
                            af1Var.n(24);
                            af1Var.n(24);
                            af1Var.n(24);
                            int f10 = af1Var.f(i11) + 1;
                            af1Var.n(8);
                            int[] iArr3 = new int[f10];
                            for (int i27 = 0; i27 < f10; i27++) {
                                iArr3[i27] = ((af1Var.e() ? af1Var.f(5) : 0) << 3) + af1Var.f(3);
                            }
                            for (int i28 = 0; i28 < f10; i28++) {
                                for (int i29 = 0; i29 < 8; i29++) {
                                    if ((iArr3[i28] & (1 << i29)) != 0) {
                                        af1Var.n(8);
                                    }
                                }
                            }
                            i26++;
                            i11 = 6;
                        }
                        int f11 = af1Var.f(i11) + 1;
                        for (int i30 = 0; i30 < f11; i30++) {
                            int f12 = af1Var.f(16);
                            if (f12 != 0) {
                                qnd.c("VorbisUtil", "mapping type other than 0 not supported: " + f12);
                            } else {
                                int f13 = af1Var.e() ? af1Var.f(4) + 1 : 1;
                                if (af1Var.e()) {
                                    int f14 = af1Var.f(8) + 1;
                                    for (int i31 = 0; i31 < f14; i31++) {
                                        int i32 = s2 - 1;
                                        af1Var.n(hbf.a(i32));
                                        af1Var.n(hbf.a(i32));
                                    }
                                }
                                if (af1Var.f(2) != 0) {
                                    throw o48.a("to reserved bits must be zero after mapping coupling steps", null);
                                }
                                if (f13 > 1) {
                                    for (int i33 = 0; i33 < s2; i33++) {
                                        af1Var.n(4);
                                    }
                                }
                                for (int i34 = 0; i34 < f13; i34++) {
                                    af1Var.n(8);
                                    af1Var.n(8);
                                    af1Var.n(8);
                                }
                            }
                        }
                        int f15 = af1Var.f(6) + 1;
                        lt5[] lt5VarArr = new lt5[f15];
                        for (int i35 = 0; i35 < f15; i35++) {
                            boolean e = af1Var.e();
                            af1Var.f(16);
                            af1Var.f(16);
                            af1Var.f(8);
                            lt5VarArr[i35] = new lt5((byte) 4, e);
                        }
                        if (!af1Var.e()) {
                            throw o48.a("framing bit after modes not set as expected", null);
                        }
                        ofaVar = new ofa(ewcVar, e59Var, bArr, lt5VarArr);
                    } else {
                        if (af1Var.f(24) != 5653314) {
                            throw o48.a("expected code book to start with [0x56, 0x43, 0x42] at " + ((af1Var.d << 3) + af1Var.e), null);
                        }
                        int f16 = af1Var.f(16);
                        int f17 = af1Var.f(24);
                        if (af1Var.e()) {
                            af1Var.n(5);
                            for (int i36 = 0; i36 < f17; i36 += af1Var.f(hbf.a(f17 - i36))) {
                            }
                        } else {
                            boolean e2 = af1Var.e();
                            for (int i37 = 0; i37 < f17; i37++) {
                                if (!e2) {
                                    af1Var.n(5);
                                } else if (af1Var.e()) {
                                    af1Var.n(5);
                                }
                            }
                        }
                        int f18 = af1Var.f(4);
                        if (f18 > 2) {
                            throw o48.a("lookup type greater than 2 not decodable: " + f18, null);
                        }
                        if (f18 == 1 || f18 == 2) {
                            af1Var.n(32);
                            af1Var.n(32);
                            int f19 = af1Var.f(4) + 1;
                            af1Var.n(1);
                            af1Var.n((int) ((f18 == 1 ? f16 != 0 ? (long) Math.floor(Math.pow(f17, 1.0d / f16)) : 0L : f16 * f17) * f19));
                        }
                        i7++;
                        i6 = i10;
                    }
                }
            }
        }
        ofaVar = null;
        this.n = ofaVar;
        if (ofaVar == null) {
            return true;
        }
        ewc ewcVar2 = (ewc) ofaVar.a;
        ArrayList arrayList = new ArrayList();
        arrayList.add(ewcVar2.g);
        arrayList.add((byte[]) ofaVar.c);
        lk7 a = fwc.a(rs5.r((String[]) ((e59) ofaVar.b).b));
        lr4 lr4Var = new lr4();
        lr4Var.r = uk7.n("audio/ogg");
        lr4Var.s = uk7.n("audio/vorbis");
        lr4Var.i = ewcVar2.d;
        lr4Var.j = ewcVar2.c;
        lr4Var.M = ewcVar2.a;
        lr4Var.O = ewcVar2.b;
        lr4Var.v = arrayList;
        lr4Var.l = a;
        dkbVar.b = new mr4(lr4Var);
        return true;
    }

    @Override // ekb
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
