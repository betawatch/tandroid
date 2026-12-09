// default package

import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class omc {
    public static final int[] e = {31892, 34236, 39577, 42195, 48118, 51042, 55367, 58893, 63784, 68472, 70749, 76311, 79154, 84390, 87683, 92361, 96236, 102084, 102881, 110507, 110734, 117786, 119615, 126325, 127568, 133589, 136944, 141498, 145311, 150283, 152622, 158308, 161089, 167017};
    public static final omc[] f = a();
    public final byte a;
    public final int[] b;
    public final nj0[] c;
    public final int d;

    /* JADX WARN: Multi-variable type inference failed */
    public omc(int i, int[] iArr, nj0... nj0VarArr) {
        this.a = i;
        this.b = iArr;
        this.c = nj0VarArr;
        nj0 nj0Var = nj0VarArr[0];
        byte b = nj0Var.a;
        int i2 = 0;
        for (nmc nmcVar : (nmc[]) nj0Var.b) {
            i2 += (nmcVar.b + b) * nmcVar.a;
        }
        this.d = i2;
    }

    public static omc[] a() {
        int i = 10;
        omc omcVar = new omc(1, new int[0], new nj0(7, new nmc[]{new nmc(1, 19)}), new nj0(i, new nmc[]{new nmc(1, 16)}), new nj0(13, new nmc[]{new nmc(1, 13)}), new nj0(17, new nmc[]{new nmc(1, 9)}));
        int i2 = 22;
        omc omcVar2 = new omc(2, new int[]{6, 18}, new nj0(i, new nmc[]{new nmc(1, 34)}), new nj0(16, new nmc[]{new nmc(1, 28)}), new nj0(i2, new nmc[]{new nmc(1, 22)}), new nj0(28, new nmc[]{new nmc(1, 16)}));
        int i3 = 26;
        omc omcVar3 = new omc(3, new int[]{6, 22}, new nj0(15, new nmc[]{new nmc(1, 55)}), new nj0(i3, new nmc[]{new nmc(1, 44)}), new nj0(18, new nmc[]{new nmc(2, 17)}), new nj0(i2, new nmc[]{new nmc(2, 13)}));
        omc omcVar4 = new omc(4, new int[]{6, 26}, new nj0(20, new nmc[]{new nmc(1, 80)}), new nj0(18, new nmc[]{new nmc(2, 32)}), new nj0(i3, new nmc[]{new nmc(2, 24)}), new nj0(16, new nmc[]{new nmc(4, 9)}));
        omc omcVar5 = new omc(5, new int[]{6, 30}, new nj0(i3, new nmc[]{new nmc(1, dv7.s1)}), new nj0(24, new nmc[]{new nmc(2, 43)}), new nj0(18, new nmc[]{new nmc(2, 15), new nmc(2, 16)}), new nj0(22, new nmc[]{new nmc(2, 11), new nmc(2, 12)}));
        omc omcVar6 = new omc(6, new int[]{6, 34}, new nj0(18, new nmc[]{new nmc(2, 68)}), new nj0(16, new nmc[]{new nmc(4, 27)}), new nj0(24, new nmc[]{new nmc(4, 19)}), new nj0(28, new nmc[]{new nmc(4, 15)}));
        omc omcVar7 = new omc(7, new int[]{6, 22, 38}, new nj0(20, new nmc[]{new nmc(2, 78)}), new nj0(18, new nmc[]{new nmc(4, 31)}), new nj0(18, new nmc[]{new nmc(2, 14), new nmc(4, 15)}), new nj0(26, new nmc[]{new nmc(4, 13), new nmc(1, 14)}));
        int i4 = 22;
        omc omcVar8 = new omc(8, new int[]{6, 24, 42}, new nj0(24, new nmc[]{new nmc(2, 97)}), new nj0(i4, new nmc[]{new nmc(2, 38), new nmc(2, 39)}), new nj0(i4, new nmc[]{new nmc(4, 18), new nmc(2, 19)}), new nj0(26, new nmc[]{new nmc(4, 14), new nmc(2, 15)}));
        omc omcVar9 = new omc(9, new int[]{6, 26, 46}, new nj0(30, new nmc[]{new nmc(2, dv7.A1)}), new nj0(22, new nmc[]{new nmc(3, 36), new nmc(2, 37)}), new nj0(20, new nmc[]{new nmc(4, 16), new nmc(4, 17)}), new nj0(24, new nmc[]{new nmc(4, 12), new nmc(4, 13)}));
        omc omcVar10 = new omc(10, new int[]{6, 28, 50}, new nj0(18, new nmc[]{new nmc(2, 68), new nmc(2, 69)}), new nj0(26, new nmc[]{new nmc(4, 43), new nmc(1, 44)}), new nj0(24, new nmc[]{new nmc(6, 19), new nmc(2, 20)}), new nj0(28, new nmc[]{new nmc(6, 15), new nmc(2, 16)}));
        omc omcVar11 = new omc(11, new int[]{6, 30, 54}, new nj0(20, new nmc[]{new nmc(4, 81)}), new nj0(30, new nmc[]{new nmc(1, 50), new nmc(4, 51)}), new nj0(28, new nmc[]{new nmc(4, 22), new nmc(4, 23)}), new nj0(24, new nmc[]{new nmc(3, 12), new nmc(8, 13)}));
        omc omcVar12 = new omc(12, new int[]{6, 32, 58}, new nj0(24, new nmc[]{new nmc(2, 92), new nmc(2, 93)}), new nj0(22, new nmc[]{new nmc(6, 36), new nmc(2, 37)}), new nj0(26, new nmc[]{new nmc(4, 20), new nmc(6, 21)}), new nj0(28, new nmc[]{new nmc(7, 14), new nmc(4, 15)}));
        omc omcVar13 = new omc(13, new int[]{6, 34, 62}, new nj0(26, new nmc[]{new nmc(4, dv7.r1)}), new nj0(22, new nmc[]{new nmc(8, 37), new nmc(1, 38)}), new nj0(24, new nmc[]{new nmc(8, 20), new nmc(4, 21)}), new nj0(22, new nmc[]{new nmc(12, 11), new nmc(4, 12)}));
        omc omcVar14 = new omc(14, new int[]{6, 26, 46, 66}, new nj0(30, new nmc[]{new nmc(3, dv7.z1), new nmc(1, dv7.A1)}), new nj0(24, new nmc[]{new nmc(4, 40), new nmc(5, 41)}), new nj0(20, new nmc[]{new nmc(11, 16), new nmc(5, 17)}), new nj0(24, new nmc[]{new nmc(11, 12), new nmc(5, 13)}));
        omc omcVar15 = new omc(15, new int[]{6, 26, 48, 70}, new nj0(22, new nmc[]{new nmc(5, 87), new nmc(1, 88)}), new nj0(24, new nmc[]{new nmc(5, 41), new nmc(5, 42)}), new nj0(30, new nmc[]{new nmc(5, 24), new nmc(7, 25)}), new nj0(24, new nmc[]{new nmc(11, 12), new nmc(7, 13)}));
        omc omcVar16 = new omc(16, new int[]{6, 26, 50, 74}, new nj0(24, new nmc[]{new nmc(5, 98), new nmc(1, 99)}), new nj0(28, new nmc[]{new nmc(7, 45), new nmc(3, 46)}), new nj0(24, new nmc[]{new nmc(15, 19), new nmc(2, 20)}), new nj0(30, new nmc[]{new nmc(3, 15), new nmc(13, 16)}));
        omc omcVar17 = new omc(17, new int[]{6, 30, 54, 78}, new nj0(28, new nmc[]{new nmc(1, dv7.r1), new nmc(5, dv7.s1)}), new nj0(28, new nmc[]{new nmc(10, 46), new nmc(1, 47)}), new nj0(28, new nmc[]{new nmc(1, 22), new nmc(15, 23)}), new nj0(28, new nmc[]{new nmc(2, 14), new nmc(17, 15)}));
        omc omcVar18 = new omc(18, new int[]{6, 30, 56, 82}, new nj0(30, new nmc[]{new nmc(5, dv7.E1), new nmc(1, dv7.F1)}), new nj0(26, new nmc[]{new nmc(9, 43), new nmc(4, 44)}), new nj0(28, new nmc[]{new nmc(17, 22), new nmc(1, 23)}), new nj0(28, new nmc[]{new nmc(2, 14), new nmc(19, 15)}));
        omc omcVar19 = new omc(19, new int[]{6, 30, 58, 86}, new nj0(28, new nmc[]{new nmc(3, dv7.x1), new nmc(4, dv7.y1)}), new nj0(26, new nmc[]{new nmc(3, 44), new nmc(11, 45)}), new nj0(26, new nmc[]{new nmc(17, 21), new nmc(4, 22)}), new nj0(26, new nmc[]{new nmc(9, 13), new nmc(16, 14)}));
        int i5 = 28;
        omc omcVar20 = new omc(20, new int[]{6, 34, 62, 90}, new nj0(28, new nmc[]{new nmc(3, dv7.r1), new nmc(5, dv7.s1)}), new nj0(26, new nmc[]{new nmc(3, 41), new nmc(13, 42)}), new nj0(30, new nmc[]{new nmc(15, 24), new nmc(5, 25)}), new nj0(i5, new nmc[]{new nmc(15, 15), new nmc(10, 16)}));
        omc omcVar21 = new omc(21, new int[]{6, 28, 50, 72, 94}, new nj0(i5, new nmc[]{new nmc(4, dv7.A1), new nmc(4, dv7.B1)}), new nj0(26, new nmc[]{new nmc(17, 42)}), new nj0(28, new nmc[]{new nmc(17, 22), new nmc(6, 23)}), new nj0(30, new nmc[]{new nmc(19, 16), new nmc(6, 17)}));
        int i6 = 28;
        int i7 = 28;
        return new omc[]{omcVar, omcVar2, omcVar3, omcVar4, omcVar5, omcVar6, omcVar7, omcVar8, omcVar9, omcVar10, omcVar11, omcVar12, omcVar13, omcVar14, omcVar15, omcVar16, omcVar17, omcVar18, omcVar19, omcVar20, omcVar21, new omc(22, new int[]{6, 26, 50, 74, 98}, new nj0(i6, new nmc[]{new nmc(2, dv7.v1), new nmc(7, dv7.w1)}), new nj0(i6, new nmc[]{new nmc(17, 46)}), new nj0(30, new nmc[]{new nmc(7, 24), new nmc(16, 25)}), new nj0(24, new nmc[]{new nmc(34, 13)})), new omc(23, new int[]{6, 30, 54, 78, dv7.m1}, new nj0(30, new nmc[]{new nmc(4, dv7.F1), new nmc(5, dv7.G1)}), new nj0(28, new nmc[]{new nmc(4, 47), new nmc(14, 48)}), new nj0(30, new nmc[]{new nmc(11, 24), new nmc(14, 25)}), new nj0(30, new nmc[]{new nmc(16, 15), new nmc(14, 16)})), new omc(24, new int[]{6, 28, 54, 80, dv7.q1}, new nj0(30, new nmc[]{new nmc(6, dv7.B1), new nmc(4, dv7.C1)}), new nj0(28, new nmc[]{new nmc(6, 45), new nmc(14, 46)}), new nj0(30, new nmc[]{new nmc(11, 24), new nmc(16, 25)}), new nj0(30, new nmc[]{new nmc(30, 16), new nmc(2, 17)})), new omc(25, new int[]{6, 32, 58, 84, dv7.u1}, new nj0(26, new nmc[]{new nmc(8, dv7.q1), new nmc(4, dv7.r1)}), new nj0(28, new nmc[]{new nmc(8, 47), new nmc(13, 48)}), new nj0(30, new nmc[]{new nmc(7, 24), new nmc(22, 25)}), new nj0(30, new nmc[]{new nmc(22, 15), new nmc(13, 16)})), new omc(26, new int[]{6, 30, 58, 86, dv7.y1}, new nj0(i7, new nmc[]{new nmc(10, dv7.y1), new nmc(2, dv7.z1)}), new nj0(i7, new nmc[]{new nmc(19, 46), new nmc(4, 47)}), new nj0(28, new nmc[]{new nmc(28, 22), new nmc(6, 23)}), new nj0(30, new nmc[]{new nmc(33, 16), new nmc(4, 17)})), new omc(27, new int[]{6, 34, 62, 90, dv7.C1}, new nj0(30, new nmc[]{new nmc(8, dv7.G1), new nmc(4, 123)}), new nj0(28, new nmc[]{new nmc(22, 45), new nmc(3, 46)}), new nj0(30, new nmc[]{new nmc(8, 23), new nmc(26, 24)}), new nj0(30, new nmc[]{new nmc(12, 15), new nmc(28, 16)})), new omc(28, new int[]{6, 26, 50, 74, 98, dv7.G1}, new nj0(30, new nmc[]{new nmc(3, dv7.B1), new nmc(10, dv7.C1)}), new nj0(28, new nmc[]{new nmc(3, 45), new nmc(23, 46)}), new nj0(30, new nmc[]{new nmc(4, 24), new nmc(31, 25)}), new nj0(30, new nmc[]{new nmc(11, 15), new nmc(31, 16)})), new omc(29, new int[]{6, 30, 54, 78, dv7.m1, dv7.J1}, new nj0(30, new nmc[]{new nmc(7, dv7.A1), new nmc(7, dv7.B1)}), new nj0(28, new nmc[]{new nmc(21, 45), new nmc(7, 46)}), new nj0(30, new nmc[]{new nmc(1, 23), new nmc(37, 24)}), new nj0(30, new nmc[]{new nmc(19, 15), new nmc(26, 16)})), new omc(30, new int[]{6, 26, 52, 78, dv7.o1, dv7.N1}, new nj0(30, new nmc[]{new nmc(5, dv7.z1), new nmc(10, dv7.A1)}), new nj0(28, new nmc[]{new nmc(19, 47), new nmc(10, 48)}), new nj0(30, new nmc[]{new nmc(15, 24), new nmc(25, 25)}), new nj0(30, new nmc[]{new nmc(23, 15), new nmc(25, 16)})), new omc(31, new int[]{6, 30, 56, 82, dv7.s1, dv7.R1}, new nj0(30, new nmc[]{new nmc(13, dv7.z1), new nmc(3, dv7.A1)}), new nj0(28, new nmc[]{new nmc(2, 46), new nmc(29, 47)}), new nj0(30, new nmc[]{new nmc(42, 24), new nmc(1, 25)}), new nj0(30, new nmc[]{new nmc(23, 15), new nmc(28, 16)})), new omc(32, new int[]{6, 34, 60, 86, dv7.w1, dv7.T1}, new nj0(30, new nmc[]{new nmc(17, dv7.z1)}), new nj0(28, new nmc[]{new nmc(10, 46), new nmc(23, 47)}), new nj0(30, new nmc[]{new nmc(10, 24), new nmc(35, 25)}), new nj0(30, new nmc[]{new nmc(19, 15), new nmc(35, 16)})), new omc(33, new int[]{6, 30, 58, 86, dv7.y1, dv7.X1}, new nj0(30, new nmc[]{new nmc(17, dv7.z1), new nmc(1, dv7.A1)}), new nj0(28, new nmc[]{new nmc(14, 46), new nmc(21, 47)}), new nj0(30, new nmc[]{new nmc(29, 24), new nmc(19, 25)}), new nj0(30, new nmc[]{new nmc(11, 15), new nmc(46, 16)})), new omc(34, new int[]{6, 34, 62, 90, dv7.C1, dv7.b2}, new nj0(30, new nmc[]{new nmc(13, dv7.z1), new nmc(6, dv7.A1)}), new nj0(28, new nmc[]{new nmc(14, 46), new nmc(23, 47)}), new nj0(30, new nmc[]{new nmc(44, 24), new nmc(7, 25)}), new nj0(30, new nmc[]{new nmc(59, 16), new nmc(1, 17)})), new omc(35, new int[]{6, 30, 54, 78, dv7.m1, dv7.J1, dv7.f2}, new nj0(30, new nmc[]{new nmc(12, dv7.F1), new nmc(7, dv7.G1)}), new nj0(28, new nmc[]{new nmc(12, 47), new nmc(26, 48)}), new nj0(30, new nmc[]{new nmc(39, 24), new nmc(14, 25)}), new nj0(30, new nmc[]{new nmc(22, 15), new nmc(41, 16)})), new omc(36, new int[]{6, 24, 50, 76, dv7.m1, 128, dv7.j2}, new nj0(30, new nmc[]{new nmc(6, dv7.F1), new nmc(14, dv7.G1)}), new nj0(28, new nmc[]{new nmc(6, 47), new nmc(34, 48)}), new nj0(30, new nmc[]{new nmc(46, 24), new nmc(10, 25)}), new nj0(30, new nmc[]{new nmc(2, 15), new nmc(64, 16)})), new omc(37, new int[]{6, 28, 54, 80, dv7.q1, dv7.P1, dv7.n2}, new nj0(30, new nmc[]{new nmc(17, dv7.G1), new nmc(4, 123)}), new nj0(28, new nmc[]{new nmc(29, 46), new nmc(14, 47)}), new nj0(30, new nmc[]{new nmc(49, 24), new nmc(10, 25)}), new nj0(30, new nmc[]{new nmc(24, 15), new nmc(46, 16)})), new omc(38, new int[]{6, 32, 58, 84, dv7.u1, 136, dv7.r2}, new nj0(30, new nmc[]{new nmc(4, dv7.G1), new nmc(18, 123)}), new nj0(28, new nmc[]{new nmc(13, 46), new nmc(32, 47)}), new nj0(30, new nmc[]{new nmc(48, 24), new nmc(14, 25)}), new nj0(30, new nmc[]{new nmc(42, 15), new nmc(32, 16)})), new omc(39, new int[]{6, 26, 54, 82, dv7.u1, dv7.T1, dv7.v2}, new nj0(30, new nmc[]{new nmc(20, dv7.B1), new nmc(4, dv7.C1)}), new nj0(28, new nmc[]{new nmc(40, 47), new nmc(7, 48)}), new nj0(30, new nmc[]{new nmc(43, 24), new nmc(22, 25)}), new nj0(30, new nmc[]{new nmc(10, 15), new nmc(67, 16)})), new omc(40, new int[]{6, 30, 58, 86, dv7.y1, dv7.X1, dv7.z2}, new nj0(30, new nmc[]{new nmc(19, dv7.C1), new nmc(6, dv7.D1)}), new nj0(28, new nmc[]{new nmc(18, 47), new nmc(31, 48)}), new nj0(30, new nmc[]{new nmc(34, 24), new nmc(34, 25)}), new nj0(30, new nmc[]{new nmc(20, 15), new nmc(61, 16)}))};
    }

    public static omc b(int i) {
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

    public static omc c(int i) {
        if (i >= 1 && i <= 40) {
            return f[i - 1];
        }
        mc8.i();
        return null;
    }

    public final String toString() {
        return String.valueOf((int) this.a);
    }
}
