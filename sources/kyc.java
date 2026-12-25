// default package

import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class kyc {
    public static final int[] e = {31892, 34236, 39577, 42195, 48118, 51042, 55367, 58893, 63784, 68472, 70749, 76311, 79154, 84390, 87683, 92361, 96236, 102084, 102881, 110507, 110734, 117786, 119615, 126325, 127568, 133589, 136944, 141498, 145311, 150283, 152622, 158308, 161089, 167017};
    public static final kyc[] f = a();
    public final byte a;
    public final int[] b;
    public final v6e[] c;
    public final int d;

    /* JADX WARN: Multi-variable type inference failed */
    public kyc(int i, int[] iArr, v6e... v6eVarArr) {
        this.a = i;
        this.b = iArr;
        this.c = v6eVarArr;
        v6e v6eVar = v6eVarArr[0];
        byte b = v6eVar.a;
        int i2 = 0;
        for (jyc jycVar : (jyc[]) v6eVar.b) {
            i2 += (jycVar.b + b) * jycVar.a;
        }
        this.d = i2;
    }

    public static kyc[] a() {
        int i = 10;
        kyc kycVar = new kyc(1, new int[0], new v6e(7, new jyc[]{new jyc(1, 19)}), new v6e(i, new jyc[]{new jyc(1, 16)}), new v6e(13, new jyc[]{new jyc(1, 13)}), new v6e(17, new jyc[]{new jyc(1, 9)}));
        int i2 = 22;
        kyc kycVar2 = new kyc(2, new int[]{6, 18}, new v6e(i, new jyc[]{new jyc(1, 34)}), new v6e(16, new jyc[]{new jyc(1, 28)}), new v6e(i2, new jyc[]{new jyc(1, 22)}), new v6e(28, new jyc[]{new jyc(1, 16)}));
        int i3 = 26;
        kyc kycVar3 = new kyc(3, new int[]{6, 22}, new v6e(15, new jyc[]{new jyc(1, 55)}), new v6e(i3, new jyc[]{new jyc(1, 44)}), new v6e(18, new jyc[]{new jyc(2, 17)}), new v6e(i2, new jyc[]{new jyc(2, 13)}));
        kyc kycVar4 = new kyc(4, new int[]{6, 26}, new v6e(20, new jyc[]{new jyc(1, 80)}), new v6e(18, new jyc[]{new jyc(2, 32)}), new v6e(i3, new jyc[]{new jyc(2, 24)}), new v6e(16, new jyc[]{new jyc(4, 9)}));
        kyc kycVar5 = new kyc(5, new int[]{6, 30}, new v6e(i3, new jyc[]{new jyc(1, v28.s1)}), new v6e(24, new jyc[]{new jyc(2, 43)}), new v6e(18, new jyc[]{new jyc(2, 15), new jyc(2, 16)}), new v6e(22, new jyc[]{new jyc(2, 11), new jyc(2, 12)}));
        kyc kycVar6 = new kyc(6, new int[]{6, 34}, new v6e(18, new jyc[]{new jyc(2, 68)}), new v6e(16, new jyc[]{new jyc(4, 27)}), new v6e(24, new jyc[]{new jyc(4, 19)}), new v6e(28, new jyc[]{new jyc(4, 15)}));
        kyc kycVar7 = new kyc(7, new int[]{6, 22, 38}, new v6e(20, new jyc[]{new jyc(2, 78)}), new v6e(18, new jyc[]{new jyc(4, 31)}), new v6e(18, new jyc[]{new jyc(2, 14), new jyc(4, 15)}), new v6e(26, new jyc[]{new jyc(4, 13), new jyc(1, 14)}));
        int i4 = 22;
        kyc kycVar8 = new kyc(8, new int[]{6, 24, 42}, new v6e(24, new jyc[]{new jyc(2, 97)}), new v6e(i4, new jyc[]{new jyc(2, 38), new jyc(2, 39)}), new v6e(i4, new jyc[]{new jyc(4, 18), new jyc(2, 19)}), new v6e(26, new jyc[]{new jyc(4, 14), new jyc(2, 15)}));
        kyc kycVar9 = new kyc(9, new int[]{6, 26, 46}, new v6e(30, new jyc[]{new jyc(2, v28.A1)}), new v6e(22, new jyc[]{new jyc(3, 36), new jyc(2, 37)}), new v6e(20, new jyc[]{new jyc(4, 16), new jyc(4, 17)}), new v6e(24, new jyc[]{new jyc(4, 12), new jyc(4, 13)}));
        kyc kycVar10 = new kyc(10, new int[]{6, 28, 50}, new v6e(18, new jyc[]{new jyc(2, 68), new jyc(2, 69)}), new v6e(26, new jyc[]{new jyc(4, 43), new jyc(1, 44)}), new v6e(24, new jyc[]{new jyc(6, 19), new jyc(2, 20)}), new v6e(28, new jyc[]{new jyc(6, 15), new jyc(2, 16)}));
        kyc kycVar11 = new kyc(11, new int[]{6, 30, 54}, new v6e(20, new jyc[]{new jyc(4, 81)}), new v6e(30, new jyc[]{new jyc(1, 50), new jyc(4, 51)}), new v6e(28, new jyc[]{new jyc(4, 22), new jyc(4, 23)}), new v6e(24, new jyc[]{new jyc(3, 12), new jyc(8, 13)}));
        kyc kycVar12 = new kyc(12, new int[]{6, 32, 58}, new v6e(24, new jyc[]{new jyc(2, 92), new jyc(2, 93)}), new v6e(22, new jyc[]{new jyc(6, 36), new jyc(2, 37)}), new v6e(26, new jyc[]{new jyc(4, 20), new jyc(6, 21)}), new v6e(28, new jyc[]{new jyc(7, 14), new jyc(4, 15)}));
        kyc kycVar13 = new kyc(13, new int[]{6, 34, 62}, new v6e(26, new jyc[]{new jyc(4, v28.r1)}), new v6e(22, new jyc[]{new jyc(8, 37), new jyc(1, 38)}), new v6e(24, new jyc[]{new jyc(8, 20), new jyc(4, 21)}), new v6e(22, new jyc[]{new jyc(12, 11), new jyc(4, 12)}));
        kyc kycVar14 = new kyc(14, new int[]{6, 26, 46, 66}, new v6e(30, new jyc[]{new jyc(3, v28.z1), new jyc(1, v28.A1)}), new v6e(24, new jyc[]{new jyc(4, 40), new jyc(5, 41)}), new v6e(20, new jyc[]{new jyc(11, 16), new jyc(5, 17)}), new v6e(24, new jyc[]{new jyc(11, 12), new jyc(5, 13)}));
        kyc kycVar15 = new kyc(15, new int[]{6, 26, 48, 70}, new v6e(22, new jyc[]{new jyc(5, 87), new jyc(1, 88)}), new v6e(24, new jyc[]{new jyc(5, 41), new jyc(5, 42)}), new v6e(30, new jyc[]{new jyc(5, 24), new jyc(7, 25)}), new v6e(24, new jyc[]{new jyc(11, 12), new jyc(7, 13)}));
        kyc kycVar16 = new kyc(16, new int[]{6, 26, 50, 74}, new v6e(24, new jyc[]{new jyc(5, 98), new jyc(1, 99)}), new v6e(28, new jyc[]{new jyc(7, 45), new jyc(3, 46)}), new v6e(24, new jyc[]{new jyc(15, 19), new jyc(2, 20)}), new v6e(30, new jyc[]{new jyc(3, 15), new jyc(13, 16)}));
        kyc kycVar17 = new kyc(17, new int[]{6, 30, 54, 78}, new v6e(28, new jyc[]{new jyc(1, v28.r1), new jyc(5, v28.s1)}), new v6e(28, new jyc[]{new jyc(10, 46), new jyc(1, 47)}), new v6e(28, new jyc[]{new jyc(1, 22), new jyc(15, 23)}), new v6e(28, new jyc[]{new jyc(2, 14), new jyc(17, 15)}));
        kyc kycVar18 = new kyc(18, new int[]{6, 30, 56, 82}, new v6e(30, new jyc[]{new jyc(5, v28.E1), new jyc(1, v28.F1)}), new v6e(26, new jyc[]{new jyc(9, 43), new jyc(4, 44)}), new v6e(28, new jyc[]{new jyc(17, 22), new jyc(1, 23)}), new v6e(28, new jyc[]{new jyc(2, 14), new jyc(19, 15)}));
        kyc kycVar19 = new kyc(19, new int[]{6, 30, 58, 86}, new v6e(28, new jyc[]{new jyc(3, v28.x1), new jyc(4, v28.y1)}), new v6e(26, new jyc[]{new jyc(3, 44), new jyc(11, 45)}), new v6e(26, new jyc[]{new jyc(17, 21), new jyc(4, 22)}), new v6e(26, new jyc[]{new jyc(9, 13), new jyc(16, 14)}));
        int i5 = 28;
        kyc kycVar20 = new kyc(20, new int[]{6, 34, 62, 90}, new v6e(28, new jyc[]{new jyc(3, v28.r1), new jyc(5, v28.s1)}), new v6e(26, new jyc[]{new jyc(3, 41), new jyc(13, 42)}), new v6e(30, new jyc[]{new jyc(15, 24), new jyc(5, 25)}), new v6e(i5, new jyc[]{new jyc(15, 15), new jyc(10, 16)}));
        kyc kycVar21 = new kyc(21, new int[]{6, 28, 50, 72, 94}, new v6e(i5, new jyc[]{new jyc(4, v28.A1), new jyc(4, v28.B1)}), new v6e(26, new jyc[]{new jyc(17, 42)}), new v6e(28, new jyc[]{new jyc(17, 22), new jyc(6, 23)}), new v6e(30, new jyc[]{new jyc(19, 16), new jyc(6, 17)}));
        int i6 = 28;
        int i7 = 28;
        return new kyc[]{kycVar, kycVar2, kycVar3, kycVar4, kycVar5, kycVar6, kycVar7, kycVar8, kycVar9, kycVar10, kycVar11, kycVar12, kycVar13, kycVar14, kycVar15, kycVar16, kycVar17, kycVar18, kycVar19, kycVar20, kycVar21, new kyc(22, new int[]{6, 26, 50, 74, 98}, new v6e(i6, new jyc[]{new jyc(2, v28.v1), new jyc(7, v28.w1)}), new v6e(i6, new jyc[]{new jyc(17, 46)}), new v6e(30, new jyc[]{new jyc(7, 24), new jyc(16, 25)}), new v6e(24, new jyc[]{new jyc(34, 13)})), new kyc(23, new int[]{6, 30, 54, 78, v28.m1}, new v6e(30, new jyc[]{new jyc(4, v28.F1), new jyc(5, v28.G1)}), new v6e(28, new jyc[]{new jyc(4, 47), new jyc(14, 48)}), new v6e(30, new jyc[]{new jyc(11, 24), new jyc(14, 25)}), new v6e(30, new jyc[]{new jyc(16, 15), new jyc(14, 16)})), new kyc(24, new int[]{6, 28, 54, 80, v28.q1}, new v6e(30, new jyc[]{new jyc(6, v28.B1), new jyc(4, v28.C1)}), new v6e(28, new jyc[]{new jyc(6, 45), new jyc(14, 46)}), new v6e(30, new jyc[]{new jyc(11, 24), new jyc(16, 25)}), new v6e(30, new jyc[]{new jyc(30, 16), new jyc(2, 17)})), new kyc(25, new int[]{6, 32, 58, 84, v28.u1}, new v6e(26, new jyc[]{new jyc(8, v28.q1), new jyc(4, v28.r1)}), new v6e(28, new jyc[]{new jyc(8, 47), new jyc(13, 48)}), new v6e(30, new jyc[]{new jyc(7, 24), new jyc(22, 25)}), new v6e(30, new jyc[]{new jyc(22, 15), new jyc(13, 16)})), new kyc(26, new int[]{6, 30, 58, 86, v28.y1}, new v6e(i7, new jyc[]{new jyc(10, v28.y1), new jyc(2, v28.z1)}), new v6e(i7, new jyc[]{new jyc(19, 46), new jyc(4, 47)}), new v6e(28, new jyc[]{new jyc(28, 22), new jyc(6, 23)}), new v6e(30, new jyc[]{new jyc(33, 16), new jyc(4, 17)})), new kyc(27, new int[]{6, 34, 62, 90, v28.C1}, new v6e(30, new jyc[]{new jyc(8, v28.G1), new jyc(4, 123)}), new v6e(28, new jyc[]{new jyc(22, 45), new jyc(3, 46)}), new v6e(30, new jyc[]{new jyc(8, 23), new jyc(26, 24)}), new v6e(30, new jyc[]{new jyc(12, 15), new jyc(28, 16)})), new kyc(28, new int[]{6, 26, 50, 74, 98, v28.G1}, new v6e(30, new jyc[]{new jyc(3, v28.B1), new jyc(10, v28.C1)}), new v6e(28, new jyc[]{new jyc(3, 45), new jyc(23, 46)}), new v6e(30, new jyc[]{new jyc(4, 24), new jyc(31, 25)}), new v6e(30, new jyc[]{new jyc(11, 15), new jyc(31, 16)})), new kyc(29, new int[]{6, 30, 54, 78, v28.m1, v28.J1}, new v6e(30, new jyc[]{new jyc(7, v28.A1), new jyc(7, v28.B1)}), new v6e(28, new jyc[]{new jyc(21, 45), new jyc(7, 46)}), new v6e(30, new jyc[]{new jyc(1, 23), new jyc(37, 24)}), new v6e(30, new jyc[]{new jyc(19, 15), new jyc(26, 16)})), new kyc(30, new int[]{6, 26, 52, 78, v28.o1, v28.N1}, new v6e(30, new jyc[]{new jyc(5, v28.z1), new jyc(10, v28.A1)}), new v6e(28, new jyc[]{new jyc(19, 47), new jyc(10, 48)}), new v6e(30, new jyc[]{new jyc(15, 24), new jyc(25, 25)}), new v6e(30, new jyc[]{new jyc(23, 15), new jyc(25, 16)})), new kyc(31, new int[]{6, 30, 56, 82, v28.s1, v28.R1}, new v6e(30, new jyc[]{new jyc(13, v28.z1), new jyc(3, v28.A1)}), new v6e(28, new jyc[]{new jyc(2, 46), new jyc(29, 47)}), new v6e(30, new jyc[]{new jyc(42, 24), new jyc(1, 25)}), new v6e(30, new jyc[]{new jyc(23, 15), new jyc(28, 16)})), new kyc(32, new int[]{6, 34, 60, 86, v28.w1, v28.T1}, new v6e(30, new jyc[]{new jyc(17, v28.z1)}), new v6e(28, new jyc[]{new jyc(10, 46), new jyc(23, 47)}), new v6e(30, new jyc[]{new jyc(10, 24), new jyc(35, 25)}), new v6e(30, new jyc[]{new jyc(19, 15), new jyc(35, 16)})), new kyc(33, new int[]{6, 30, 58, 86, v28.y1, v28.X1}, new v6e(30, new jyc[]{new jyc(17, v28.z1), new jyc(1, v28.A1)}), new v6e(28, new jyc[]{new jyc(14, 46), new jyc(21, 47)}), new v6e(30, new jyc[]{new jyc(29, 24), new jyc(19, 25)}), new v6e(30, new jyc[]{new jyc(11, 15), new jyc(46, 16)})), new kyc(34, new int[]{6, 34, 62, 90, v28.C1, v28.b2}, new v6e(30, new jyc[]{new jyc(13, v28.z1), new jyc(6, v28.A1)}), new v6e(28, new jyc[]{new jyc(14, 46), new jyc(23, 47)}), new v6e(30, new jyc[]{new jyc(44, 24), new jyc(7, 25)}), new v6e(30, new jyc[]{new jyc(59, 16), new jyc(1, 17)})), new kyc(35, new int[]{6, 30, 54, 78, v28.m1, v28.J1, v28.f2}, new v6e(30, new jyc[]{new jyc(12, v28.F1), new jyc(7, v28.G1)}), new v6e(28, new jyc[]{new jyc(12, 47), new jyc(26, 48)}), new v6e(30, new jyc[]{new jyc(39, 24), new jyc(14, 25)}), new v6e(30, new jyc[]{new jyc(22, 15), new jyc(41, 16)})), new kyc(36, new int[]{6, 24, 50, 76, v28.m1, 128, v28.j2}, new v6e(30, new jyc[]{new jyc(6, v28.F1), new jyc(14, v28.G1)}), new v6e(28, new jyc[]{new jyc(6, 47), new jyc(34, 48)}), new v6e(30, new jyc[]{new jyc(46, 24), new jyc(10, 25)}), new v6e(30, new jyc[]{new jyc(2, 15), new jyc(64, 16)})), new kyc(37, new int[]{6, 28, 54, 80, v28.q1, v28.P1, v28.n2}, new v6e(30, new jyc[]{new jyc(17, v28.G1), new jyc(4, 123)}), new v6e(28, new jyc[]{new jyc(29, 46), new jyc(14, 47)}), new v6e(30, new jyc[]{new jyc(49, 24), new jyc(10, 25)}), new v6e(30, new jyc[]{new jyc(24, 15), new jyc(46, 16)})), new kyc(38, new int[]{6, 32, 58, 84, v28.u1, 136, v28.r2}, new v6e(30, new jyc[]{new jyc(4, v28.G1), new jyc(18, 123)}), new v6e(28, new jyc[]{new jyc(13, 46), new jyc(32, 47)}), new v6e(30, new jyc[]{new jyc(48, 24), new jyc(14, 25)}), new v6e(30, new jyc[]{new jyc(42, 15), new jyc(32, 16)})), new kyc(39, new int[]{6, 26, 54, 82, v28.u1, v28.T1, v28.v2}, new v6e(30, new jyc[]{new jyc(20, v28.B1), new jyc(4, v28.C1)}), new v6e(28, new jyc[]{new jyc(40, 47), new jyc(7, 48)}), new v6e(30, new jyc[]{new jyc(43, 24), new jyc(22, 25)}), new v6e(30, new jyc[]{new jyc(10, 15), new jyc(67, 16)})), new kyc(40, new int[]{6, 30, 58, 86, v28.y1, v28.X1, v28.z2}, new v6e(30, new jyc[]{new jyc(19, v28.C1), new jyc(6, v28.D1)}), new v6e(28, new jyc[]{new jyc(18, 47), new jyc(31, 48)}), new v6e(30, new jyc[]{new jyc(34, 24), new jyc(34, 25)}), new v6e(30, new jyc[]{new jyc(20, 15), new jyc(61, 16)}))};
    }

    public static kyc b(int i) {
        int i2 = ConnectionsManager.DEFAULT_DATACENTER_ID;
        int i3 = 0;
        for (int i4 = 0; i4 < 34; i4++) {
            int i5 = e[i4];
            if (i5 == i) {
                return c(i4 + 7);
            }
            int bitCount = Integer.bitCount(i5 ^ i);
            if (bitCount < i2) {
                i3 = i4 + 7;
                i2 = bitCount;
            }
        }
        if (i2 <= 3) {
            return c(i3);
        }
        return null;
    }

    public static kyc c(int i) {
        if (i >= 1 && i <= 40) {
            return f[i - 1];
        }
        qe8.d();
        return null;
    }

    public final String toString() {
        return String.valueOf((int) this.a);
    }
}
