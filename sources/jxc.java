// default package

import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class jxc {
    public static final int[] e = {31892, 34236, 39577, 42195, 48118, 51042, 55367, 58893, 63784, 68472, 70749, 76311, 79154, 84390, 87683, 92361, 96236, 102084, 102881, 110507, 110734, 117786, 119615, 126325, 127568, 133589, 136944, 141498, 145311, 150283, 152622, 158308, 161089, 167017};
    public static final jxc[] f = a();
    public final byte a;
    public final int[] b;
    public final p5e[] c;
    public final int d;

    /* JADX WARN: Multi-variable type inference failed */
    public jxc(int i, int[] iArr, p5e... p5eVarArr) {
        this.a = i;
        this.b = iArr;
        this.c = p5eVarArr;
        p5e p5eVar = p5eVarArr[0];
        byte b = p5eVar.a;
        int i2 = 0;
        for (ixc ixcVar : (ixc[]) p5eVar.b) {
            i2 += (ixcVar.b + b) * ixcVar.a;
        }
        this.d = i2;
    }

    public static jxc[] a() {
        int i = 10;
        jxc jxcVar = new jxc(1, new int[0], new p5e(7, new ixc[]{new ixc(1, 19)}), new p5e(i, new ixc[]{new ixc(1, 16)}), new p5e(13, new ixc[]{new ixc(1, 13)}), new p5e(17, new ixc[]{new ixc(1, 9)}));
        int i2 = 22;
        jxc jxcVar2 = new jxc(2, new int[]{6, 18}, new p5e(i, new ixc[]{new ixc(1, 34)}), new p5e(16, new ixc[]{new ixc(1, 28)}), new p5e(i2, new ixc[]{new ixc(1, 22)}), new p5e(28, new ixc[]{new ixc(1, 16)}));
        int i3 = 26;
        jxc jxcVar3 = new jxc(3, new int[]{6, 22}, new p5e(15, new ixc[]{new ixc(1, 55)}), new p5e(i3, new ixc[]{new ixc(1, 44)}), new p5e(18, new ixc[]{new ixc(2, 17)}), new p5e(i2, new ixc[]{new ixc(2, 13)}));
        jxc jxcVar4 = new jxc(4, new int[]{6, 26}, new p5e(20, new ixc[]{new ixc(1, 80)}), new p5e(18, new ixc[]{new ixc(2, 32)}), new p5e(i3, new ixc[]{new ixc(2, 24)}), new p5e(16, new ixc[]{new ixc(4, 9)}));
        jxc jxcVar5 = new jxc(5, new int[]{6, 30}, new p5e(i3, new ixc[]{new ixc(1, v18.s1)}), new p5e(24, new ixc[]{new ixc(2, 43)}), new p5e(18, new ixc[]{new ixc(2, 15), new ixc(2, 16)}), new p5e(22, new ixc[]{new ixc(2, 11), new ixc(2, 12)}));
        jxc jxcVar6 = new jxc(6, new int[]{6, 34}, new p5e(18, new ixc[]{new ixc(2, 68)}), new p5e(16, new ixc[]{new ixc(4, 27)}), new p5e(24, new ixc[]{new ixc(4, 19)}), new p5e(28, new ixc[]{new ixc(4, 15)}));
        jxc jxcVar7 = new jxc(7, new int[]{6, 22, 38}, new p5e(20, new ixc[]{new ixc(2, 78)}), new p5e(18, new ixc[]{new ixc(4, 31)}), new p5e(18, new ixc[]{new ixc(2, 14), new ixc(4, 15)}), new p5e(26, new ixc[]{new ixc(4, 13), new ixc(1, 14)}));
        int i4 = 22;
        jxc jxcVar8 = new jxc(8, new int[]{6, 24, 42}, new p5e(24, new ixc[]{new ixc(2, 97)}), new p5e(i4, new ixc[]{new ixc(2, 38), new ixc(2, 39)}), new p5e(i4, new ixc[]{new ixc(4, 18), new ixc(2, 19)}), new p5e(26, new ixc[]{new ixc(4, 14), new ixc(2, 15)}));
        jxc jxcVar9 = new jxc(9, new int[]{6, 26, 46}, new p5e(30, new ixc[]{new ixc(2, v18.A1)}), new p5e(22, new ixc[]{new ixc(3, 36), new ixc(2, 37)}), new p5e(20, new ixc[]{new ixc(4, 16), new ixc(4, 17)}), new p5e(24, new ixc[]{new ixc(4, 12), new ixc(4, 13)}));
        jxc jxcVar10 = new jxc(10, new int[]{6, 28, 50}, new p5e(18, new ixc[]{new ixc(2, 68), new ixc(2, 69)}), new p5e(26, new ixc[]{new ixc(4, 43), new ixc(1, 44)}), new p5e(24, new ixc[]{new ixc(6, 19), new ixc(2, 20)}), new p5e(28, new ixc[]{new ixc(6, 15), new ixc(2, 16)}));
        jxc jxcVar11 = new jxc(11, new int[]{6, 30, 54}, new p5e(20, new ixc[]{new ixc(4, 81)}), new p5e(30, new ixc[]{new ixc(1, 50), new ixc(4, 51)}), new p5e(28, new ixc[]{new ixc(4, 22), new ixc(4, 23)}), new p5e(24, new ixc[]{new ixc(3, 12), new ixc(8, 13)}));
        jxc jxcVar12 = new jxc(12, new int[]{6, 32, 58}, new p5e(24, new ixc[]{new ixc(2, 92), new ixc(2, 93)}), new p5e(22, new ixc[]{new ixc(6, 36), new ixc(2, 37)}), new p5e(26, new ixc[]{new ixc(4, 20), new ixc(6, 21)}), new p5e(28, new ixc[]{new ixc(7, 14), new ixc(4, 15)}));
        jxc jxcVar13 = new jxc(13, new int[]{6, 34, 62}, new p5e(26, new ixc[]{new ixc(4, v18.r1)}), new p5e(22, new ixc[]{new ixc(8, 37), new ixc(1, 38)}), new p5e(24, new ixc[]{new ixc(8, 20), new ixc(4, 21)}), new p5e(22, new ixc[]{new ixc(12, 11), new ixc(4, 12)}));
        jxc jxcVar14 = new jxc(14, new int[]{6, 26, 46, 66}, new p5e(30, new ixc[]{new ixc(3, v18.z1), new ixc(1, v18.A1)}), new p5e(24, new ixc[]{new ixc(4, 40), new ixc(5, 41)}), new p5e(20, new ixc[]{new ixc(11, 16), new ixc(5, 17)}), new p5e(24, new ixc[]{new ixc(11, 12), new ixc(5, 13)}));
        jxc jxcVar15 = new jxc(15, new int[]{6, 26, 48, 70}, new p5e(22, new ixc[]{new ixc(5, 87), new ixc(1, 88)}), new p5e(24, new ixc[]{new ixc(5, 41), new ixc(5, 42)}), new p5e(30, new ixc[]{new ixc(5, 24), new ixc(7, 25)}), new p5e(24, new ixc[]{new ixc(11, 12), new ixc(7, 13)}));
        jxc jxcVar16 = new jxc(16, new int[]{6, 26, 50, 74}, new p5e(24, new ixc[]{new ixc(5, 98), new ixc(1, 99)}), new p5e(28, new ixc[]{new ixc(7, 45), new ixc(3, 46)}), new p5e(24, new ixc[]{new ixc(15, 19), new ixc(2, 20)}), new p5e(30, new ixc[]{new ixc(3, 15), new ixc(13, 16)}));
        jxc jxcVar17 = new jxc(17, new int[]{6, 30, 54, 78}, new p5e(28, new ixc[]{new ixc(1, v18.r1), new ixc(5, v18.s1)}), new p5e(28, new ixc[]{new ixc(10, 46), new ixc(1, 47)}), new p5e(28, new ixc[]{new ixc(1, 22), new ixc(15, 23)}), new p5e(28, new ixc[]{new ixc(2, 14), new ixc(17, 15)}));
        jxc jxcVar18 = new jxc(18, new int[]{6, 30, 56, 82}, new p5e(30, new ixc[]{new ixc(5, v18.E1), new ixc(1, v18.F1)}), new p5e(26, new ixc[]{new ixc(9, 43), new ixc(4, 44)}), new p5e(28, new ixc[]{new ixc(17, 22), new ixc(1, 23)}), new p5e(28, new ixc[]{new ixc(2, 14), new ixc(19, 15)}));
        jxc jxcVar19 = new jxc(19, new int[]{6, 30, 58, 86}, new p5e(28, new ixc[]{new ixc(3, v18.x1), new ixc(4, v18.y1)}), new p5e(26, new ixc[]{new ixc(3, 44), new ixc(11, 45)}), new p5e(26, new ixc[]{new ixc(17, 21), new ixc(4, 22)}), new p5e(26, new ixc[]{new ixc(9, 13), new ixc(16, 14)}));
        int i5 = 28;
        jxc jxcVar20 = new jxc(20, new int[]{6, 34, 62, 90}, new p5e(28, new ixc[]{new ixc(3, v18.r1), new ixc(5, v18.s1)}), new p5e(26, new ixc[]{new ixc(3, 41), new ixc(13, 42)}), new p5e(30, new ixc[]{new ixc(15, 24), new ixc(5, 25)}), new p5e(i5, new ixc[]{new ixc(15, 15), new ixc(10, 16)}));
        jxc jxcVar21 = new jxc(21, new int[]{6, 28, 50, 72, 94}, new p5e(i5, new ixc[]{new ixc(4, v18.A1), new ixc(4, v18.B1)}), new p5e(26, new ixc[]{new ixc(17, 42)}), new p5e(28, new ixc[]{new ixc(17, 22), new ixc(6, 23)}), new p5e(30, new ixc[]{new ixc(19, 16), new ixc(6, 17)}));
        int i6 = 28;
        int i7 = 28;
        return new jxc[]{jxcVar, jxcVar2, jxcVar3, jxcVar4, jxcVar5, jxcVar6, jxcVar7, jxcVar8, jxcVar9, jxcVar10, jxcVar11, jxcVar12, jxcVar13, jxcVar14, jxcVar15, jxcVar16, jxcVar17, jxcVar18, jxcVar19, jxcVar20, jxcVar21, new jxc(22, new int[]{6, 26, 50, 74, 98}, new p5e(i6, new ixc[]{new ixc(2, v18.v1), new ixc(7, v18.w1)}), new p5e(i6, new ixc[]{new ixc(17, 46)}), new p5e(30, new ixc[]{new ixc(7, 24), new ixc(16, 25)}), new p5e(24, new ixc[]{new ixc(34, 13)})), new jxc(23, new int[]{6, 30, 54, 78, v18.m1}, new p5e(30, new ixc[]{new ixc(4, v18.F1), new ixc(5, v18.G1)}), new p5e(28, new ixc[]{new ixc(4, 47), new ixc(14, 48)}), new p5e(30, new ixc[]{new ixc(11, 24), new ixc(14, 25)}), new p5e(30, new ixc[]{new ixc(16, 15), new ixc(14, 16)})), new jxc(24, new int[]{6, 28, 54, 80, v18.q1}, new p5e(30, new ixc[]{new ixc(6, v18.B1), new ixc(4, v18.C1)}), new p5e(28, new ixc[]{new ixc(6, 45), new ixc(14, 46)}), new p5e(30, new ixc[]{new ixc(11, 24), new ixc(16, 25)}), new p5e(30, new ixc[]{new ixc(30, 16), new ixc(2, 17)})), new jxc(25, new int[]{6, 32, 58, 84, v18.u1}, new p5e(26, new ixc[]{new ixc(8, v18.q1), new ixc(4, v18.r1)}), new p5e(28, new ixc[]{new ixc(8, 47), new ixc(13, 48)}), new p5e(30, new ixc[]{new ixc(7, 24), new ixc(22, 25)}), new p5e(30, new ixc[]{new ixc(22, 15), new ixc(13, 16)})), new jxc(26, new int[]{6, 30, 58, 86, v18.y1}, new p5e(i7, new ixc[]{new ixc(10, v18.y1), new ixc(2, v18.z1)}), new p5e(i7, new ixc[]{new ixc(19, 46), new ixc(4, 47)}), new p5e(28, new ixc[]{new ixc(28, 22), new ixc(6, 23)}), new p5e(30, new ixc[]{new ixc(33, 16), new ixc(4, 17)})), new jxc(27, new int[]{6, 34, 62, 90, v18.C1}, new p5e(30, new ixc[]{new ixc(8, v18.G1), new ixc(4, 123)}), new p5e(28, new ixc[]{new ixc(22, 45), new ixc(3, 46)}), new p5e(30, new ixc[]{new ixc(8, 23), new ixc(26, 24)}), new p5e(30, new ixc[]{new ixc(12, 15), new ixc(28, 16)})), new jxc(28, new int[]{6, 26, 50, 74, 98, v18.G1}, new p5e(30, new ixc[]{new ixc(3, v18.B1), new ixc(10, v18.C1)}), new p5e(28, new ixc[]{new ixc(3, 45), new ixc(23, 46)}), new p5e(30, new ixc[]{new ixc(4, 24), new ixc(31, 25)}), new p5e(30, new ixc[]{new ixc(11, 15), new ixc(31, 16)})), new jxc(29, new int[]{6, 30, 54, 78, v18.m1, v18.J1}, new p5e(30, new ixc[]{new ixc(7, v18.A1), new ixc(7, v18.B1)}), new p5e(28, new ixc[]{new ixc(21, 45), new ixc(7, 46)}), new p5e(30, new ixc[]{new ixc(1, 23), new ixc(37, 24)}), new p5e(30, new ixc[]{new ixc(19, 15), new ixc(26, 16)})), new jxc(30, new int[]{6, 26, 52, 78, v18.o1, v18.N1}, new p5e(30, new ixc[]{new ixc(5, v18.z1), new ixc(10, v18.A1)}), new p5e(28, new ixc[]{new ixc(19, 47), new ixc(10, 48)}), new p5e(30, new ixc[]{new ixc(15, 24), new ixc(25, 25)}), new p5e(30, new ixc[]{new ixc(23, 15), new ixc(25, 16)})), new jxc(31, new int[]{6, 30, 56, 82, v18.s1, v18.R1}, new p5e(30, new ixc[]{new ixc(13, v18.z1), new ixc(3, v18.A1)}), new p5e(28, new ixc[]{new ixc(2, 46), new ixc(29, 47)}), new p5e(30, new ixc[]{new ixc(42, 24), new ixc(1, 25)}), new p5e(30, new ixc[]{new ixc(23, 15), new ixc(28, 16)})), new jxc(32, new int[]{6, 34, 60, 86, v18.w1, v18.T1}, new p5e(30, new ixc[]{new ixc(17, v18.z1)}), new p5e(28, new ixc[]{new ixc(10, 46), new ixc(23, 47)}), new p5e(30, new ixc[]{new ixc(10, 24), new ixc(35, 25)}), new p5e(30, new ixc[]{new ixc(19, 15), new ixc(35, 16)})), new jxc(33, new int[]{6, 30, 58, 86, v18.y1, v18.X1}, new p5e(30, new ixc[]{new ixc(17, v18.z1), new ixc(1, v18.A1)}), new p5e(28, new ixc[]{new ixc(14, 46), new ixc(21, 47)}), new p5e(30, new ixc[]{new ixc(29, 24), new ixc(19, 25)}), new p5e(30, new ixc[]{new ixc(11, 15), new ixc(46, 16)})), new jxc(34, new int[]{6, 34, 62, 90, v18.C1, v18.b2}, new p5e(30, new ixc[]{new ixc(13, v18.z1), new ixc(6, v18.A1)}), new p5e(28, new ixc[]{new ixc(14, 46), new ixc(23, 47)}), new p5e(30, new ixc[]{new ixc(44, 24), new ixc(7, 25)}), new p5e(30, new ixc[]{new ixc(59, 16), new ixc(1, 17)})), new jxc(35, new int[]{6, 30, 54, 78, v18.m1, v18.J1, v18.f2}, new p5e(30, new ixc[]{new ixc(12, v18.F1), new ixc(7, v18.G1)}), new p5e(28, new ixc[]{new ixc(12, 47), new ixc(26, 48)}), new p5e(30, new ixc[]{new ixc(39, 24), new ixc(14, 25)}), new p5e(30, new ixc[]{new ixc(22, 15), new ixc(41, 16)})), new jxc(36, new int[]{6, 24, 50, 76, v18.m1, 128, v18.j2}, new p5e(30, new ixc[]{new ixc(6, v18.F1), new ixc(14, v18.G1)}), new p5e(28, new ixc[]{new ixc(6, 47), new ixc(34, 48)}), new p5e(30, new ixc[]{new ixc(46, 24), new ixc(10, 25)}), new p5e(30, new ixc[]{new ixc(2, 15), new ixc(64, 16)})), new jxc(37, new int[]{6, 28, 54, 80, v18.q1, v18.P1, v18.n2}, new p5e(30, new ixc[]{new ixc(17, v18.G1), new ixc(4, 123)}), new p5e(28, new ixc[]{new ixc(29, 46), new ixc(14, 47)}), new p5e(30, new ixc[]{new ixc(49, 24), new ixc(10, 25)}), new p5e(30, new ixc[]{new ixc(24, 15), new ixc(46, 16)})), new jxc(38, new int[]{6, 32, 58, 84, v18.u1, 136, v18.r2}, new p5e(30, new ixc[]{new ixc(4, v18.G1), new ixc(18, 123)}), new p5e(28, new ixc[]{new ixc(13, 46), new ixc(32, 47)}), new p5e(30, new ixc[]{new ixc(48, 24), new ixc(14, 25)}), new p5e(30, new ixc[]{new ixc(42, 15), new ixc(32, 16)})), new jxc(39, new int[]{6, 26, 54, 82, v18.u1, v18.T1, v18.v2}, new p5e(30, new ixc[]{new ixc(20, v18.B1), new ixc(4, v18.C1)}), new p5e(28, new ixc[]{new ixc(40, 47), new ixc(7, 48)}), new p5e(30, new ixc[]{new ixc(43, 24), new ixc(22, 25)}), new p5e(30, new ixc[]{new ixc(10, 15), new ixc(67, 16)})), new jxc(40, new int[]{6, 30, 58, 86, v18.y1, v18.X1, v18.z2}, new p5e(30, new ixc[]{new ixc(19, v18.C1), new ixc(6, v18.D1)}), new p5e(28, new ixc[]{new ixc(18, 47), new ixc(31, 48)}), new p5e(30, new ixc[]{new ixc(34, 24), new ixc(34, 25)}), new p5e(30, new ixc[]{new ixc(20, 15), new ixc(61, 16)}))};
    }

    public static jxc b(int i) {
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

    public static jxc c(int i) {
        if (i >= 1 && i <= 40) {
            return f[i - 1];
        }
        ce8.d();
        return null;
    }

    public final String toString() {
        return String.valueOf((int) this.a);
    }
}
