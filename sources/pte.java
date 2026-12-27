// default package

import java.util.ArrayList;
import java.util.Arrays;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class pte extends pvb {
    public jqa n;
    public int o;
    public boolean p;
    public qte q;
    public h8a r;

    @Override // pvb
    public final void a(long j) {
        this.g = j;
        this.p = j != 0;
        qte qteVar = this.q;
        this.o = qteVar != null ? qteVar.e : 0;
    }

    @Override // pvb
    public final long b(td8 td8Var) {
        if ((td8Var.a[0] & 1) == 1) {
            return -1L;
        }
        jqa jqaVar = this.n;
        jqaVar.getClass();
        byte b = td8Var.a[0];
        qte qteVar = (qte) jqaVar.b;
        n16[] n16VarArr = (n16[]) jqaVar.e;
        int i = n16VarArr[(b >> 1) & (q28.d4 >>> (8 - r9h.a(n16VarArr.length - 1)))].b ? qteVar.f : qteVar.e;
        long j = this.p ? (this.o + i) / 4 : 0;
        byte[] bArr = td8Var.a;
        int length = bArr.length;
        int i2 = td8Var.c + 4;
        if (length < i2) {
            byte[] copyOf = Arrays.copyOf(bArr, i2);
            td8Var.L(copyOf.length, copyOf);
        } else {
            td8Var.M(i2);
        }
        byte[] bArr2 = td8Var.a;
        int i3 = td8Var.c;
        bArr2[i3 - 4] = (byte) (j & 255);
        bArr2[i3 - 3] = (byte) ((j >>> 8) & 255);
        bArr2[i3 - 2] = (byte) ((j >>> 16) & 255);
        bArr2[i3 - 1] = (byte) ((j >>> 24) & 255);
        this.p = true;
        this.o = i;
        return j;
    }

    @Override // pvb
    public final boolean c(td8 td8Var, long j, m7b m7bVar) {
        jqa jqaVar;
        if (this.n != null) {
            ((bx4) m7bVar.b).getClass();
            return false;
        }
        qte qteVar = this.q;
        int i = 4;
        if (qteVar == null) {
            r9h.c(1, td8Var, false);
            td8Var.s();
            int A = td8Var.A();
            int s = td8Var.s();
            int o = td8Var.o();
            int i2 = o <= 0 ? -1 : o;
            int o2 = td8Var.o();
            int i3 = o2 <= 0 ? -1 : o2;
            td8Var.o();
            int A2 = td8Var.A();
            int pow = (int) Math.pow(2.0d, A2 & 15);
            int pow2 = (int) Math.pow(2.0d, (A2 & q28.P3) >> 4);
            td8Var.A();
            this.q = new qte(A, s, i2, i3, pow, pow2, Arrays.copyOf(td8Var.a, td8Var.c));
        } else {
            h8a h8aVar = this.r;
            if (h8aVar == null) {
                this.r = r9h.b(td8Var, true, true);
            } else {
                int i4 = td8Var.c;
                byte[] bArr = new byte[i4];
                System.arraycopy(td8Var.a, 0, bArr, 0, i4);
                short s2 = qteVar.a;
                int i5 = 5;
                r9h.c(5, td8Var, false);
                int A3 = td8Var.A() + 1;
                wg1 wg1Var = new wg1(td8Var.a);
                int i6 = 3;
                wg1Var.n(td8Var.b << 3);
                int i7 = 0;
                while (true) {
                    int i8 = 2;
                    int i9 = i6;
                    int i10 = 16;
                    if (i7 >= A3) {
                        int i11 = 6;
                        int f = wg1Var.f(6) + 1;
                        for (int i12 = 0; i12 < f; i12++) {
                            if (wg1Var.f(16) != 0) {
                                throw wd8.a("placeholder of time domain transforms not zeroed out", null);
                            }
                        }
                        int i13 = 1;
                        int f2 = wg1Var.f(6) + 1;
                        int i14 = 0;
                        while (i14 < f2) {
                            int f3 = wg1Var.f(i10);
                            if (f3 == 0) {
                                int i15 = 8;
                                wg1Var.n(8);
                                wg1Var.n(16);
                                wg1Var.n(16);
                                wg1Var.n(6);
                                wg1Var.n(8);
                                int f4 = wg1Var.f(4) + 1;
                                int i16 = 0;
                                while (i16 < f4) {
                                    wg1Var.n(i15);
                                    i16++;
                                    i15 = 8;
                                }
                            } else {
                                if (f3 != i13) {
                                    throw wd8.a("floor type greater than 1 not decodable: " + f3, null);
                                }
                                int f5 = wg1Var.f(5);
                                int[] iArr = new int[f5];
                                int i17 = -1;
                                for (int i18 = 0; i18 < f5; i18++) {
                                    int f6 = wg1Var.f(4);
                                    iArr[i18] = f6;
                                    if (f6 > i17) {
                                        i17 = f6;
                                    }
                                }
                                int i19 = i17 + 1;
                                int[] iArr2 = new int[i19];
                                int i20 = 0;
                                while (i20 < i19) {
                                    iArr2[i20] = wg1Var.f(i9) + 1;
                                    int f7 = wg1Var.f(i8);
                                    if (f7 > 0) {
                                        wg1Var.n(8);
                                    }
                                    int i21 = i19;
                                    int i22 = 0;
                                    for (int i23 = 1; i22 < (i23 << f7); i23 = 1) {
                                        wg1Var.n(8);
                                        i22++;
                                    }
                                    i20++;
                                    i19 = i21;
                                    i9 = 3;
                                    i8 = 2;
                                }
                                wg1Var.n(i8);
                                int f8 = wg1Var.f(4);
                                int i24 = 0;
                                int i25 = 0;
                                for (int i26 = 0; i26 < f5; i26++) {
                                    i24 += iArr2[iArr[i26]];
                                    while (i25 < i24) {
                                        wg1Var.n(f8);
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
                        int f9 = wg1Var.f(i27) + 1;
                        int i28 = 0;
                        while (i28 < f9) {
                            if (wg1Var.f(16) > 2) {
                                throw wd8.a("residueType greater than 2 is not decodable", null);
                            }
                            wg1Var.n(24);
                            wg1Var.n(24);
                            wg1Var.n(24);
                            int f10 = wg1Var.f(i27) + 1;
                            wg1Var.n(8);
                            int[] iArr3 = new int[f10];
                            for (int i29 = 0; i29 < f10; i29++) {
                                iArr3[i29] = ((wg1Var.e() ? wg1Var.f(5) : 0) << 3) + wg1Var.f(3);
                            }
                            for (int i30 = 0; i30 < f10; i30++) {
                                for (int i31 = 0; i31 < 8; i31++) {
                                    if ((iArr3[i30] & (1 << i31)) != 0) {
                                        wg1Var.n(8);
                                    }
                                }
                            }
                            i28++;
                            i27 = 6;
                        }
                        int f11 = wg1Var.f(i27) + 1;
                        for (int i32 = 0; i32 < f11; i32++) {
                            int f12 = wg1Var.f(16);
                            if (f12 != 0) {
                                flf.d("VorbisUtil", "mapping type other than 0 not supported: " + f12);
                            } else {
                                int f13 = wg1Var.e() ? wg1Var.f(4) + 1 : 1;
                                if (wg1Var.e()) {
                                    int f14 = wg1Var.f(8) + 1;
                                    for (int i33 = 0; i33 < f14; i33++) {
                                        int i34 = s2 - 1;
                                        wg1Var.n(r9h.a(i34));
                                        wg1Var.n(r9h.a(i34));
                                    }
                                }
                                if (wg1Var.f(2) != 0) {
                                    throw wd8.a("to reserved bits must be zero after mapping coupling steps", null);
                                }
                                if (f13 > 1) {
                                    for (int i35 = 0; i35 < s2; i35++) {
                                        wg1Var.n(4);
                                    }
                                }
                                for (int i36 = 0; i36 < f13; i36++) {
                                    wg1Var.n(8);
                                    wg1Var.n(8);
                                    wg1Var.n(8);
                                }
                            }
                        }
                        int f15 = wg1Var.f(6) + 1;
                        n16[] n16VarArr = new n16[f15];
                        for (int i37 = 0; i37 < f15; i37++) {
                            boolean e = wg1Var.e();
                            wg1Var.f(16);
                            wg1Var.f(16);
                            wg1Var.f(8);
                            n16VarArr[i37] = new n16((byte) 4, e);
                        }
                        if (!wg1Var.e()) {
                            throw wd8.a("framing bit after modes not set as expected", null);
                        }
                        jqaVar = new jqa(qteVar, h8aVar, bArr, n16VarArr, false, (byte) 20);
                    } else {
                        if (wg1Var.f(24) != 5653314) {
                            throw wd8.a("expected code book to start with [0x56, 0x43, 0x42] at " + ((wg1Var.d << 3) + wg1Var.e), null);
                        }
                        int f16 = wg1Var.f(16);
                        int f17 = wg1Var.f(24);
                        if (wg1Var.e()) {
                            wg1Var.n(i5);
                            for (int i38 = 0; i38 < f17; i38 += wg1Var.f(r9h.a(f17 - i38))) {
                            }
                        } else {
                            boolean e2 = wg1Var.e();
                            for (int i39 = 0; i39 < f17; i39++) {
                                if (!e2) {
                                    wg1Var.n(i5);
                                } else if (wg1Var.e()) {
                                    wg1Var.n(i5);
                                }
                            }
                        }
                        int f18 = wg1Var.f(i);
                        if (f18 > 2) {
                            throw wd8.a("lookup type greater than 2 not decodable: " + f18, null);
                        }
                        if (f18 == 1 || f18 == 2) {
                            wg1Var.n(32);
                            wg1Var.n(32);
                            int f19 = wg1Var.f(i) + 1;
                            wg1Var.n(1);
                            wg1Var.n((int) ((f18 == 1 ? f16 != 0 ? (long) Math.floor(Math.pow(f17, 1.0d / f16)) : 0L : f17 * f16) * f19));
                        }
                        i7++;
                        i6 = i9;
                        i = 4;
                        i5 = 5;
                    }
                }
            }
        }
        jqaVar = null;
        this.n = jqaVar;
        if (jqaVar == null) {
            return true;
        }
        qte qteVar2 = (qte) jqaVar.b;
        ArrayList arrayList = new ArrayList();
        arrayList.add(qteVar2.g);
        arrayList.add((byte[]) jqaVar.d);
        ys7 a = rte.a(r06.r((String[]) ((h8a) jqaVar.c).b));
        ax4 ax4Var = new ax4();
        ax4Var.r = ht7.n("audio/ogg");
        ax4Var.s = ht7.n("audio/vorbis");
        ax4Var.i = qteVar2.d;
        ax4Var.j = qteVar2.c;
        ax4Var.M = qteVar2.a;
        ax4Var.O = qteVar2.b;
        ax4Var.v = arrayList;
        ax4Var.l = a;
        m7bVar.b = new bx4(ax4Var);
        return true;
    }

    @Override // pvb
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
