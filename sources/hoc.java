// default package

import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class hoc {
    public static final int[] e = {31892, 34236, 39577, 42195, 48118, 51042, 55367, 58893, 63784, 68472, 70749, 76311, 79154, 84390, 87683, 92361, 96236, 102084, 102881, 110507, 110734, 117786, 119615, 126325, 127568, 133589, 136944, 141498, 145311, 150283, 152622, 158308, 161089, 167017};
    public static final hoc[] f = a();
    public final byte a;
    public final int[] b;
    public final oj0[] c;
    public final int d;

    /* JADX WARN: Multi-variable type inference failed */
    public hoc(int i, int[] iArr, oj0... oj0VarArr) {
        this.a = i;
        this.b = iArr;
        this.c = oj0VarArr;
        oj0 oj0Var = oj0VarArr[0];
        byte b = oj0Var.a;
        int i2 = 0;
        for (goc gocVar : (goc[]) oj0Var.b) {
            i2 += (gocVar.b + b) * gocVar.a;
        }
        this.d = i2;
    }

    public static hoc[] a() {
        int i = 10;
        hoc hocVar = new hoc(1, new int[0], new oj0(7, new goc[]{new goc(1, 19)}), new oj0(i, new goc[]{new goc(1, 16)}), new oj0(13, new goc[]{new goc(1, 13)}), new oj0(17, new goc[]{new goc(1, 9)}));
        int i2 = 22;
        hoc hocVar2 = new hoc(2, new int[]{6, 18}, new oj0(i, new goc[]{new goc(1, 34)}), new oj0(16, new goc[]{new goc(1, 28)}), new oj0(i2, new goc[]{new goc(1, 22)}), new oj0(28, new goc[]{new goc(1, 16)}));
        int i3 = 26;
        hoc hocVar3 = new hoc(3, new int[]{6, 22}, new oj0(15, new goc[]{new goc(1, 55)}), new oj0(i3, new goc[]{new goc(1, 44)}), new oj0(18, new goc[]{new goc(2, 17)}), new oj0(i2, new goc[]{new goc(2, 13)}));
        hoc hocVar4 = new hoc(4, new int[]{6, 26}, new oj0(20, new goc[]{new goc(1, 80)}), new oj0(18, new goc[]{new goc(2, 32)}), new oj0(i3, new goc[]{new goc(2, 24)}), new oj0(16, new goc[]{new goc(4, 9)}));
        hoc hocVar5 = new hoc(5, new int[]{6, 30}, new oj0(i3, new goc[]{new goc(1, sv7.s1)}), new oj0(24, new goc[]{new goc(2, 43)}), new oj0(18, new goc[]{new goc(2, 15), new goc(2, 16)}), new oj0(22, new goc[]{new goc(2, 11), new goc(2, 12)}));
        hoc hocVar6 = new hoc(6, new int[]{6, 34}, new oj0(18, new goc[]{new goc(2, 68)}), new oj0(16, new goc[]{new goc(4, 27)}), new oj0(24, new goc[]{new goc(4, 19)}), new oj0(28, new goc[]{new goc(4, 15)}));
        hoc hocVar7 = new hoc(7, new int[]{6, 22, 38}, new oj0(20, new goc[]{new goc(2, 78)}), new oj0(18, new goc[]{new goc(4, 31)}), new oj0(18, new goc[]{new goc(2, 14), new goc(4, 15)}), new oj0(26, new goc[]{new goc(4, 13), new goc(1, 14)}));
        int i4 = 22;
        hoc hocVar8 = new hoc(8, new int[]{6, 24, 42}, new oj0(24, new goc[]{new goc(2, 97)}), new oj0(i4, new goc[]{new goc(2, 38), new goc(2, 39)}), new oj0(i4, new goc[]{new goc(4, 18), new goc(2, 19)}), new oj0(26, new goc[]{new goc(4, 14), new goc(2, 15)}));
        hoc hocVar9 = new hoc(9, new int[]{6, 26, 46}, new oj0(30, new goc[]{new goc(2, sv7.A1)}), new oj0(22, new goc[]{new goc(3, 36), new goc(2, 37)}), new oj0(20, new goc[]{new goc(4, 16), new goc(4, 17)}), new oj0(24, new goc[]{new goc(4, 12), new goc(4, 13)}));
        hoc hocVar10 = new hoc(10, new int[]{6, 28, 50}, new oj0(18, new goc[]{new goc(2, 68), new goc(2, 69)}), new oj0(26, new goc[]{new goc(4, 43), new goc(1, 44)}), new oj0(24, new goc[]{new goc(6, 19), new goc(2, 20)}), new oj0(28, new goc[]{new goc(6, 15), new goc(2, 16)}));
        hoc hocVar11 = new hoc(11, new int[]{6, 30, 54}, new oj0(20, new goc[]{new goc(4, 81)}), new oj0(30, new goc[]{new goc(1, 50), new goc(4, 51)}), new oj0(28, new goc[]{new goc(4, 22), new goc(4, 23)}), new oj0(24, new goc[]{new goc(3, 12), new goc(8, 13)}));
        hoc hocVar12 = new hoc(12, new int[]{6, 32, 58}, new oj0(24, new goc[]{new goc(2, 92), new goc(2, 93)}), new oj0(22, new goc[]{new goc(6, 36), new goc(2, 37)}), new oj0(26, new goc[]{new goc(4, 20), new goc(6, 21)}), new oj0(28, new goc[]{new goc(7, 14), new goc(4, 15)}));
        hoc hocVar13 = new hoc(13, new int[]{6, 34, 62}, new oj0(26, new goc[]{new goc(4, sv7.r1)}), new oj0(22, new goc[]{new goc(8, 37), new goc(1, 38)}), new oj0(24, new goc[]{new goc(8, 20), new goc(4, 21)}), new oj0(22, new goc[]{new goc(12, 11), new goc(4, 12)}));
        hoc hocVar14 = new hoc(14, new int[]{6, 26, 46, 66}, new oj0(30, new goc[]{new goc(3, sv7.z1), new goc(1, sv7.A1)}), new oj0(24, new goc[]{new goc(4, 40), new goc(5, 41)}), new oj0(20, new goc[]{new goc(11, 16), new goc(5, 17)}), new oj0(24, new goc[]{new goc(11, 12), new goc(5, 13)}));
        hoc hocVar15 = new hoc(15, new int[]{6, 26, 48, 70}, new oj0(22, new goc[]{new goc(5, 87), new goc(1, 88)}), new oj0(24, new goc[]{new goc(5, 41), new goc(5, 42)}), new oj0(30, new goc[]{new goc(5, 24), new goc(7, 25)}), new oj0(24, new goc[]{new goc(11, 12), new goc(7, 13)}));
        hoc hocVar16 = new hoc(16, new int[]{6, 26, 50, 74}, new oj0(24, new goc[]{new goc(5, 98), new goc(1, 99)}), new oj0(28, new goc[]{new goc(7, 45), new goc(3, 46)}), new oj0(24, new goc[]{new goc(15, 19), new goc(2, 20)}), new oj0(30, new goc[]{new goc(3, 15), new goc(13, 16)}));
        hoc hocVar17 = new hoc(17, new int[]{6, 30, 54, 78}, new oj0(28, new goc[]{new goc(1, sv7.r1), new goc(5, sv7.s1)}), new oj0(28, new goc[]{new goc(10, 46), new goc(1, 47)}), new oj0(28, new goc[]{new goc(1, 22), new goc(15, 23)}), new oj0(28, new goc[]{new goc(2, 14), new goc(17, 15)}));
        hoc hocVar18 = new hoc(18, new int[]{6, 30, 56, 82}, new oj0(30, new goc[]{new goc(5, sv7.E1), new goc(1, sv7.F1)}), new oj0(26, new goc[]{new goc(9, 43), new goc(4, 44)}), new oj0(28, new goc[]{new goc(17, 22), new goc(1, 23)}), new oj0(28, new goc[]{new goc(2, 14), new goc(19, 15)}));
        hoc hocVar19 = new hoc(19, new int[]{6, 30, 58, 86}, new oj0(28, new goc[]{new goc(3, sv7.x1), new goc(4, sv7.y1)}), new oj0(26, new goc[]{new goc(3, 44), new goc(11, 45)}), new oj0(26, new goc[]{new goc(17, 21), new goc(4, 22)}), new oj0(26, new goc[]{new goc(9, 13), new goc(16, 14)}));
        int i5 = 28;
        hoc hocVar20 = new hoc(20, new int[]{6, 34, 62, 90}, new oj0(28, new goc[]{new goc(3, sv7.r1), new goc(5, sv7.s1)}), new oj0(26, new goc[]{new goc(3, 41), new goc(13, 42)}), new oj0(30, new goc[]{new goc(15, 24), new goc(5, 25)}), new oj0(i5, new goc[]{new goc(15, 15), new goc(10, 16)}));
        hoc hocVar21 = new hoc(21, new int[]{6, 28, 50, 72, 94}, new oj0(i5, new goc[]{new goc(4, sv7.A1), new goc(4, sv7.B1)}), new oj0(26, new goc[]{new goc(17, 42)}), new oj0(28, new goc[]{new goc(17, 22), new goc(6, 23)}), new oj0(30, new goc[]{new goc(19, 16), new goc(6, 17)}));
        int i6 = 28;
        int i7 = 28;
        return new hoc[]{hocVar, hocVar2, hocVar3, hocVar4, hocVar5, hocVar6, hocVar7, hocVar8, hocVar9, hocVar10, hocVar11, hocVar12, hocVar13, hocVar14, hocVar15, hocVar16, hocVar17, hocVar18, hocVar19, hocVar20, hocVar21, new hoc(22, new int[]{6, 26, 50, 74, 98}, new oj0(i6, new goc[]{new goc(2, sv7.v1), new goc(7, sv7.w1)}), new oj0(i6, new goc[]{new goc(17, 46)}), new oj0(30, new goc[]{new goc(7, 24), new goc(16, 25)}), new oj0(24, new goc[]{new goc(34, 13)})), new hoc(23, new int[]{6, 30, 54, 78, sv7.m1}, new oj0(30, new goc[]{new goc(4, sv7.F1), new goc(5, sv7.G1)}), new oj0(28, new goc[]{new goc(4, 47), new goc(14, 48)}), new oj0(30, new goc[]{new goc(11, 24), new goc(14, 25)}), new oj0(30, new goc[]{new goc(16, 15), new goc(14, 16)})), new hoc(24, new int[]{6, 28, 54, 80, sv7.q1}, new oj0(30, new goc[]{new goc(6, sv7.B1), new goc(4, sv7.C1)}), new oj0(28, new goc[]{new goc(6, 45), new goc(14, 46)}), new oj0(30, new goc[]{new goc(11, 24), new goc(16, 25)}), new oj0(30, new goc[]{new goc(30, 16), new goc(2, 17)})), new hoc(25, new int[]{6, 32, 58, 84, sv7.u1}, new oj0(26, new goc[]{new goc(8, sv7.q1), new goc(4, sv7.r1)}), new oj0(28, new goc[]{new goc(8, 47), new goc(13, 48)}), new oj0(30, new goc[]{new goc(7, 24), new goc(22, 25)}), new oj0(30, new goc[]{new goc(22, 15), new goc(13, 16)})), new hoc(26, new int[]{6, 30, 58, 86, sv7.y1}, new oj0(i7, new goc[]{new goc(10, sv7.y1), new goc(2, sv7.z1)}), new oj0(i7, new goc[]{new goc(19, 46), new goc(4, 47)}), new oj0(28, new goc[]{new goc(28, 22), new goc(6, 23)}), new oj0(30, new goc[]{new goc(33, 16), new goc(4, 17)})), new hoc(27, new int[]{6, 34, 62, 90, sv7.C1}, new oj0(30, new goc[]{new goc(8, sv7.G1), new goc(4, 123)}), new oj0(28, new goc[]{new goc(22, 45), new goc(3, 46)}), new oj0(30, new goc[]{new goc(8, 23), new goc(26, 24)}), new oj0(30, new goc[]{new goc(12, 15), new goc(28, 16)})), new hoc(28, new int[]{6, 26, 50, 74, 98, sv7.G1}, new oj0(30, new goc[]{new goc(3, sv7.B1), new goc(10, sv7.C1)}), new oj0(28, new goc[]{new goc(3, 45), new goc(23, 46)}), new oj0(30, new goc[]{new goc(4, 24), new goc(31, 25)}), new oj0(30, new goc[]{new goc(11, 15), new goc(31, 16)})), new hoc(29, new int[]{6, 30, 54, 78, sv7.m1, sv7.J1}, new oj0(30, new goc[]{new goc(7, sv7.A1), new goc(7, sv7.B1)}), new oj0(28, new goc[]{new goc(21, 45), new goc(7, 46)}), new oj0(30, new goc[]{new goc(1, 23), new goc(37, 24)}), new oj0(30, new goc[]{new goc(19, 15), new goc(26, 16)})), new hoc(30, new int[]{6, 26, 52, 78, sv7.o1, sv7.N1}, new oj0(30, new goc[]{new goc(5, sv7.z1), new goc(10, sv7.A1)}), new oj0(28, new goc[]{new goc(19, 47), new goc(10, 48)}), new oj0(30, new goc[]{new goc(15, 24), new goc(25, 25)}), new oj0(30, new goc[]{new goc(23, 15), new goc(25, 16)})), new hoc(31, new int[]{6, 30, 56, 82, sv7.s1, sv7.R1}, new oj0(30, new goc[]{new goc(13, sv7.z1), new goc(3, sv7.A1)}), new oj0(28, new goc[]{new goc(2, 46), new goc(29, 47)}), new oj0(30, new goc[]{new goc(42, 24), new goc(1, 25)}), new oj0(30, new goc[]{new goc(23, 15), new goc(28, 16)})), new hoc(32, new int[]{6, 34, 60, 86, sv7.w1, sv7.T1}, new oj0(30, new goc[]{new goc(17, sv7.z1)}), new oj0(28, new goc[]{new goc(10, 46), new goc(23, 47)}), new oj0(30, new goc[]{new goc(10, 24), new goc(35, 25)}), new oj0(30, new goc[]{new goc(19, 15), new goc(35, 16)})), new hoc(33, new int[]{6, 30, 58, 86, sv7.y1, sv7.X1}, new oj0(30, new goc[]{new goc(17, sv7.z1), new goc(1, sv7.A1)}), new oj0(28, new goc[]{new goc(14, 46), new goc(21, 47)}), new oj0(30, new goc[]{new goc(29, 24), new goc(19, 25)}), new oj0(30, new goc[]{new goc(11, 15), new goc(46, 16)})), new hoc(34, new int[]{6, 34, 62, 90, sv7.C1, sv7.b2}, new oj0(30, new goc[]{new goc(13, sv7.z1), new goc(6, sv7.A1)}), new oj0(28, new goc[]{new goc(14, 46), new goc(23, 47)}), new oj0(30, new goc[]{new goc(44, 24), new goc(7, 25)}), new oj0(30, new goc[]{new goc(59, 16), new goc(1, 17)})), new hoc(35, new int[]{6, 30, 54, 78, sv7.m1, sv7.J1, sv7.f2}, new oj0(30, new goc[]{new goc(12, sv7.F1), new goc(7, sv7.G1)}), new oj0(28, new goc[]{new goc(12, 47), new goc(26, 48)}), new oj0(30, new goc[]{new goc(39, 24), new goc(14, 25)}), new oj0(30, new goc[]{new goc(22, 15), new goc(41, 16)})), new hoc(36, new int[]{6, 24, 50, 76, sv7.m1, 128, sv7.j2}, new oj0(30, new goc[]{new goc(6, sv7.F1), new goc(14, sv7.G1)}), new oj0(28, new goc[]{new goc(6, 47), new goc(34, 48)}), new oj0(30, new goc[]{new goc(46, 24), new goc(10, 25)}), new oj0(30, new goc[]{new goc(2, 15), new goc(64, 16)})), new hoc(37, new int[]{6, 28, 54, 80, sv7.q1, sv7.P1, sv7.n2}, new oj0(30, new goc[]{new goc(17, sv7.G1), new goc(4, 123)}), new oj0(28, new goc[]{new goc(29, 46), new goc(14, 47)}), new oj0(30, new goc[]{new goc(49, 24), new goc(10, 25)}), new oj0(30, new goc[]{new goc(24, 15), new goc(46, 16)})), new hoc(38, new int[]{6, 32, 58, 84, sv7.u1, 136, sv7.r2}, new oj0(30, new goc[]{new goc(4, sv7.G1), new goc(18, 123)}), new oj0(28, new goc[]{new goc(13, 46), new goc(32, 47)}), new oj0(30, new goc[]{new goc(48, 24), new goc(14, 25)}), new oj0(30, new goc[]{new goc(42, 15), new goc(32, 16)})), new hoc(39, new int[]{6, 26, 54, 82, sv7.u1, sv7.T1, sv7.v2}, new oj0(30, new goc[]{new goc(20, sv7.B1), new goc(4, sv7.C1)}), new oj0(28, new goc[]{new goc(40, 47), new goc(7, 48)}), new oj0(30, new goc[]{new goc(43, 24), new goc(22, 25)}), new oj0(30, new goc[]{new goc(10, 15), new goc(67, 16)})), new hoc(40, new int[]{6, 30, 58, 86, sv7.y1, sv7.X1, sv7.z2}, new oj0(30, new goc[]{new goc(19, sv7.C1), new goc(6, sv7.D1)}), new oj0(28, new goc[]{new goc(18, 47), new goc(31, 48)}), new oj0(30, new goc[]{new goc(34, 24), new goc(34, 25)}), new oj0(30, new goc[]{new goc(20, 15), new goc(61, 16)}))};
    }

    public static hoc b(int i) {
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

    public static hoc c(int i) {
        if (i >= 1 && i <= 40) {
            return f[i - 1];
        }
        jd8.h();
        return null;
    }

    public final String toString() {
        return String.valueOf((int) this.a);
    }
}
