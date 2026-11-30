// default package

import java.util.ArrayList;
import java.util.Arrays;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class erc extends lfb {
    public hba n;
    public int o;
    public boolean p;
    public frc q;
    public r29 r;

    @Override // lfb
    public final void a(long j) {
        this.g = j;
        this.p = j != 0;
        frc frcVar = this.q;
        this.o = frcVar != null ? frcVar.e : 0;
    }

    @Override // lfb
    public final long b(b08 b08Var) {
        if ((b08Var.a[0] & 1) == 1) {
            return -1L;
        }
        hba hbaVar = this.n;
        hbaVar.getClass();
        byte b = b08Var.a[0];
        frc frcVar = (frc) hbaVar.a;
        iq5[] iq5VarArr = (iq5[]) hbaVar.d;
        int i = iq5VarArr[(b >> 1) & (ep7.d4 >>> (8 - r5f.a(iq5VarArr.length - 1)))].b ? frcVar.f : frcVar.e;
        long j = this.p ? (this.o + i) / 4 : 0;
        byte[] bArr = b08Var.a;
        int length = bArr.length;
        int i2 = b08Var.c + 4;
        if (length < i2) {
            byte[] copyOf = Arrays.copyOf(bArr, i2);
            b08Var.L(copyOf.length, copyOf);
        } else {
            b08Var.M(i2);
        }
        byte[] bArr2 = b08Var.a;
        int i3 = b08Var.c;
        bArr2[i3 - 4] = (byte) (j & 255);
        bArr2[i3 - 3] = (byte) ((j >>> 8) & 255);
        bArr2[i3 - 2] = (byte) ((j >>> 16) & 255);
        bArr2[i3 - 1] = (byte) ((j >>> 24) & 255);
        this.p = true;
        this.o = i;
        return j;
    }

    @Override // lfb
    public final boolean c(b08 b08Var, long j, z9b z9bVar) {
        hba hbaVar;
        if (this.n != null) {
            ((ip4) z9bVar.b).getClass();
            return false;
        }
        frc frcVar = this.q;
        int i = 4;
        if (frcVar == null) {
            r5f.c(1, b08Var, false);
            b08Var.s();
            int A = b08Var.A();
            int s = b08Var.s();
            int o = b08Var.o();
            int i2 = o <= 0 ? -1 : o;
            int o2 = b08Var.o();
            int i3 = o2 <= 0 ? -1 : o2;
            b08Var.o();
            int A2 = b08Var.A();
            int pow = (int) Math.pow(2.0d, A2 & 15);
            int pow2 = (int) Math.pow(2.0d, (A2 & ep7.O3) >> 4);
            b08Var.A();
            this.q = new frc(A, s, i2, i3, pow, pow2, Arrays.copyOf(b08Var.a, b08Var.c));
        } else {
            r29 r29Var = this.r;
            if (r29Var == null) {
                this.r = r5f.b(b08Var, true, true);
            } else {
                int i4 = b08Var.c;
                byte[] bArr = new byte[i4];
                System.arraycopy(b08Var.a, 0, bArr, 0, i4);
                short s2 = frcVar.a;
                int i5 = 5;
                r5f.c(5, b08Var, false);
                int A3 = b08Var.A() + 1;
                be1 be1Var = new be1(b08Var.a);
                int i6 = 3;
                be1Var.n(b08Var.b << 3);
                int i7 = 0;
                while (true) {
                    int i8 = 2;
                    int i9 = 16;
                    int i10 = i6;
                    if (i7 >= A3) {
                        int i11 = 6;
                        int f = be1Var.f(6) + 1;
                        for (int i12 = 0; i12 < f; i12++) {
                            if (be1Var.f(16) != 0) {
                                throw e08.a("placeholder of time domain transforms not zeroed out", null);
                            }
                        }
                        int i13 = 1;
                        int f2 = be1Var.f(6) + 1;
                        int i14 = 0;
                        while (i14 < f2) {
                            int f3 = be1Var.f(i9);
                            if (f3 == 0) {
                                int i15 = 8;
                                be1Var.n(8);
                                be1Var.n(16);
                                be1Var.n(16);
                                be1Var.n(6);
                                be1Var.n(8);
                                int f4 = be1Var.f(4) + 1;
                                int i16 = 0;
                                while (i16 < f4) {
                                    be1Var.n(i15);
                                    i16++;
                                    i15 = 8;
                                }
                            } else {
                                if (f3 != i13) {
                                    throw e08.a("floor type greater than 1 not decodable: " + f3, null);
                                }
                                int f5 = be1Var.f(i5);
                                int[] iArr = new int[f5];
                                int i17 = -1;
                                for (int i18 = 0; i18 < f5; i18++) {
                                    int f6 = be1Var.f(i);
                                    iArr[i18] = f6;
                                    if (f6 > i17) {
                                        i17 = f6;
                                    }
                                }
                                int i19 = i17 + 1;
                                int[] iArr2 = new int[i19];
                                int i20 = 0;
                                while (i20 < i19) {
                                    iArr2[i20] = be1Var.f(i10) + 1;
                                    int f7 = be1Var.f(i8);
                                    if (f7 > 0) {
                                        be1Var.n(8);
                                    }
                                    int i21 = 0;
                                    for (int i22 = 1; i21 < (i22 << f7); i22 = 1) {
                                        be1Var.n(8);
                                        i21++;
                                    }
                                    i20++;
                                    i10 = 3;
                                    i8 = 2;
                                }
                                be1Var.n(i8);
                                int f8 = be1Var.f(4);
                                int i23 = 0;
                                int i24 = 0;
                                for (int i25 = 0; i25 < f5; i25++) {
                                    i23 += iArr2[iArr[i25]];
                                    while (i24 < i23) {
                                        be1Var.n(f8);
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
                        int f9 = be1Var.f(i11) + 1;
                        int i26 = 0;
                        while (i26 < f9) {
                            if (be1Var.f(16) > 2) {
                                throw e08.a("residueType greater than 2 is not decodable", null);
                            }
                            be1Var.n(24);
                            be1Var.n(24);
                            be1Var.n(24);
                            int f10 = be1Var.f(i11) + 1;
                            be1Var.n(8);
                            int[] iArr3 = new int[f10];
                            for (int i27 = 0; i27 < f10; i27++) {
                                iArr3[i27] = ((be1Var.e() ? be1Var.f(5) : 0) << 3) + be1Var.f(3);
                            }
                            for (int i28 = 0; i28 < f10; i28++) {
                                for (int i29 = 0; i29 < 8; i29++) {
                                    if ((iArr3[i28] & (1 << i29)) != 0) {
                                        be1Var.n(8);
                                    }
                                }
                            }
                            i26++;
                            i11 = 6;
                        }
                        int f11 = be1Var.f(i11) + 1;
                        for (int i30 = 0; i30 < f11; i30++) {
                            int f12 = be1Var.f(16);
                            if (f12 != 0) {
                                bid.c("VorbisUtil", "mapping type other than 0 not supported: " + f12);
                            } else {
                                int f13 = be1Var.e() ? be1Var.f(4) + 1 : 1;
                                if (be1Var.e()) {
                                    int f14 = be1Var.f(8) + 1;
                                    for (int i31 = 0; i31 < f14; i31++) {
                                        int i32 = s2 - 1;
                                        be1Var.n(r5f.a(i32));
                                        be1Var.n(r5f.a(i32));
                                    }
                                }
                                if (be1Var.f(2) != 0) {
                                    throw e08.a("to reserved bits must be zero after mapping coupling steps", null);
                                }
                                if (f13 > 1) {
                                    for (int i33 = 0; i33 < s2; i33++) {
                                        be1Var.n(4);
                                    }
                                }
                                for (int i34 = 0; i34 < f13; i34++) {
                                    be1Var.n(8);
                                    be1Var.n(8);
                                    be1Var.n(8);
                                }
                            }
                        }
                        int f15 = be1Var.f(6) + 1;
                        iq5[] iq5VarArr = new iq5[f15];
                        for (int i35 = 0; i35 < f15; i35++) {
                            boolean e = be1Var.e();
                            be1Var.f(16);
                            be1Var.f(16);
                            be1Var.f(8);
                            iq5VarArr[i35] = new iq5((byte) 4, e);
                        }
                        if (!be1Var.e()) {
                            throw e08.a("framing bit after modes not set as expected", null);
                        }
                        hbaVar = new hba(frcVar, r29Var, bArr, iq5VarArr);
                    } else {
                        if (be1Var.f(24) != 5653314) {
                            throw e08.a("expected code book to start with [0x56, 0x43, 0x42] at " + ((be1Var.d << 3) + be1Var.e), null);
                        }
                        int f16 = be1Var.f(16);
                        int f17 = be1Var.f(24);
                        if (be1Var.e()) {
                            be1Var.n(5);
                            for (int i36 = 0; i36 < f17; i36 += be1Var.f(r5f.a(f17 - i36))) {
                            }
                        } else {
                            boolean e2 = be1Var.e();
                            for (int i37 = 0; i37 < f17; i37++) {
                                if (!e2) {
                                    be1Var.n(5);
                                } else if (be1Var.e()) {
                                    be1Var.n(5);
                                }
                            }
                        }
                        int f18 = be1Var.f(4);
                        if (f18 > 2) {
                            throw e08.a("lookup type greater than 2 not decodable: " + f18, null);
                        }
                        if (f18 == 1 || f18 == 2) {
                            be1Var.n(32);
                            be1Var.n(32);
                            int f19 = be1Var.f(4) + 1;
                            be1Var.n(1);
                            be1Var.n((int) ((f18 == 1 ? f16 != 0 ? (long) Math.floor(Math.pow(f17, 1.0d / f16)) : 0L : f16 * f17) * f19));
                        }
                        i7++;
                        i6 = i10;
                    }
                }
            }
        }
        hbaVar = null;
        this.n = hbaVar;
        if (hbaVar == null) {
            return true;
        }
        frc frcVar2 = (frc) hbaVar.a;
        ArrayList arrayList = new ArrayList();
        arrayList.add(frcVar2.g);
        arrayList.add((byte[]) hbaVar.c);
        ch7 a = grc.a(op5.r((String[]) ((r29) hbaVar.b).b));
        hp4 hp4Var = new hp4();
        hp4Var.r = lh7.n("audio/ogg");
        hp4Var.s = lh7.n("audio/vorbis");
        hp4Var.i = frcVar2.d;
        hp4Var.j = frcVar2.c;
        hp4Var.M = frcVar2.a;
        hp4Var.O = frcVar2.b;
        hp4Var.v = arrayList;
        hp4Var.l = a;
        z9bVar.b = new ip4(hp4Var);
        return true;
    }

    @Override // lfb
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
