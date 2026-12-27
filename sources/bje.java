// default package

import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class bje {
    public static final int[] e = {31892, 34236, 39577, 42195, 48118, 51042, 55367, 58893, 63784, 68472, 70749, 76311, 79154, 84390, 87683, 92361, 96236, 102084, 102881, 110507, 110734, 117786, 119615, 126325, 127568, 133589, 136944, 141498, 145311, 150283, 152622, 158308, 161089, 167017};
    public static final bje[] f = a();
    public final byte a;
    public final int[] b;
    public final lrf[] c;
    public final int d;

    /* JADX WARN: Multi-variable type inference failed */
    public bje(int i, int[] iArr, lrf... lrfVarArr) {
        this.a = i;
        this.b = iArr;
        this.c = lrfVarArr;
        lrf lrfVar = lrfVarArr[0];
        byte b = lrfVar.a;
        int i2 = 0;
        for (aje ajeVar : (aje[]) lrfVar.b) {
            i2 += (ajeVar.b + b) * ajeVar.a;
        }
        this.d = i2;
    }

    public static bje[] a() {
        int i = 10;
        bje bjeVar = new bje(1, new int[0], new lrf(7, new aje[]{new aje(1, 19)}), new lrf(i, new aje[]{new aje(1, 16)}), new lrf(13, new aje[]{new aje(1, 13)}), new lrf(17, new aje[]{new aje(1, 9)}));
        int i2 = 22;
        bje bjeVar2 = new bje(2, new int[]{6, 18}, new lrf(i, new aje[]{new aje(1, 34)}), new lrf(16, new aje[]{new aje(1, 28)}), new lrf(i2, new aje[]{new aje(1, 22)}), new lrf(28, new aje[]{new aje(1, 16)}));
        int i3 = 26;
        bje bjeVar3 = new bje(3, new int[]{6, 22}, new lrf(15, new aje[]{new aje(1, 55)}), new lrf(i3, new aje[]{new aje(1, 44)}), new lrf(18, new aje[]{new aje(2, 17)}), new lrf(i2, new aje[]{new aje(2, 13)}));
        bje bjeVar4 = new bje(4, new int[]{6, 26}, new lrf(20, new aje[]{new aje(1, 80)}), new lrf(18, new aje[]{new aje(2, 32)}), new lrf(i3, new aje[]{new aje(2, 24)}), new lrf(16, new aje[]{new aje(4, 9)}));
        bje bjeVar5 = new bje(5, new int[]{6, 30}, new lrf(i3, new aje[]{new aje(1, e38.s1)}), new lrf(24, new aje[]{new aje(2, 43)}), new lrf(18, new aje[]{new aje(2, 15), new aje(2, 16)}), new lrf(22, new aje[]{new aje(2, 11), new aje(2, 12)}));
        bje bjeVar6 = new bje(6, new int[]{6, 34}, new lrf(18, new aje[]{new aje(2, 68)}), new lrf(16, new aje[]{new aje(4, 27)}), new lrf(24, new aje[]{new aje(4, 19)}), new lrf(28, new aje[]{new aje(4, 15)}));
        bje bjeVar7 = new bje(7, new int[]{6, 22, 38}, new lrf(20, new aje[]{new aje(2, 78)}), new lrf(18, new aje[]{new aje(4, 31)}), new lrf(18, new aje[]{new aje(2, 14), new aje(4, 15)}), new lrf(26, new aje[]{new aje(4, 13), new aje(1, 14)}));
        int i4 = 22;
        bje bjeVar8 = new bje(8, new int[]{6, 24, 42}, new lrf(24, new aje[]{new aje(2, 97)}), new lrf(i4, new aje[]{new aje(2, 38), new aje(2, 39)}), new lrf(i4, new aje[]{new aje(4, 18), new aje(2, 19)}), new lrf(26, new aje[]{new aje(4, 14), new aje(2, 15)}));
        bje bjeVar9 = new bje(9, new int[]{6, 26, 46}, new lrf(30, new aje[]{new aje(2, e38.A1)}), new lrf(22, new aje[]{new aje(3, 36), new aje(2, 37)}), new lrf(20, new aje[]{new aje(4, 16), new aje(4, 17)}), new lrf(24, new aje[]{new aje(4, 12), new aje(4, 13)}));
        bje bjeVar10 = new bje(10, new int[]{6, 28, 50}, new lrf(18, new aje[]{new aje(2, 68), new aje(2, 69)}), new lrf(26, new aje[]{new aje(4, 43), new aje(1, 44)}), new lrf(24, new aje[]{new aje(6, 19), new aje(2, 20)}), new lrf(28, new aje[]{new aje(6, 15), new aje(2, 16)}));
        bje bjeVar11 = new bje(11, new int[]{6, 30, 54}, new lrf(20, new aje[]{new aje(4, 81)}), new lrf(30, new aje[]{new aje(1, 50), new aje(4, 51)}), new lrf(28, new aje[]{new aje(4, 22), new aje(4, 23)}), new lrf(24, new aje[]{new aje(3, 12), new aje(8, 13)}));
        bje bjeVar12 = new bje(12, new int[]{6, 32, 58}, new lrf(24, new aje[]{new aje(2, 92), new aje(2, 93)}), new lrf(22, new aje[]{new aje(6, 36), new aje(2, 37)}), new lrf(26, new aje[]{new aje(4, 20), new aje(6, 21)}), new lrf(28, new aje[]{new aje(7, 14), new aje(4, 15)}));
        bje bjeVar13 = new bje(13, new int[]{6, 34, 62}, new lrf(26, new aje[]{new aje(4, e38.r1)}), new lrf(22, new aje[]{new aje(8, 37), new aje(1, 38)}), new lrf(24, new aje[]{new aje(8, 20), new aje(4, 21)}), new lrf(22, new aje[]{new aje(12, 11), new aje(4, 12)}));
        bje bjeVar14 = new bje(14, new int[]{6, 26, 46, 66}, new lrf(30, new aje[]{new aje(3, e38.z1), new aje(1, e38.A1)}), new lrf(24, new aje[]{new aje(4, 40), new aje(5, 41)}), new lrf(20, new aje[]{new aje(11, 16), new aje(5, 17)}), new lrf(24, new aje[]{new aje(11, 12), new aje(5, 13)}));
        bje bjeVar15 = new bje(15, new int[]{6, 26, 48, 70}, new lrf(22, new aje[]{new aje(5, 87), new aje(1, 88)}), new lrf(24, new aje[]{new aje(5, 41), new aje(5, 42)}), new lrf(30, new aje[]{new aje(5, 24), new aje(7, 25)}), new lrf(24, new aje[]{new aje(11, 12), new aje(7, 13)}));
        bje bjeVar16 = new bje(16, new int[]{6, 26, 50, 74}, new lrf(24, new aje[]{new aje(5, 98), new aje(1, 99)}), new lrf(28, new aje[]{new aje(7, 45), new aje(3, 46)}), new lrf(24, new aje[]{new aje(15, 19), new aje(2, 20)}), new lrf(30, new aje[]{new aje(3, 15), new aje(13, 16)}));
        bje bjeVar17 = new bje(17, new int[]{6, 30, 54, 78}, new lrf(28, new aje[]{new aje(1, e38.r1), new aje(5, e38.s1)}), new lrf(28, new aje[]{new aje(10, 46), new aje(1, 47)}), new lrf(28, new aje[]{new aje(1, 22), new aje(15, 23)}), new lrf(28, new aje[]{new aje(2, 14), new aje(17, 15)}));
        bje bjeVar18 = new bje(18, new int[]{6, 30, 56, 82}, new lrf(30, new aje[]{new aje(5, e38.E1), new aje(1, e38.F1)}), new lrf(26, new aje[]{new aje(9, 43), new aje(4, 44)}), new lrf(28, new aje[]{new aje(17, 22), new aje(1, 23)}), new lrf(28, new aje[]{new aje(2, 14), new aje(19, 15)}));
        bje bjeVar19 = new bje(19, new int[]{6, 30, 58, 86}, new lrf(28, new aje[]{new aje(3, e38.x1), new aje(4, e38.y1)}), new lrf(26, new aje[]{new aje(3, 44), new aje(11, 45)}), new lrf(26, new aje[]{new aje(17, 21), new aje(4, 22)}), new lrf(26, new aje[]{new aje(9, 13), new aje(16, 14)}));
        int i5 = 28;
        bje bjeVar20 = new bje(20, new int[]{6, 34, 62, 90}, new lrf(28, new aje[]{new aje(3, e38.r1), new aje(5, e38.s1)}), new lrf(26, new aje[]{new aje(3, 41), new aje(13, 42)}), new lrf(30, new aje[]{new aje(15, 24), new aje(5, 25)}), new lrf(i5, new aje[]{new aje(15, 15), new aje(10, 16)}));
        bje bjeVar21 = new bje(21, new int[]{6, 28, 50, 72, 94}, new lrf(i5, new aje[]{new aje(4, e38.A1), new aje(4, e38.B1)}), new lrf(26, new aje[]{new aje(17, 42)}), new lrf(28, new aje[]{new aje(17, 22), new aje(6, 23)}), new lrf(30, new aje[]{new aje(19, 16), new aje(6, 17)}));
        int i6 = 28;
        int i7 = 28;
        return new bje[]{bjeVar, bjeVar2, bjeVar3, bjeVar4, bjeVar5, bjeVar6, bjeVar7, bjeVar8, bjeVar9, bjeVar10, bjeVar11, bjeVar12, bjeVar13, bjeVar14, bjeVar15, bjeVar16, bjeVar17, bjeVar18, bjeVar19, bjeVar20, bjeVar21, new bje(22, new int[]{6, 26, 50, 74, 98}, new lrf(i6, new aje[]{new aje(2, e38.v1), new aje(7, e38.w1)}), new lrf(i6, new aje[]{new aje(17, 46)}), new lrf(30, new aje[]{new aje(7, 24), new aje(16, 25)}), new lrf(24, new aje[]{new aje(34, 13)})), new bje(23, new int[]{6, 30, 54, 78, e38.m1}, new lrf(30, new aje[]{new aje(4, e38.F1), new aje(5, e38.G1)}), new lrf(28, new aje[]{new aje(4, 47), new aje(14, 48)}), new lrf(30, new aje[]{new aje(11, 24), new aje(14, 25)}), new lrf(30, new aje[]{new aje(16, 15), new aje(14, 16)})), new bje(24, new int[]{6, 28, 54, 80, e38.q1}, new lrf(30, new aje[]{new aje(6, e38.B1), new aje(4, e38.C1)}), new lrf(28, new aje[]{new aje(6, 45), new aje(14, 46)}), new lrf(30, new aje[]{new aje(11, 24), new aje(16, 25)}), new lrf(30, new aje[]{new aje(30, 16), new aje(2, 17)})), new bje(25, new int[]{6, 32, 58, 84, e38.u1}, new lrf(26, new aje[]{new aje(8, e38.q1), new aje(4, e38.r1)}), new lrf(28, new aje[]{new aje(8, 47), new aje(13, 48)}), new lrf(30, new aje[]{new aje(7, 24), new aje(22, 25)}), new lrf(30, new aje[]{new aje(22, 15), new aje(13, 16)})), new bje(26, new int[]{6, 30, 58, 86, e38.y1}, new lrf(i7, new aje[]{new aje(10, e38.y1), new aje(2, e38.z1)}), new lrf(i7, new aje[]{new aje(19, 46), new aje(4, 47)}), new lrf(28, new aje[]{new aje(28, 22), new aje(6, 23)}), new lrf(30, new aje[]{new aje(33, 16), new aje(4, 17)})), new bje(27, new int[]{6, 34, 62, 90, e38.C1}, new lrf(30, new aje[]{new aje(8, e38.G1), new aje(4, 123)}), new lrf(28, new aje[]{new aje(22, 45), new aje(3, 46)}), new lrf(30, new aje[]{new aje(8, 23), new aje(26, 24)}), new lrf(30, new aje[]{new aje(12, 15), new aje(28, 16)})), new bje(28, new int[]{6, 26, 50, 74, 98, e38.G1}, new lrf(30, new aje[]{new aje(3, e38.B1), new aje(10, e38.C1)}), new lrf(28, new aje[]{new aje(3, 45), new aje(23, 46)}), new lrf(30, new aje[]{new aje(4, 24), new aje(31, 25)}), new lrf(30, new aje[]{new aje(11, 15), new aje(31, 16)})), new bje(29, new int[]{6, 30, 54, 78, e38.m1, e38.J1}, new lrf(30, new aje[]{new aje(7, e38.A1), new aje(7, e38.B1)}), new lrf(28, new aje[]{new aje(21, 45), new aje(7, 46)}), new lrf(30, new aje[]{new aje(1, 23), new aje(37, 24)}), new lrf(30, new aje[]{new aje(19, 15), new aje(26, 16)})), new bje(30, new int[]{6, 26, 52, 78, e38.o1, e38.N1}, new lrf(30, new aje[]{new aje(5, e38.z1), new aje(10, e38.A1)}), new lrf(28, new aje[]{new aje(19, 47), new aje(10, 48)}), new lrf(30, new aje[]{new aje(15, 24), new aje(25, 25)}), new lrf(30, new aje[]{new aje(23, 15), new aje(25, 16)})), new bje(31, new int[]{6, 30, 56, 82, e38.s1, e38.R1}, new lrf(30, new aje[]{new aje(13, e38.z1), new aje(3, e38.A1)}), new lrf(28, new aje[]{new aje(2, 46), new aje(29, 47)}), new lrf(30, new aje[]{new aje(42, 24), new aje(1, 25)}), new lrf(30, new aje[]{new aje(23, 15), new aje(28, 16)})), new bje(32, new int[]{6, 34, 60, 86, e38.w1, e38.T1}, new lrf(30, new aje[]{new aje(17, e38.z1)}), new lrf(28, new aje[]{new aje(10, 46), new aje(23, 47)}), new lrf(30, new aje[]{new aje(10, 24), new aje(35, 25)}), new lrf(30, new aje[]{new aje(19, 15), new aje(35, 16)})), new bje(33, new int[]{6, 30, 58, 86, e38.y1, e38.X1}, new lrf(30, new aje[]{new aje(17, e38.z1), new aje(1, e38.A1)}), new lrf(28, new aje[]{new aje(14, 46), new aje(21, 47)}), new lrf(30, new aje[]{new aje(29, 24), new aje(19, 25)}), new lrf(30, new aje[]{new aje(11, 15), new aje(46, 16)})), new bje(34, new int[]{6, 34, 62, 90, e38.C1, e38.b2}, new lrf(30, new aje[]{new aje(13, e38.z1), new aje(6, e38.A1)}), new lrf(28, new aje[]{new aje(14, 46), new aje(23, 47)}), new lrf(30, new aje[]{new aje(44, 24), new aje(7, 25)}), new lrf(30, new aje[]{new aje(59, 16), new aje(1, 17)})), new bje(35, new int[]{6, 30, 54, 78, e38.m1, e38.J1, e38.f2}, new lrf(30, new aje[]{new aje(12, e38.F1), new aje(7, e38.G1)}), new lrf(28, new aje[]{new aje(12, 47), new aje(26, 48)}), new lrf(30, new aje[]{new aje(39, 24), new aje(14, 25)}), new lrf(30, new aje[]{new aje(22, 15), new aje(41, 16)})), new bje(36, new int[]{6, 24, 50, 76, e38.m1, 128, e38.j2}, new lrf(30, new aje[]{new aje(6, e38.F1), new aje(14, e38.G1)}), new lrf(28, new aje[]{new aje(6, 47), new aje(34, 48)}), new lrf(30, new aje[]{new aje(46, 24), new aje(10, 25)}), new lrf(30, new aje[]{new aje(2, 15), new aje(64, 16)})), new bje(37, new int[]{6, 28, 54, 80, e38.q1, e38.P1, e38.n2}, new lrf(30, new aje[]{new aje(17, e38.G1), new aje(4, 123)}), new lrf(28, new aje[]{new aje(29, 46), new aje(14, 47)}), new lrf(30, new aje[]{new aje(49, 24), new aje(10, 25)}), new lrf(30, new aje[]{new aje(24, 15), new aje(46, 16)})), new bje(38, new int[]{6, 32, 58, 84, e38.u1, 136, e38.r2}, new lrf(30, new aje[]{new aje(4, e38.G1), new aje(18, 123)}), new lrf(28, new aje[]{new aje(13, 46), new aje(32, 47)}), new lrf(30, new aje[]{new aje(48, 24), new aje(14, 25)}), new lrf(30, new aje[]{new aje(42, 15), new aje(32, 16)})), new bje(39, new int[]{6, 26, 54, 82, e38.u1, e38.T1, e38.v2}, new lrf(30, new aje[]{new aje(20, e38.B1), new aje(4, e38.C1)}), new lrf(28, new aje[]{new aje(40, 47), new aje(7, 48)}), new lrf(30, new aje[]{new aje(43, 24), new aje(22, 25)}), new lrf(30, new aje[]{new aje(10, 15), new aje(67, 16)})), new bje(40, new int[]{6, 30, 58, 86, e38.y1, e38.X1, e38.z2}, new lrf(30, new aje[]{new aje(19, e38.C1), new aje(6, e38.D1)}), new lrf(28, new aje[]{new aje(18, 47), new aje(31, 48)}), new lrf(30, new aje[]{new aje(34, 24), new aje(34, 25)}), new lrf(30, new aje[]{new aje(20, 15), new aje(61, 16)}))};
    }

    public static bje b(int i) {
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

    public static bje c(int i) {
        if (i >= 1 && i <= 40) {
            return f[i - 1];
        }
        lf8.d();
        return null;
    }

    public final String toString() {
        return String.valueOf((int) this.a);
    }
}
