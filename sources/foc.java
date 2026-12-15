// default package

import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class foc {
    public static final int[] e = {31892, 34236, 39577, 42195, 48118, 51042, 55367, 58893, 63784, 68472, 70749, 76311, 79154, 84390, 87683, 92361, 96236, 102084, 102881, 110507, 110734, 117786, 119615, 126325, 127568, 133589, 136944, 141498, 145311, 150283, 152622, 158308, 161089, 167017};
    public static final foc[] f = a();
    public final byte a;
    public final int[] b;
    public final oj0[] c;
    public final int d;

    /* JADX WARN: Multi-variable type inference failed */
    public foc(int i, int[] iArr, oj0... oj0VarArr) {
        this.a = i;
        this.b = iArr;
        this.c = oj0VarArr;
        oj0 oj0Var = oj0VarArr[0];
        byte b = oj0Var.a;
        int i2 = 0;
        for (eoc eocVar : (eoc[]) oj0Var.b) {
            i2 += (eocVar.b + b) * eocVar.a;
        }
        this.d = i2;
    }

    public static foc[] a() {
        int i = 10;
        foc focVar = new foc(1, new int[0], new oj0(7, new eoc[]{new eoc(1, 19)}), new oj0(i, new eoc[]{new eoc(1, 16)}), new oj0(13, new eoc[]{new eoc(1, 13)}), new oj0(17, new eoc[]{new eoc(1, 9)}));
        int i2 = 22;
        foc focVar2 = new foc(2, new int[]{6, 18}, new oj0(i, new eoc[]{new eoc(1, 34)}), new oj0(16, new eoc[]{new eoc(1, 28)}), new oj0(i2, new eoc[]{new eoc(1, 22)}), new oj0(28, new eoc[]{new eoc(1, 16)}));
        int i3 = 26;
        foc focVar3 = new foc(3, new int[]{6, 22}, new oj0(15, new eoc[]{new eoc(1, 55)}), new oj0(i3, new eoc[]{new eoc(1, 44)}), new oj0(18, new eoc[]{new eoc(2, 17)}), new oj0(i2, new eoc[]{new eoc(2, 13)}));
        foc focVar4 = new foc(4, new int[]{6, 26}, new oj0(20, new eoc[]{new eoc(1, 80)}), new oj0(18, new eoc[]{new eoc(2, 32)}), new oj0(i3, new eoc[]{new eoc(2, 24)}), new oj0(16, new eoc[]{new eoc(4, 9)}));
        foc focVar5 = new foc(5, new int[]{6, 30}, new oj0(i3, new eoc[]{new eoc(1, rv7.s1)}), new oj0(24, new eoc[]{new eoc(2, 43)}), new oj0(18, new eoc[]{new eoc(2, 15), new eoc(2, 16)}), new oj0(22, new eoc[]{new eoc(2, 11), new eoc(2, 12)}));
        foc focVar6 = new foc(6, new int[]{6, 34}, new oj0(18, new eoc[]{new eoc(2, 68)}), new oj0(16, new eoc[]{new eoc(4, 27)}), new oj0(24, new eoc[]{new eoc(4, 19)}), new oj0(28, new eoc[]{new eoc(4, 15)}));
        foc focVar7 = new foc(7, new int[]{6, 22, 38}, new oj0(20, new eoc[]{new eoc(2, 78)}), new oj0(18, new eoc[]{new eoc(4, 31)}), new oj0(18, new eoc[]{new eoc(2, 14), new eoc(4, 15)}), new oj0(26, new eoc[]{new eoc(4, 13), new eoc(1, 14)}));
        int i4 = 22;
        foc focVar8 = new foc(8, new int[]{6, 24, 42}, new oj0(24, new eoc[]{new eoc(2, 97)}), new oj0(i4, new eoc[]{new eoc(2, 38), new eoc(2, 39)}), new oj0(i4, new eoc[]{new eoc(4, 18), new eoc(2, 19)}), new oj0(26, new eoc[]{new eoc(4, 14), new eoc(2, 15)}));
        foc focVar9 = new foc(9, new int[]{6, 26, 46}, new oj0(30, new eoc[]{new eoc(2, rv7.A1)}), new oj0(22, new eoc[]{new eoc(3, 36), new eoc(2, 37)}), new oj0(20, new eoc[]{new eoc(4, 16), new eoc(4, 17)}), new oj0(24, new eoc[]{new eoc(4, 12), new eoc(4, 13)}));
        foc focVar10 = new foc(10, new int[]{6, 28, 50}, new oj0(18, new eoc[]{new eoc(2, 68), new eoc(2, 69)}), new oj0(26, new eoc[]{new eoc(4, 43), new eoc(1, 44)}), new oj0(24, new eoc[]{new eoc(6, 19), new eoc(2, 20)}), new oj0(28, new eoc[]{new eoc(6, 15), new eoc(2, 16)}));
        foc focVar11 = new foc(11, new int[]{6, 30, 54}, new oj0(20, new eoc[]{new eoc(4, 81)}), new oj0(30, new eoc[]{new eoc(1, 50), new eoc(4, 51)}), new oj0(28, new eoc[]{new eoc(4, 22), new eoc(4, 23)}), new oj0(24, new eoc[]{new eoc(3, 12), new eoc(8, 13)}));
        foc focVar12 = new foc(12, new int[]{6, 32, 58}, new oj0(24, new eoc[]{new eoc(2, 92), new eoc(2, 93)}), new oj0(22, new eoc[]{new eoc(6, 36), new eoc(2, 37)}), new oj0(26, new eoc[]{new eoc(4, 20), new eoc(6, 21)}), new oj0(28, new eoc[]{new eoc(7, 14), new eoc(4, 15)}));
        foc focVar13 = new foc(13, new int[]{6, 34, 62}, new oj0(26, new eoc[]{new eoc(4, rv7.r1)}), new oj0(22, new eoc[]{new eoc(8, 37), new eoc(1, 38)}), new oj0(24, new eoc[]{new eoc(8, 20), new eoc(4, 21)}), new oj0(22, new eoc[]{new eoc(12, 11), new eoc(4, 12)}));
        foc focVar14 = new foc(14, new int[]{6, 26, 46, 66}, new oj0(30, new eoc[]{new eoc(3, rv7.z1), new eoc(1, rv7.A1)}), new oj0(24, new eoc[]{new eoc(4, 40), new eoc(5, 41)}), new oj0(20, new eoc[]{new eoc(11, 16), new eoc(5, 17)}), new oj0(24, new eoc[]{new eoc(11, 12), new eoc(5, 13)}));
        foc focVar15 = new foc(15, new int[]{6, 26, 48, 70}, new oj0(22, new eoc[]{new eoc(5, 87), new eoc(1, 88)}), new oj0(24, new eoc[]{new eoc(5, 41), new eoc(5, 42)}), new oj0(30, new eoc[]{new eoc(5, 24), new eoc(7, 25)}), new oj0(24, new eoc[]{new eoc(11, 12), new eoc(7, 13)}));
        foc focVar16 = new foc(16, new int[]{6, 26, 50, 74}, new oj0(24, new eoc[]{new eoc(5, 98), new eoc(1, 99)}), new oj0(28, new eoc[]{new eoc(7, 45), new eoc(3, 46)}), new oj0(24, new eoc[]{new eoc(15, 19), new eoc(2, 20)}), new oj0(30, new eoc[]{new eoc(3, 15), new eoc(13, 16)}));
        foc focVar17 = new foc(17, new int[]{6, 30, 54, 78}, new oj0(28, new eoc[]{new eoc(1, rv7.r1), new eoc(5, rv7.s1)}), new oj0(28, new eoc[]{new eoc(10, 46), new eoc(1, 47)}), new oj0(28, new eoc[]{new eoc(1, 22), new eoc(15, 23)}), new oj0(28, new eoc[]{new eoc(2, 14), new eoc(17, 15)}));
        foc focVar18 = new foc(18, new int[]{6, 30, 56, 82}, new oj0(30, new eoc[]{new eoc(5, rv7.E1), new eoc(1, rv7.F1)}), new oj0(26, new eoc[]{new eoc(9, 43), new eoc(4, 44)}), new oj0(28, new eoc[]{new eoc(17, 22), new eoc(1, 23)}), new oj0(28, new eoc[]{new eoc(2, 14), new eoc(19, 15)}));
        foc focVar19 = new foc(19, new int[]{6, 30, 58, 86}, new oj0(28, new eoc[]{new eoc(3, rv7.x1), new eoc(4, rv7.y1)}), new oj0(26, new eoc[]{new eoc(3, 44), new eoc(11, 45)}), new oj0(26, new eoc[]{new eoc(17, 21), new eoc(4, 22)}), new oj0(26, new eoc[]{new eoc(9, 13), new eoc(16, 14)}));
        int i5 = 28;
        foc focVar20 = new foc(20, new int[]{6, 34, 62, 90}, new oj0(28, new eoc[]{new eoc(3, rv7.r1), new eoc(5, rv7.s1)}), new oj0(26, new eoc[]{new eoc(3, 41), new eoc(13, 42)}), new oj0(30, new eoc[]{new eoc(15, 24), new eoc(5, 25)}), new oj0(i5, new eoc[]{new eoc(15, 15), new eoc(10, 16)}));
        foc focVar21 = new foc(21, new int[]{6, 28, 50, 72, 94}, new oj0(i5, new eoc[]{new eoc(4, rv7.A1), new eoc(4, rv7.B1)}), new oj0(26, new eoc[]{new eoc(17, 42)}), new oj0(28, new eoc[]{new eoc(17, 22), new eoc(6, 23)}), new oj0(30, new eoc[]{new eoc(19, 16), new eoc(6, 17)}));
        int i6 = 28;
        int i7 = 28;
        return new foc[]{focVar, focVar2, focVar3, focVar4, focVar5, focVar6, focVar7, focVar8, focVar9, focVar10, focVar11, focVar12, focVar13, focVar14, focVar15, focVar16, focVar17, focVar18, focVar19, focVar20, focVar21, new foc(22, new int[]{6, 26, 50, 74, 98}, new oj0(i6, new eoc[]{new eoc(2, rv7.v1), new eoc(7, rv7.w1)}), new oj0(i6, new eoc[]{new eoc(17, 46)}), new oj0(30, new eoc[]{new eoc(7, 24), new eoc(16, 25)}), new oj0(24, new eoc[]{new eoc(34, 13)})), new foc(23, new int[]{6, 30, 54, 78, rv7.m1}, new oj0(30, new eoc[]{new eoc(4, rv7.F1), new eoc(5, rv7.G1)}), new oj0(28, new eoc[]{new eoc(4, 47), new eoc(14, 48)}), new oj0(30, new eoc[]{new eoc(11, 24), new eoc(14, 25)}), new oj0(30, new eoc[]{new eoc(16, 15), new eoc(14, 16)})), new foc(24, new int[]{6, 28, 54, 80, rv7.q1}, new oj0(30, new eoc[]{new eoc(6, rv7.B1), new eoc(4, rv7.C1)}), new oj0(28, new eoc[]{new eoc(6, 45), new eoc(14, 46)}), new oj0(30, new eoc[]{new eoc(11, 24), new eoc(16, 25)}), new oj0(30, new eoc[]{new eoc(30, 16), new eoc(2, 17)})), new foc(25, new int[]{6, 32, 58, 84, rv7.u1}, new oj0(26, new eoc[]{new eoc(8, rv7.q1), new eoc(4, rv7.r1)}), new oj0(28, new eoc[]{new eoc(8, 47), new eoc(13, 48)}), new oj0(30, new eoc[]{new eoc(7, 24), new eoc(22, 25)}), new oj0(30, new eoc[]{new eoc(22, 15), new eoc(13, 16)})), new foc(26, new int[]{6, 30, 58, 86, rv7.y1}, new oj0(i7, new eoc[]{new eoc(10, rv7.y1), new eoc(2, rv7.z1)}), new oj0(i7, new eoc[]{new eoc(19, 46), new eoc(4, 47)}), new oj0(28, new eoc[]{new eoc(28, 22), new eoc(6, 23)}), new oj0(30, new eoc[]{new eoc(33, 16), new eoc(4, 17)})), new foc(27, new int[]{6, 34, 62, 90, rv7.C1}, new oj0(30, new eoc[]{new eoc(8, rv7.G1), new eoc(4, 123)}), new oj0(28, new eoc[]{new eoc(22, 45), new eoc(3, 46)}), new oj0(30, new eoc[]{new eoc(8, 23), new eoc(26, 24)}), new oj0(30, new eoc[]{new eoc(12, 15), new eoc(28, 16)})), new foc(28, new int[]{6, 26, 50, 74, 98, rv7.G1}, new oj0(30, new eoc[]{new eoc(3, rv7.B1), new eoc(10, rv7.C1)}), new oj0(28, new eoc[]{new eoc(3, 45), new eoc(23, 46)}), new oj0(30, new eoc[]{new eoc(4, 24), new eoc(31, 25)}), new oj0(30, new eoc[]{new eoc(11, 15), new eoc(31, 16)})), new foc(29, new int[]{6, 30, 54, 78, rv7.m1, rv7.J1}, new oj0(30, new eoc[]{new eoc(7, rv7.A1), new eoc(7, rv7.B1)}), new oj0(28, new eoc[]{new eoc(21, 45), new eoc(7, 46)}), new oj0(30, new eoc[]{new eoc(1, 23), new eoc(37, 24)}), new oj0(30, new eoc[]{new eoc(19, 15), new eoc(26, 16)})), new foc(30, new int[]{6, 26, 52, 78, rv7.o1, rv7.N1}, new oj0(30, new eoc[]{new eoc(5, rv7.z1), new eoc(10, rv7.A1)}), new oj0(28, new eoc[]{new eoc(19, 47), new eoc(10, 48)}), new oj0(30, new eoc[]{new eoc(15, 24), new eoc(25, 25)}), new oj0(30, new eoc[]{new eoc(23, 15), new eoc(25, 16)})), new foc(31, new int[]{6, 30, 56, 82, rv7.s1, rv7.R1}, new oj0(30, new eoc[]{new eoc(13, rv7.z1), new eoc(3, rv7.A1)}), new oj0(28, new eoc[]{new eoc(2, 46), new eoc(29, 47)}), new oj0(30, new eoc[]{new eoc(42, 24), new eoc(1, 25)}), new oj0(30, new eoc[]{new eoc(23, 15), new eoc(28, 16)})), new foc(32, new int[]{6, 34, 60, 86, rv7.w1, rv7.T1}, new oj0(30, new eoc[]{new eoc(17, rv7.z1)}), new oj0(28, new eoc[]{new eoc(10, 46), new eoc(23, 47)}), new oj0(30, new eoc[]{new eoc(10, 24), new eoc(35, 25)}), new oj0(30, new eoc[]{new eoc(19, 15), new eoc(35, 16)})), new foc(33, new int[]{6, 30, 58, 86, rv7.y1, rv7.X1}, new oj0(30, new eoc[]{new eoc(17, rv7.z1), new eoc(1, rv7.A1)}), new oj0(28, new eoc[]{new eoc(14, 46), new eoc(21, 47)}), new oj0(30, new eoc[]{new eoc(29, 24), new eoc(19, 25)}), new oj0(30, new eoc[]{new eoc(11, 15), new eoc(46, 16)})), new foc(34, new int[]{6, 34, 62, 90, rv7.C1, rv7.b2}, new oj0(30, new eoc[]{new eoc(13, rv7.z1), new eoc(6, rv7.A1)}), new oj0(28, new eoc[]{new eoc(14, 46), new eoc(23, 47)}), new oj0(30, new eoc[]{new eoc(44, 24), new eoc(7, 25)}), new oj0(30, new eoc[]{new eoc(59, 16), new eoc(1, 17)})), new foc(35, new int[]{6, 30, 54, 78, rv7.m1, rv7.J1, rv7.f2}, new oj0(30, new eoc[]{new eoc(12, rv7.F1), new eoc(7, rv7.G1)}), new oj0(28, new eoc[]{new eoc(12, 47), new eoc(26, 48)}), new oj0(30, new eoc[]{new eoc(39, 24), new eoc(14, 25)}), new oj0(30, new eoc[]{new eoc(22, 15), new eoc(41, 16)})), new foc(36, new int[]{6, 24, 50, 76, rv7.m1, 128, rv7.j2}, new oj0(30, new eoc[]{new eoc(6, rv7.F1), new eoc(14, rv7.G1)}), new oj0(28, new eoc[]{new eoc(6, 47), new eoc(34, 48)}), new oj0(30, new eoc[]{new eoc(46, 24), new eoc(10, 25)}), new oj0(30, new eoc[]{new eoc(2, 15), new eoc(64, 16)})), new foc(37, new int[]{6, 28, 54, 80, rv7.q1, rv7.P1, rv7.n2}, new oj0(30, new eoc[]{new eoc(17, rv7.G1), new eoc(4, 123)}), new oj0(28, new eoc[]{new eoc(29, 46), new eoc(14, 47)}), new oj0(30, new eoc[]{new eoc(49, 24), new eoc(10, 25)}), new oj0(30, new eoc[]{new eoc(24, 15), new eoc(46, 16)})), new foc(38, new int[]{6, 32, 58, 84, rv7.u1, 136, rv7.r2}, new oj0(30, new eoc[]{new eoc(4, rv7.G1), new eoc(18, 123)}), new oj0(28, new eoc[]{new eoc(13, 46), new eoc(32, 47)}), new oj0(30, new eoc[]{new eoc(48, 24), new eoc(14, 25)}), new oj0(30, new eoc[]{new eoc(42, 15), new eoc(32, 16)})), new foc(39, new int[]{6, 26, 54, 82, rv7.u1, rv7.T1, rv7.v2}, new oj0(30, new eoc[]{new eoc(20, rv7.B1), new eoc(4, rv7.C1)}), new oj0(28, new eoc[]{new eoc(40, 47), new eoc(7, 48)}), new oj0(30, new eoc[]{new eoc(43, 24), new eoc(22, 25)}), new oj0(30, new eoc[]{new eoc(10, 15), new eoc(67, 16)})), new foc(40, new int[]{6, 30, 58, 86, rv7.y1, rv7.X1, rv7.z2}, new oj0(30, new eoc[]{new eoc(19, rv7.C1), new eoc(6, rv7.D1)}), new oj0(28, new eoc[]{new eoc(18, 47), new eoc(31, 48)}), new oj0(30, new eoc[]{new eoc(34, 24), new eoc(34, 25)}), new oj0(30, new eoc[]{new eoc(20, 15), new eoc(61, 16)}))};
    }

    public static foc b(int i) {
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

    public static foc c(int i) {
        if (i >= 1 && i <= 40) {
            return f[i - 1];
        }
        id8.h();
        return null;
    }

    public final String toString() {
        return String.valueOf((int) this.a);
    }
}
