// default package

import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class fmc {
    public static final int[] e = {31892, 34236, 39577, 42195, 48118, 51042, 55367, 58893, 63784, 68472, 70749, 76311, 79154, 84390, 87683, 92361, 96236, 102084, 102881, 110507, 110734, 117786, 119615, 126325, 127568, 133589, 136944, 141498, 145311, 150283, 152622, 158308, 161089, 167017};
    public static final fmc[] f = a();
    public final byte a;
    public final int[] b;
    public final oj0[] c;
    public final int d;

    /* JADX WARN: Multi-variable type inference failed */
    public fmc(int i, int[] iArr, oj0... oj0VarArr) {
        this.a = i;
        this.b = iArr;
        this.c = oj0VarArr;
        oj0 oj0Var = oj0VarArr[0];
        byte b = oj0Var.a;
        int i2 = 0;
        for (emc emcVar : (emc[]) oj0Var.b) {
            i2 += (emcVar.b + b) * emcVar.a;
        }
        this.d = i2;
    }

    public static fmc[] a() {
        int i = 10;
        fmc fmcVar = new fmc(1, new int[0], new oj0(7, new emc[]{new emc(1, 19)}), new oj0(i, new emc[]{new emc(1, 16)}), new oj0(13, new emc[]{new emc(1, 13)}), new oj0(17, new emc[]{new emc(1, 9)}));
        int i2 = 22;
        fmc fmcVar2 = new fmc(2, new int[]{6, 18}, new oj0(i, new emc[]{new emc(1, 34)}), new oj0(16, new emc[]{new emc(1, 28)}), new oj0(i2, new emc[]{new emc(1, 22)}), new oj0(28, new emc[]{new emc(1, 16)}));
        int i3 = 26;
        fmc fmcVar3 = new fmc(3, new int[]{6, 22}, new oj0(15, new emc[]{new emc(1, 55)}), new oj0(i3, new emc[]{new emc(1, 44)}), new oj0(18, new emc[]{new emc(2, 17)}), new oj0(i2, new emc[]{new emc(2, 13)}));
        fmc fmcVar4 = new fmc(4, new int[]{6, 26}, new oj0(20, new emc[]{new emc(1, 80)}), new oj0(18, new emc[]{new emc(2, 32)}), new oj0(i3, new emc[]{new emc(2, 24)}), new oj0(16, new emc[]{new emc(4, 9)}));
        fmc fmcVar5 = new fmc(5, new int[]{6, 30}, new oj0(i3, new emc[]{new emc(1, ru7.s1)}), new oj0(24, new emc[]{new emc(2, 43)}), new oj0(18, new emc[]{new emc(2, 15), new emc(2, 16)}), new oj0(22, new emc[]{new emc(2, 11), new emc(2, 12)}));
        fmc fmcVar6 = new fmc(6, new int[]{6, 34}, new oj0(18, new emc[]{new emc(2, 68)}), new oj0(16, new emc[]{new emc(4, 27)}), new oj0(24, new emc[]{new emc(4, 19)}), new oj0(28, new emc[]{new emc(4, 15)}));
        fmc fmcVar7 = new fmc(7, new int[]{6, 22, 38}, new oj0(20, new emc[]{new emc(2, 78)}), new oj0(18, new emc[]{new emc(4, 31)}), new oj0(18, new emc[]{new emc(2, 14), new emc(4, 15)}), new oj0(26, new emc[]{new emc(4, 13), new emc(1, 14)}));
        int i4 = 22;
        fmc fmcVar8 = new fmc(8, new int[]{6, 24, 42}, new oj0(24, new emc[]{new emc(2, 97)}), new oj0(i4, new emc[]{new emc(2, 38), new emc(2, 39)}), new oj0(i4, new emc[]{new emc(4, 18), new emc(2, 19)}), new oj0(26, new emc[]{new emc(4, 14), new emc(2, 15)}));
        fmc fmcVar9 = new fmc(9, new int[]{6, 26, 46}, new oj0(30, new emc[]{new emc(2, ru7.A1)}), new oj0(22, new emc[]{new emc(3, 36), new emc(2, 37)}), new oj0(20, new emc[]{new emc(4, 16), new emc(4, 17)}), new oj0(24, new emc[]{new emc(4, 12), new emc(4, 13)}));
        fmc fmcVar10 = new fmc(10, new int[]{6, 28, 50}, new oj0(18, new emc[]{new emc(2, 68), new emc(2, 69)}), new oj0(26, new emc[]{new emc(4, 43), new emc(1, 44)}), new oj0(24, new emc[]{new emc(6, 19), new emc(2, 20)}), new oj0(28, new emc[]{new emc(6, 15), new emc(2, 16)}));
        fmc fmcVar11 = new fmc(11, new int[]{6, 30, 54}, new oj0(20, new emc[]{new emc(4, 81)}), new oj0(30, new emc[]{new emc(1, 50), new emc(4, 51)}), new oj0(28, new emc[]{new emc(4, 22), new emc(4, 23)}), new oj0(24, new emc[]{new emc(3, 12), new emc(8, 13)}));
        fmc fmcVar12 = new fmc(12, new int[]{6, 32, 58}, new oj0(24, new emc[]{new emc(2, 92), new emc(2, 93)}), new oj0(22, new emc[]{new emc(6, 36), new emc(2, 37)}), new oj0(26, new emc[]{new emc(4, 20), new emc(6, 21)}), new oj0(28, new emc[]{new emc(7, 14), new emc(4, 15)}));
        fmc fmcVar13 = new fmc(13, new int[]{6, 34, 62}, new oj0(26, new emc[]{new emc(4, ru7.r1)}), new oj0(22, new emc[]{new emc(8, 37), new emc(1, 38)}), new oj0(24, new emc[]{new emc(8, 20), new emc(4, 21)}), new oj0(22, new emc[]{new emc(12, 11), new emc(4, 12)}));
        fmc fmcVar14 = new fmc(14, new int[]{6, 26, 46, 66}, new oj0(30, new emc[]{new emc(3, ru7.z1), new emc(1, ru7.A1)}), new oj0(24, new emc[]{new emc(4, 40), new emc(5, 41)}), new oj0(20, new emc[]{new emc(11, 16), new emc(5, 17)}), new oj0(24, new emc[]{new emc(11, 12), new emc(5, 13)}));
        fmc fmcVar15 = new fmc(15, new int[]{6, 26, 48, 70}, new oj0(22, new emc[]{new emc(5, 87), new emc(1, 88)}), new oj0(24, new emc[]{new emc(5, 41), new emc(5, 42)}), new oj0(30, new emc[]{new emc(5, 24), new emc(7, 25)}), new oj0(24, new emc[]{new emc(11, 12), new emc(7, 13)}));
        fmc fmcVar16 = new fmc(16, new int[]{6, 26, 50, 74}, new oj0(24, new emc[]{new emc(5, 98), new emc(1, 99)}), new oj0(28, new emc[]{new emc(7, 45), new emc(3, 46)}), new oj0(24, new emc[]{new emc(15, 19), new emc(2, 20)}), new oj0(30, new emc[]{new emc(3, 15), new emc(13, 16)}));
        fmc fmcVar17 = new fmc(17, new int[]{6, 30, 54, 78}, new oj0(28, new emc[]{new emc(1, ru7.r1), new emc(5, ru7.s1)}), new oj0(28, new emc[]{new emc(10, 46), new emc(1, 47)}), new oj0(28, new emc[]{new emc(1, 22), new emc(15, 23)}), new oj0(28, new emc[]{new emc(2, 14), new emc(17, 15)}));
        fmc fmcVar18 = new fmc(18, new int[]{6, 30, 56, 82}, new oj0(30, new emc[]{new emc(5, ru7.E1), new emc(1, ru7.F1)}), new oj0(26, new emc[]{new emc(9, 43), new emc(4, 44)}), new oj0(28, new emc[]{new emc(17, 22), new emc(1, 23)}), new oj0(28, new emc[]{new emc(2, 14), new emc(19, 15)}));
        fmc fmcVar19 = new fmc(19, new int[]{6, 30, 58, 86}, new oj0(28, new emc[]{new emc(3, ru7.x1), new emc(4, ru7.y1)}), new oj0(26, new emc[]{new emc(3, 44), new emc(11, 45)}), new oj0(26, new emc[]{new emc(17, 21), new emc(4, 22)}), new oj0(26, new emc[]{new emc(9, 13), new emc(16, 14)}));
        int i5 = 28;
        fmc fmcVar20 = new fmc(20, new int[]{6, 34, 62, 90}, new oj0(28, new emc[]{new emc(3, ru7.r1), new emc(5, ru7.s1)}), new oj0(26, new emc[]{new emc(3, 41), new emc(13, 42)}), new oj0(30, new emc[]{new emc(15, 24), new emc(5, 25)}), new oj0(i5, new emc[]{new emc(15, 15), new emc(10, 16)}));
        fmc fmcVar21 = new fmc(21, new int[]{6, 28, 50, 72, 94}, new oj0(i5, new emc[]{new emc(4, ru7.A1), new emc(4, ru7.B1)}), new oj0(26, new emc[]{new emc(17, 42)}), new oj0(28, new emc[]{new emc(17, 22), new emc(6, 23)}), new oj0(30, new emc[]{new emc(19, 16), new emc(6, 17)}));
        int i6 = 28;
        int i7 = 28;
        return new fmc[]{fmcVar, fmcVar2, fmcVar3, fmcVar4, fmcVar5, fmcVar6, fmcVar7, fmcVar8, fmcVar9, fmcVar10, fmcVar11, fmcVar12, fmcVar13, fmcVar14, fmcVar15, fmcVar16, fmcVar17, fmcVar18, fmcVar19, fmcVar20, fmcVar21, new fmc(22, new int[]{6, 26, 50, 74, 98}, new oj0(i6, new emc[]{new emc(2, ru7.v1), new emc(7, ru7.w1)}), new oj0(i6, new emc[]{new emc(17, 46)}), new oj0(30, new emc[]{new emc(7, 24), new emc(16, 25)}), new oj0(24, new emc[]{new emc(34, 13)})), new fmc(23, new int[]{6, 30, 54, 78, ru7.m1}, new oj0(30, new emc[]{new emc(4, ru7.F1), new emc(5, ru7.G1)}), new oj0(28, new emc[]{new emc(4, 47), new emc(14, 48)}), new oj0(30, new emc[]{new emc(11, 24), new emc(14, 25)}), new oj0(30, new emc[]{new emc(16, 15), new emc(14, 16)})), new fmc(24, new int[]{6, 28, 54, 80, ru7.q1}, new oj0(30, new emc[]{new emc(6, ru7.B1), new emc(4, ru7.C1)}), new oj0(28, new emc[]{new emc(6, 45), new emc(14, 46)}), new oj0(30, new emc[]{new emc(11, 24), new emc(16, 25)}), new oj0(30, new emc[]{new emc(30, 16), new emc(2, 17)})), new fmc(25, new int[]{6, 32, 58, 84, ru7.u1}, new oj0(26, new emc[]{new emc(8, ru7.q1), new emc(4, ru7.r1)}), new oj0(28, new emc[]{new emc(8, 47), new emc(13, 48)}), new oj0(30, new emc[]{new emc(7, 24), new emc(22, 25)}), new oj0(30, new emc[]{new emc(22, 15), new emc(13, 16)})), new fmc(26, new int[]{6, 30, 58, 86, ru7.y1}, new oj0(i7, new emc[]{new emc(10, ru7.y1), new emc(2, ru7.z1)}), new oj0(i7, new emc[]{new emc(19, 46), new emc(4, 47)}), new oj0(28, new emc[]{new emc(28, 22), new emc(6, 23)}), new oj0(30, new emc[]{new emc(33, 16), new emc(4, 17)})), new fmc(27, new int[]{6, 34, 62, 90, ru7.C1}, new oj0(30, new emc[]{new emc(8, ru7.G1), new emc(4, 123)}), new oj0(28, new emc[]{new emc(22, 45), new emc(3, 46)}), new oj0(30, new emc[]{new emc(8, 23), new emc(26, 24)}), new oj0(30, new emc[]{new emc(12, 15), new emc(28, 16)})), new fmc(28, new int[]{6, 26, 50, 74, 98, ru7.G1}, new oj0(30, new emc[]{new emc(3, ru7.B1), new emc(10, ru7.C1)}), new oj0(28, new emc[]{new emc(3, 45), new emc(23, 46)}), new oj0(30, new emc[]{new emc(4, 24), new emc(31, 25)}), new oj0(30, new emc[]{new emc(11, 15), new emc(31, 16)})), new fmc(29, new int[]{6, 30, 54, 78, ru7.m1, ru7.J1}, new oj0(30, new emc[]{new emc(7, ru7.A1), new emc(7, ru7.B1)}), new oj0(28, new emc[]{new emc(21, 45), new emc(7, 46)}), new oj0(30, new emc[]{new emc(1, 23), new emc(37, 24)}), new oj0(30, new emc[]{new emc(19, 15), new emc(26, 16)})), new fmc(30, new int[]{6, 26, 52, 78, ru7.o1, ru7.N1}, new oj0(30, new emc[]{new emc(5, ru7.z1), new emc(10, ru7.A1)}), new oj0(28, new emc[]{new emc(19, 47), new emc(10, 48)}), new oj0(30, new emc[]{new emc(15, 24), new emc(25, 25)}), new oj0(30, new emc[]{new emc(23, 15), new emc(25, 16)})), new fmc(31, new int[]{6, 30, 56, 82, ru7.s1, ru7.R1}, new oj0(30, new emc[]{new emc(13, ru7.z1), new emc(3, ru7.A1)}), new oj0(28, new emc[]{new emc(2, 46), new emc(29, 47)}), new oj0(30, new emc[]{new emc(42, 24), new emc(1, 25)}), new oj0(30, new emc[]{new emc(23, 15), new emc(28, 16)})), new fmc(32, new int[]{6, 34, 60, 86, ru7.w1, ru7.T1}, new oj0(30, new emc[]{new emc(17, ru7.z1)}), new oj0(28, new emc[]{new emc(10, 46), new emc(23, 47)}), new oj0(30, new emc[]{new emc(10, 24), new emc(35, 25)}), new oj0(30, new emc[]{new emc(19, 15), new emc(35, 16)})), new fmc(33, new int[]{6, 30, 58, 86, ru7.y1, ru7.X1}, new oj0(30, new emc[]{new emc(17, ru7.z1), new emc(1, ru7.A1)}), new oj0(28, new emc[]{new emc(14, 46), new emc(21, 47)}), new oj0(30, new emc[]{new emc(29, 24), new emc(19, 25)}), new oj0(30, new emc[]{new emc(11, 15), new emc(46, 16)})), new fmc(34, new int[]{6, 34, 62, 90, ru7.C1, ru7.b2}, new oj0(30, new emc[]{new emc(13, ru7.z1), new emc(6, ru7.A1)}), new oj0(28, new emc[]{new emc(14, 46), new emc(23, 47)}), new oj0(30, new emc[]{new emc(44, 24), new emc(7, 25)}), new oj0(30, new emc[]{new emc(59, 16), new emc(1, 17)})), new fmc(35, new int[]{6, 30, 54, 78, ru7.m1, ru7.J1, ru7.f2}, new oj0(30, new emc[]{new emc(12, ru7.F1), new emc(7, ru7.G1)}), new oj0(28, new emc[]{new emc(12, 47), new emc(26, 48)}), new oj0(30, new emc[]{new emc(39, 24), new emc(14, 25)}), new oj0(30, new emc[]{new emc(22, 15), new emc(41, 16)})), new fmc(36, new int[]{6, 24, 50, 76, ru7.m1, 128, ru7.j2}, new oj0(30, new emc[]{new emc(6, ru7.F1), new emc(14, ru7.G1)}), new oj0(28, new emc[]{new emc(6, 47), new emc(34, 48)}), new oj0(30, new emc[]{new emc(46, 24), new emc(10, 25)}), new oj0(30, new emc[]{new emc(2, 15), new emc(64, 16)})), new fmc(37, new int[]{6, 28, 54, 80, ru7.q1, ru7.P1, ru7.n2}, new oj0(30, new emc[]{new emc(17, ru7.G1), new emc(4, 123)}), new oj0(28, new emc[]{new emc(29, 46), new emc(14, 47)}), new oj0(30, new emc[]{new emc(49, 24), new emc(10, 25)}), new oj0(30, new emc[]{new emc(24, 15), new emc(46, 16)})), new fmc(38, new int[]{6, 32, 58, 84, ru7.u1, 136, ru7.r2}, new oj0(30, new emc[]{new emc(4, ru7.G1), new emc(18, 123)}), new oj0(28, new emc[]{new emc(13, 46), new emc(32, 47)}), new oj0(30, new emc[]{new emc(48, 24), new emc(14, 25)}), new oj0(30, new emc[]{new emc(42, 15), new emc(32, 16)})), new fmc(39, new int[]{6, 26, 54, 82, ru7.u1, ru7.T1, ru7.v2}, new oj0(30, new emc[]{new emc(20, ru7.B1), new emc(4, ru7.C1)}), new oj0(28, new emc[]{new emc(40, 47), new emc(7, 48)}), new oj0(30, new emc[]{new emc(43, 24), new emc(22, 25)}), new oj0(30, new emc[]{new emc(10, 15), new emc(67, 16)})), new fmc(40, new int[]{6, 30, 58, 86, ru7.y1, ru7.X1, ru7.z2}, new oj0(30, new emc[]{new emc(19, ru7.C1), new emc(6, ru7.D1)}), new oj0(28, new emc[]{new emc(18, 47), new emc(31, 48)}), new oj0(30, new emc[]{new emc(34, 24), new emc(34, 25)}), new oj0(30, new emc[]{new emc(20, 15), new emc(61, 16)}))};
    }

    public static fmc b(int i) {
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

    public static fmc c(int i) {
        if (i >= 1 && i <= 40) {
            return f[i - 1];
        }
        dc8.i();
        return null;
    }

    public final String toString() {
        return String.valueOf((int) this.a);
    }
}
