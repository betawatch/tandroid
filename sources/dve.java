// default package

import java.util.ArrayList;
import java.util.Arrays;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class dve extends nwb {
    public ira n;
    public int o;
    public boolean p;
    public eve q;
    public g9a r;

    @Override // nwb
    public final void a(long j) {
        this.g = j;
        this.p = j != 0;
        eve eveVar = this.q;
        this.o = eveVar != null ? eveVar.e : 0;
    }

    @Override // nwb
    public final long b(te8 te8Var) {
        if ((te8Var.a[0] & 1) == 1) {
            return -1L;
        }
        ira iraVar = this.n;
        iraVar.getClass();
        byte b = te8Var.a[0];
        eve eveVar = (eve) iraVar.b;
        p16[] p16VarArr = (p16[]) iraVar.e;
        int i = p16VarArr[(b >> 1) & (e38.d4 >>> (8 - dbh.a(p16VarArr.length - 1)))].b ? eveVar.f : eveVar.e;
        long j = this.p ? (this.o + i) / 4 : 0;
        byte[] bArr = te8Var.a;
        int length = bArr.length;
        int i2 = te8Var.c + 4;
        if (length < i2) {
            byte[] copyOf = Arrays.copyOf(bArr, i2);
            te8Var.L(copyOf.length, copyOf);
        } else {
            te8Var.M(i2);
        }
        byte[] bArr2 = te8Var.a;
        int i3 = te8Var.c;
        bArr2[i3 - 4] = (byte) (j & 255);
        bArr2[i3 - 3] = (byte) ((j >>> 8) & 255);
        bArr2[i3 - 2] = (byte) ((j >>> 16) & 255);
        bArr2[i3 - 1] = (byte) ((j >>> 24) & 255);
        this.p = true;
        this.o = i;
        return j;
    }

    @Override // nwb
    public final boolean c(te8 te8Var, long j, l8b l8bVar) {
        ira iraVar;
        if (this.n != null) {
            ((cx4) l8bVar.b).getClass();
            return false;
        }
        eve eveVar = this.q;
        int i = 4;
        if (eveVar == null) {
            dbh.c(1, te8Var, false);
            te8Var.s();
            int A = te8Var.A();
            int s = te8Var.s();
            int o = te8Var.o();
            int i2 = o <= 0 ? -1 : o;
            int o2 = te8Var.o();
            int i3 = o2 <= 0 ? -1 : o2;
            te8Var.o();
            int A2 = te8Var.A();
            int pow = (int) Math.pow(2.0d, A2 & 15);
            int pow2 = (int) Math.pow(2.0d, (A2 & 240) >> 4);
            te8Var.A();
            this.q = new eve(A, s, i2, i3, pow, pow2, Arrays.copyOf(te8Var.a, te8Var.c));
        } else {
            g9a g9aVar = this.r;
            if (g9aVar == null) {
                this.r = dbh.b(te8Var, true, true);
            } else {
                int i4 = te8Var.c;
                byte[] bArr = new byte[i4];
                System.arraycopy(te8Var.a, 0, bArr, 0, i4);
                short s2 = eveVar.a;
                int i5 = 5;
                dbh.c(5, te8Var, false);
                int A3 = te8Var.A() + 1;
                xg1 xg1Var = new xg1(te8Var.a);
                int i6 = 3;
                xg1Var.n(te8Var.b << 3);
                int i7 = 0;
                while (true) {
                    int i8 = 2;
                    int i9 = i6;
                    int i10 = 16;
                    if (i7 >= A3) {
                        int i11 = 6;
                        int f = xg1Var.f(6) + 1;
                        for (int i12 = 0; i12 < f; i12++) {
                            if (xg1Var.f(16) != 0) {
                                throw we8.a("placeholder of time domain transforms not zeroed out", null);
                            }
                        }
                        int i13 = 1;
                        int f2 = xg1Var.f(6) + 1;
                        int i14 = 0;
                        while (i14 < f2) {
                            int f3 = xg1Var.f(i10);
                            if (f3 == 0) {
                                int i15 = 8;
                                xg1Var.n(8);
                                xg1Var.n(16);
                                xg1Var.n(16);
                                xg1Var.n(6);
                                xg1Var.n(8);
                                int f4 = xg1Var.f(4) + 1;
                                int i16 = 0;
                                while (i16 < f4) {
                                    xg1Var.n(i15);
                                    i16++;
                                    i15 = 8;
                                }
                            } else {
                                if (f3 != i13) {
                                    throw we8.a("floor type greater than 1 not decodable: " + f3, null);
                                }
                                int f5 = xg1Var.f(5);
                                int[] iArr = new int[f5];
                                int i17 = -1;
                                for (int i18 = 0; i18 < f5; i18++) {
                                    int f6 = xg1Var.f(4);
                                    iArr[i18] = f6;
                                    if (f6 > i17) {
                                        i17 = f6;
                                    }
                                }
                                int i19 = i17 + 1;
                                int[] iArr2 = new int[i19];
                                int i20 = 0;
                                while (i20 < i19) {
                                    iArr2[i20] = xg1Var.f(i9) + 1;
                                    int f7 = xg1Var.f(i8);
                                    if (f7 > 0) {
                                        xg1Var.n(8);
                                    }
                                    int i21 = i19;
                                    int i22 = 0;
                                    for (int i23 = 1; i22 < (i23 << f7); i23 = 1) {
                                        xg1Var.n(8);
                                        i22++;
                                    }
                                    i20++;
                                    i19 = i21;
                                    i9 = 3;
                                    i8 = 2;
                                }
                                xg1Var.n(i8);
                                int f8 = xg1Var.f(4);
                                int i24 = 0;
                                int i25 = 0;
                                for (int i26 = 0; i26 < f5; i26++) {
                                    i24 += iArr2[iArr[i26]];
                                    while (i25 < i24) {
                                        xg1Var.n(f8);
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
                        int f9 = xg1Var.f(i27) + 1;
                        int i28 = 0;
                        while (i28 < f9) {
                            if (xg1Var.f(16) > 2) {
                                throw we8.a("residueType greater than 2 is not decodable", null);
                            }
                            xg1Var.n(24);
                            xg1Var.n(24);
                            xg1Var.n(24);
                            int f10 = xg1Var.f(i27) + 1;
                            xg1Var.n(8);
                            int[] iArr3 = new int[f10];
                            for (int i29 = 0; i29 < f10; i29++) {
                                iArr3[i29] = ((xg1Var.e() ? xg1Var.f(5) : 0) << 3) + xg1Var.f(3);
                            }
                            for (int i30 = 0; i30 < f10; i30++) {
                                for (int i31 = 0; i31 < 8; i31++) {
                                    if ((iArr3[i30] & (1 << i31)) != 0) {
                                        xg1Var.n(8);
                                    }
                                }
                            }
                            i28++;
                            i27 = 6;
                        }
                        int f11 = xg1Var.f(i27) + 1;
                        for (int i32 = 0; i32 < f11; i32++) {
                            int f12 = xg1Var.f(16);
                            if (f12 != 0) {
                                rmf.d("VorbisUtil", "mapping type other than 0 not supported: " + f12);
                            } else {
                                int f13 = xg1Var.e() ? xg1Var.f(4) + 1 : 1;
                                if (xg1Var.e()) {
                                    int f14 = xg1Var.f(8) + 1;
                                    for (int i33 = 0; i33 < f14; i33++) {
                                        int i34 = s2 - 1;
                                        xg1Var.n(dbh.a(i34));
                                        xg1Var.n(dbh.a(i34));
                                    }
                                }
                                if (xg1Var.f(2) != 0) {
                                    throw we8.a("to reserved bits must be zero after mapping coupling steps", null);
                                }
                                if (f13 > 1) {
                                    for (int i35 = 0; i35 < s2; i35++) {
                                        xg1Var.n(4);
                                    }
                                }
                                for (int i36 = 0; i36 < f13; i36++) {
                                    xg1Var.n(8);
                                    xg1Var.n(8);
                                    xg1Var.n(8);
                                }
                            }
                        }
                        int f15 = xg1Var.f(6) + 1;
                        p16[] p16VarArr = new p16[f15];
                        for (int i37 = 0; i37 < f15; i37++) {
                            boolean e = xg1Var.e();
                            xg1Var.f(16);
                            xg1Var.f(16);
                            xg1Var.f(8);
                            p16VarArr[i37] = new p16((byte) 4, e);
                        }
                        if (!xg1Var.e()) {
                            throw we8.a("framing bit after modes not set as expected", null);
                        }
                        iraVar = new ira(eveVar, g9aVar, bArr, p16VarArr, false, (byte) 20);
                    } else {
                        if (xg1Var.f(24) != 5653314) {
                            throw we8.a("expected code book to start with [0x56, 0x43, 0x42] at " + ((xg1Var.d << 3) + xg1Var.e), null);
                        }
                        int f16 = xg1Var.f(16);
                        int f17 = xg1Var.f(24);
                        if (xg1Var.e()) {
                            xg1Var.n(i5);
                            for (int i38 = 0; i38 < f17; i38 += xg1Var.f(dbh.a(f17 - i38))) {
                            }
                        } else {
                            boolean e2 = xg1Var.e();
                            for (int i39 = 0; i39 < f17; i39++) {
                                if (!e2) {
                                    xg1Var.n(i5);
                                } else if (xg1Var.e()) {
                                    xg1Var.n(i5);
                                }
                            }
                        }
                        int f18 = xg1Var.f(i);
                        if (f18 > 2) {
                            throw we8.a("lookup type greater than 2 not decodable: " + f18, null);
                        }
                        if (f18 == 1 || f18 == 2) {
                            xg1Var.n(32);
                            xg1Var.n(32);
                            int f19 = xg1Var.f(i) + 1;
                            xg1Var.n(1);
                            xg1Var.n((int) ((f18 == 1 ? f16 != 0 ? (long) Math.floor(Math.pow(f17, 1.0d / f16)) : 0L : f17 * f16) * f19));
                        }
                        i7++;
                        i6 = i9;
                        i = 4;
                        i5 = 5;
                    }
                }
            }
        }
        iraVar = null;
        this.n = iraVar;
        if (iraVar == null) {
            return true;
        }
        eve eveVar2 = (eve) iraVar.b;
        ArrayList arrayList = new ArrayList();
        arrayList.add(eveVar2.g);
        arrayList.add((byte[]) iraVar.d);
        mt7 a = fve.a(t06.r((String[]) ((g9a) iraVar.c).b));
        bx4 bx4Var = new bx4();
        bx4Var.r = vt7.n("audio/ogg");
        bx4Var.s = vt7.n("audio/vorbis");
        bx4Var.i = eveVar2.d;
        bx4Var.j = eveVar2.c;
        bx4Var.M = eveVar2.a;
        bx4Var.O = eveVar2.b;
        bx4Var.v = arrayList;
        bx4Var.l = a;
        l8bVar.b = new cx4(bx4Var);
        return true;
    }

    @Override // nwb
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
