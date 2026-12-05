// default package

import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class nlc {
    public static final int[] e = {31892, 34236, 39577, 42195, 48118, 51042, 55367, 58893, 63784, 68472, 70749, 76311, 79154, 84390, 87683, 92361, 96236, 102084, 102881, 110507, 110734, 117786, 119615, 126325, 127568, 133589, 136944, 141498, 145311, 150283, 152622, 158308, 161089, 167017};
    public static final nlc[] f = a();
    public final byte a;
    public final int[] b;
    public final dj0[] c;
    public final int d;

    /* JADX WARN: Multi-variable type inference failed */
    public nlc(int i, int[] iArr, dj0... dj0VarArr) {
        this.a = i;
        this.b = iArr;
        this.c = dj0VarArr;
        dj0 dj0Var = dj0VarArr[0];
        byte b = dj0Var.a;
        int i2 = 0;
        for (mlc mlcVar : (mlc[]) dj0Var.b) {
            i2 += (mlcVar.b + b) * mlcVar.a;
        }
        this.d = i2;
    }

    public static nlc[] a() {
        int i = 10;
        nlc nlcVar = new nlc(1, new int[0], new dj0(7, new mlc[]{new mlc(1, 19)}), new dj0(i, new mlc[]{new mlc(1, 16)}), new dj0(13, new mlc[]{new mlc(1, 13)}), new dj0(17, new mlc[]{new mlc(1, 9)}));
        int i2 = 22;
        nlc nlcVar2 = new nlc(2, new int[]{6, 18}, new dj0(i, new mlc[]{new mlc(1, 34)}), new dj0(16, new mlc[]{new mlc(1, 28)}), new dj0(i2, new mlc[]{new mlc(1, 22)}), new dj0(28, new mlc[]{new mlc(1, 16)}));
        int i3 = 26;
        nlc nlcVar3 = new nlc(3, new int[]{6, 22}, new dj0(15, new mlc[]{new mlc(1, 55)}), new dj0(i3, new mlc[]{new mlc(1, 44)}), new dj0(18, new mlc[]{new mlc(2, 17)}), new dj0(i2, new mlc[]{new mlc(2, 13)}));
        nlc nlcVar4 = new nlc(4, new int[]{6, 26}, new dj0(20, new mlc[]{new mlc(1, 80)}), new dj0(18, new mlc[]{new mlc(2, 32)}), new dj0(i3, new mlc[]{new mlc(2, 24)}), new dj0(16, new mlc[]{new mlc(4, 9)}));
        nlc nlcVar5 = new nlc(5, new int[]{6, 30}, new dj0(i3, new mlc[]{new mlc(1, rt7.s1)}), new dj0(24, new mlc[]{new mlc(2, 43)}), new dj0(18, new mlc[]{new mlc(2, 15), new mlc(2, 16)}), new dj0(22, new mlc[]{new mlc(2, 11), new mlc(2, 12)}));
        nlc nlcVar6 = new nlc(6, new int[]{6, 34}, new dj0(18, new mlc[]{new mlc(2, 68)}), new dj0(16, new mlc[]{new mlc(4, 27)}), new dj0(24, new mlc[]{new mlc(4, 19)}), new dj0(28, new mlc[]{new mlc(4, 15)}));
        nlc nlcVar7 = new nlc(7, new int[]{6, 22, 38}, new dj0(20, new mlc[]{new mlc(2, 78)}), new dj0(18, new mlc[]{new mlc(4, 31)}), new dj0(18, new mlc[]{new mlc(2, 14), new mlc(4, 15)}), new dj0(26, new mlc[]{new mlc(4, 13), new mlc(1, 14)}));
        int i4 = 22;
        nlc nlcVar8 = new nlc(8, new int[]{6, 24, 42}, new dj0(24, new mlc[]{new mlc(2, 97)}), new dj0(i4, new mlc[]{new mlc(2, 38), new mlc(2, 39)}), new dj0(i4, new mlc[]{new mlc(4, 18), new mlc(2, 19)}), new dj0(26, new mlc[]{new mlc(4, 14), new mlc(2, 15)}));
        nlc nlcVar9 = new nlc(9, new int[]{6, 26, 46}, new dj0(30, new mlc[]{new mlc(2, rt7.A1)}), new dj0(22, new mlc[]{new mlc(3, 36), new mlc(2, 37)}), new dj0(20, new mlc[]{new mlc(4, 16), new mlc(4, 17)}), new dj0(24, new mlc[]{new mlc(4, 12), new mlc(4, 13)}));
        nlc nlcVar10 = new nlc(10, new int[]{6, 28, 50}, new dj0(18, new mlc[]{new mlc(2, 68), new mlc(2, 69)}), new dj0(26, new mlc[]{new mlc(4, 43), new mlc(1, 44)}), new dj0(24, new mlc[]{new mlc(6, 19), new mlc(2, 20)}), new dj0(28, new mlc[]{new mlc(6, 15), new mlc(2, 16)}));
        nlc nlcVar11 = new nlc(11, new int[]{6, 30, 54}, new dj0(20, new mlc[]{new mlc(4, 81)}), new dj0(30, new mlc[]{new mlc(1, 50), new mlc(4, 51)}), new dj0(28, new mlc[]{new mlc(4, 22), new mlc(4, 23)}), new dj0(24, new mlc[]{new mlc(3, 12), new mlc(8, 13)}));
        nlc nlcVar12 = new nlc(12, new int[]{6, 32, 58}, new dj0(24, new mlc[]{new mlc(2, 92), new mlc(2, 93)}), new dj0(22, new mlc[]{new mlc(6, 36), new mlc(2, 37)}), new dj0(26, new mlc[]{new mlc(4, 20), new mlc(6, 21)}), new dj0(28, new mlc[]{new mlc(7, 14), new mlc(4, 15)}));
        nlc nlcVar13 = new nlc(13, new int[]{6, 34, 62}, new dj0(26, new mlc[]{new mlc(4, rt7.r1)}), new dj0(22, new mlc[]{new mlc(8, 37), new mlc(1, 38)}), new dj0(24, new mlc[]{new mlc(8, 20), new mlc(4, 21)}), new dj0(22, new mlc[]{new mlc(12, 11), new mlc(4, 12)}));
        nlc nlcVar14 = new nlc(14, new int[]{6, 26, 46, 66}, new dj0(30, new mlc[]{new mlc(3, rt7.z1), new mlc(1, rt7.A1)}), new dj0(24, new mlc[]{new mlc(4, 40), new mlc(5, 41)}), new dj0(20, new mlc[]{new mlc(11, 16), new mlc(5, 17)}), new dj0(24, new mlc[]{new mlc(11, 12), new mlc(5, 13)}));
        nlc nlcVar15 = new nlc(15, new int[]{6, 26, 48, 70}, new dj0(22, new mlc[]{new mlc(5, 87), new mlc(1, 88)}), new dj0(24, new mlc[]{new mlc(5, 41), new mlc(5, 42)}), new dj0(30, new mlc[]{new mlc(5, 24), new mlc(7, 25)}), new dj0(24, new mlc[]{new mlc(11, 12), new mlc(7, 13)}));
        nlc nlcVar16 = new nlc(16, new int[]{6, 26, 50, 74}, new dj0(24, new mlc[]{new mlc(5, 98), new mlc(1, 99)}), new dj0(28, new mlc[]{new mlc(7, 45), new mlc(3, 46)}), new dj0(24, new mlc[]{new mlc(15, 19), new mlc(2, 20)}), new dj0(30, new mlc[]{new mlc(3, 15), new mlc(13, 16)}));
        nlc nlcVar17 = new nlc(17, new int[]{6, 30, 54, 78}, new dj0(28, new mlc[]{new mlc(1, rt7.r1), new mlc(5, rt7.s1)}), new dj0(28, new mlc[]{new mlc(10, 46), new mlc(1, 47)}), new dj0(28, new mlc[]{new mlc(1, 22), new mlc(15, 23)}), new dj0(28, new mlc[]{new mlc(2, 14), new mlc(17, 15)}));
        nlc nlcVar18 = new nlc(18, new int[]{6, 30, 56, 82}, new dj0(30, new mlc[]{new mlc(5, rt7.E1), new mlc(1, rt7.F1)}), new dj0(26, new mlc[]{new mlc(9, 43), new mlc(4, 44)}), new dj0(28, new mlc[]{new mlc(17, 22), new mlc(1, 23)}), new dj0(28, new mlc[]{new mlc(2, 14), new mlc(19, 15)}));
        nlc nlcVar19 = new nlc(19, new int[]{6, 30, 58, 86}, new dj0(28, new mlc[]{new mlc(3, rt7.x1), new mlc(4, rt7.y1)}), new dj0(26, new mlc[]{new mlc(3, 44), new mlc(11, 45)}), new dj0(26, new mlc[]{new mlc(17, 21), new mlc(4, 22)}), new dj0(26, new mlc[]{new mlc(9, 13), new mlc(16, 14)}));
        int i5 = 28;
        nlc nlcVar20 = new nlc(20, new int[]{6, 34, 62, 90}, new dj0(28, new mlc[]{new mlc(3, rt7.r1), new mlc(5, rt7.s1)}), new dj0(26, new mlc[]{new mlc(3, 41), new mlc(13, 42)}), new dj0(30, new mlc[]{new mlc(15, 24), new mlc(5, 25)}), new dj0(i5, new mlc[]{new mlc(15, 15), new mlc(10, 16)}));
        nlc nlcVar21 = new nlc(21, new int[]{6, 28, 50, 72, 94}, new dj0(i5, new mlc[]{new mlc(4, rt7.A1), new mlc(4, rt7.B1)}), new dj0(26, new mlc[]{new mlc(17, 42)}), new dj0(28, new mlc[]{new mlc(17, 22), new mlc(6, 23)}), new dj0(30, new mlc[]{new mlc(19, 16), new mlc(6, 17)}));
        int i6 = 28;
        int i7 = 28;
        return new nlc[]{nlcVar, nlcVar2, nlcVar3, nlcVar4, nlcVar5, nlcVar6, nlcVar7, nlcVar8, nlcVar9, nlcVar10, nlcVar11, nlcVar12, nlcVar13, nlcVar14, nlcVar15, nlcVar16, nlcVar17, nlcVar18, nlcVar19, nlcVar20, nlcVar21, new nlc(22, new int[]{6, 26, 50, 74, 98}, new dj0(i6, new mlc[]{new mlc(2, rt7.v1), new mlc(7, rt7.w1)}), new dj0(i6, new mlc[]{new mlc(17, 46)}), new dj0(30, new mlc[]{new mlc(7, 24), new mlc(16, 25)}), new dj0(24, new mlc[]{new mlc(34, 13)})), new nlc(23, new int[]{6, 30, 54, 78, rt7.m1}, new dj0(30, new mlc[]{new mlc(4, rt7.F1), new mlc(5, rt7.G1)}), new dj0(28, new mlc[]{new mlc(4, 47), new mlc(14, 48)}), new dj0(30, new mlc[]{new mlc(11, 24), new mlc(14, 25)}), new dj0(30, new mlc[]{new mlc(16, 15), new mlc(14, 16)})), new nlc(24, new int[]{6, 28, 54, 80, rt7.q1}, new dj0(30, new mlc[]{new mlc(6, rt7.B1), new mlc(4, rt7.C1)}), new dj0(28, new mlc[]{new mlc(6, 45), new mlc(14, 46)}), new dj0(30, new mlc[]{new mlc(11, 24), new mlc(16, 25)}), new dj0(30, new mlc[]{new mlc(30, 16), new mlc(2, 17)})), new nlc(25, new int[]{6, 32, 58, 84, rt7.u1}, new dj0(26, new mlc[]{new mlc(8, rt7.q1), new mlc(4, rt7.r1)}), new dj0(28, new mlc[]{new mlc(8, 47), new mlc(13, 48)}), new dj0(30, new mlc[]{new mlc(7, 24), new mlc(22, 25)}), new dj0(30, new mlc[]{new mlc(22, 15), new mlc(13, 16)})), new nlc(26, new int[]{6, 30, 58, 86, rt7.y1}, new dj0(i7, new mlc[]{new mlc(10, rt7.y1), new mlc(2, rt7.z1)}), new dj0(i7, new mlc[]{new mlc(19, 46), new mlc(4, 47)}), new dj0(28, new mlc[]{new mlc(28, 22), new mlc(6, 23)}), new dj0(30, new mlc[]{new mlc(33, 16), new mlc(4, 17)})), new nlc(27, new int[]{6, 34, 62, 90, rt7.C1}, new dj0(30, new mlc[]{new mlc(8, rt7.G1), new mlc(4, 123)}), new dj0(28, new mlc[]{new mlc(22, 45), new mlc(3, 46)}), new dj0(30, new mlc[]{new mlc(8, 23), new mlc(26, 24)}), new dj0(30, new mlc[]{new mlc(12, 15), new mlc(28, 16)})), new nlc(28, new int[]{6, 26, 50, 74, 98, rt7.G1}, new dj0(30, new mlc[]{new mlc(3, rt7.B1), new mlc(10, rt7.C1)}), new dj0(28, new mlc[]{new mlc(3, 45), new mlc(23, 46)}), new dj0(30, new mlc[]{new mlc(4, 24), new mlc(31, 25)}), new dj0(30, new mlc[]{new mlc(11, 15), new mlc(31, 16)})), new nlc(29, new int[]{6, 30, 54, 78, rt7.m1, rt7.J1}, new dj0(30, new mlc[]{new mlc(7, rt7.A1), new mlc(7, rt7.B1)}), new dj0(28, new mlc[]{new mlc(21, 45), new mlc(7, 46)}), new dj0(30, new mlc[]{new mlc(1, 23), new mlc(37, 24)}), new dj0(30, new mlc[]{new mlc(19, 15), new mlc(26, 16)})), new nlc(30, new int[]{6, 26, 52, 78, rt7.o1, rt7.N1}, new dj0(30, new mlc[]{new mlc(5, rt7.z1), new mlc(10, rt7.A1)}), new dj0(28, new mlc[]{new mlc(19, 47), new mlc(10, 48)}), new dj0(30, new mlc[]{new mlc(15, 24), new mlc(25, 25)}), new dj0(30, new mlc[]{new mlc(23, 15), new mlc(25, 16)})), new nlc(31, new int[]{6, 30, 56, 82, rt7.s1, rt7.R1}, new dj0(30, new mlc[]{new mlc(13, rt7.z1), new mlc(3, rt7.A1)}), new dj0(28, new mlc[]{new mlc(2, 46), new mlc(29, 47)}), new dj0(30, new mlc[]{new mlc(42, 24), new mlc(1, 25)}), new dj0(30, new mlc[]{new mlc(23, 15), new mlc(28, 16)})), new nlc(32, new int[]{6, 34, 60, 86, rt7.w1, rt7.T1}, new dj0(30, new mlc[]{new mlc(17, rt7.z1)}), new dj0(28, new mlc[]{new mlc(10, 46), new mlc(23, 47)}), new dj0(30, new mlc[]{new mlc(10, 24), new mlc(35, 25)}), new dj0(30, new mlc[]{new mlc(19, 15), new mlc(35, 16)})), new nlc(33, new int[]{6, 30, 58, 86, rt7.y1, rt7.X1}, new dj0(30, new mlc[]{new mlc(17, rt7.z1), new mlc(1, rt7.A1)}), new dj0(28, new mlc[]{new mlc(14, 46), new mlc(21, 47)}), new dj0(30, new mlc[]{new mlc(29, 24), new mlc(19, 25)}), new dj0(30, new mlc[]{new mlc(11, 15), new mlc(46, 16)})), new nlc(34, new int[]{6, 34, 62, 90, rt7.C1, rt7.b2}, new dj0(30, new mlc[]{new mlc(13, rt7.z1), new mlc(6, rt7.A1)}), new dj0(28, new mlc[]{new mlc(14, 46), new mlc(23, 47)}), new dj0(30, new mlc[]{new mlc(44, 24), new mlc(7, 25)}), new dj0(30, new mlc[]{new mlc(59, 16), new mlc(1, 17)})), new nlc(35, new int[]{6, 30, 54, 78, rt7.m1, rt7.J1, rt7.f2}, new dj0(30, new mlc[]{new mlc(12, rt7.F1), new mlc(7, rt7.G1)}), new dj0(28, new mlc[]{new mlc(12, 47), new mlc(26, 48)}), new dj0(30, new mlc[]{new mlc(39, 24), new mlc(14, 25)}), new dj0(30, new mlc[]{new mlc(22, 15), new mlc(41, 16)})), new nlc(36, new int[]{6, 24, 50, 76, rt7.m1, 128, rt7.j2}, new dj0(30, new mlc[]{new mlc(6, rt7.F1), new mlc(14, rt7.G1)}), new dj0(28, new mlc[]{new mlc(6, 47), new mlc(34, 48)}), new dj0(30, new mlc[]{new mlc(46, 24), new mlc(10, 25)}), new dj0(30, new mlc[]{new mlc(2, 15), new mlc(64, 16)})), new nlc(37, new int[]{6, 28, 54, 80, rt7.q1, rt7.P1, rt7.n2}, new dj0(30, new mlc[]{new mlc(17, rt7.G1), new mlc(4, 123)}), new dj0(28, new mlc[]{new mlc(29, 46), new mlc(14, 47)}), new dj0(30, new mlc[]{new mlc(49, 24), new mlc(10, 25)}), new dj0(30, new mlc[]{new mlc(24, 15), new mlc(46, 16)})), new nlc(38, new int[]{6, 32, 58, 84, rt7.u1, 136, rt7.r2}, new dj0(30, new mlc[]{new mlc(4, rt7.G1), new mlc(18, 123)}), new dj0(28, new mlc[]{new mlc(13, 46), new mlc(32, 47)}), new dj0(30, new mlc[]{new mlc(48, 24), new mlc(14, 25)}), new dj0(30, new mlc[]{new mlc(42, 15), new mlc(32, 16)})), new nlc(39, new int[]{6, 26, 54, 82, rt7.u1, rt7.T1, rt7.v2}, new dj0(30, new mlc[]{new mlc(20, rt7.B1), new mlc(4, rt7.C1)}), new dj0(28, new mlc[]{new mlc(40, 47), new mlc(7, 48)}), new dj0(30, new mlc[]{new mlc(43, 24), new mlc(22, 25)}), new dj0(30, new mlc[]{new mlc(10, 15), new mlc(67, 16)})), new nlc(40, new int[]{6, 30, 58, 86, rt7.y1, rt7.X1, rt7.z2}, new dj0(30, new mlc[]{new mlc(19, rt7.C1), new mlc(6, rt7.D1)}), new dj0(28, new mlc[]{new mlc(18, 47), new mlc(31, 48)}), new dj0(30, new mlc[]{new mlc(34, 24), new mlc(34, 25)}), new dj0(30, new mlc[]{new mlc(20, 15), new mlc(61, 16)}))};
    }

    public static nlc b(int i) {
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

    public static nlc c(int i) {
        if (i >= 1 && i <= 40) {
            return f[i - 1];
        }
        ab8.i();
        return null;
    }

    public final String toString() {
        return String.valueOf((int) this.a);
    }
}
