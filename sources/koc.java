// default package

import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class koc {
    public static final int[] e = {31892, 34236, 39577, 42195, 48118, 51042, 55367, 58893, 63784, 68472, 70749, 76311, 79154, 84390, 87683, 92361, 96236, 102084, 102881, 110507, 110734, 117786, 119615, 126325, 127568, 133589, 136944, 141498, 145311, 150283, 152622, 158308, 161089, 167017};
    public static final koc[] f = a();
    public final byte a;
    public final int[] b;
    public final oj0[] c;
    public final int d;

    /* JADX WARN: Multi-variable type inference failed */
    public koc(int i, int[] iArr, oj0... oj0VarArr) {
        this.a = i;
        this.b = iArr;
        this.c = oj0VarArr;
        oj0 oj0Var = oj0VarArr[0];
        byte b = oj0Var.a;
        int i2 = 0;
        for (joc jocVar : (joc[]) oj0Var.b) {
            i2 += (jocVar.b + b) * jocVar.a;
        }
        this.d = i2;
    }

    public static koc[] a() {
        int i = 10;
        koc kocVar = new koc(1, new int[0], new oj0(7, new joc[]{new joc(1, 19)}), new oj0(i, new joc[]{new joc(1, 16)}), new oj0(13, new joc[]{new joc(1, 13)}), new oj0(17, new joc[]{new joc(1, 9)}));
        int i2 = 22;
        koc kocVar2 = new koc(2, new int[]{6, 18}, new oj0(i, new joc[]{new joc(1, 34)}), new oj0(16, new joc[]{new joc(1, 28)}), new oj0(i2, new joc[]{new joc(1, 22)}), new oj0(28, new joc[]{new joc(1, 16)}));
        int i3 = 26;
        koc kocVar3 = new koc(3, new int[]{6, 22}, new oj0(15, new joc[]{new joc(1, 55)}), new oj0(i3, new joc[]{new joc(1, 44)}), new oj0(18, new joc[]{new joc(2, 17)}), new oj0(i2, new joc[]{new joc(2, 13)}));
        koc kocVar4 = new koc(4, new int[]{6, 26}, new oj0(20, new joc[]{new joc(1, 80)}), new oj0(18, new joc[]{new joc(2, 32)}), new oj0(i3, new joc[]{new joc(2, 24)}), new oj0(16, new joc[]{new joc(4, 9)}));
        koc kocVar5 = new koc(5, new int[]{6, 30}, new oj0(i3, new joc[]{new joc(1, uv7.s1)}), new oj0(24, new joc[]{new joc(2, 43)}), new oj0(18, new joc[]{new joc(2, 15), new joc(2, 16)}), new oj0(22, new joc[]{new joc(2, 11), new joc(2, 12)}));
        koc kocVar6 = new koc(6, new int[]{6, 34}, new oj0(18, new joc[]{new joc(2, 68)}), new oj0(16, new joc[]{new joc(4, 27)}), new oj0(24, new joc[]{new joc(4, 19)}), new oj0(28, new joc[]{new joc(4, 15)}));
        koc kocVar7 = new koc(7, new int[]{6, 22, 38}, new oj0(20, new joc[]{new joc(2, 78)}), new oj0(18, new joc[]{new joc(4, 31)}), new oj0(18, new joc[]{new joc(2, 14), new joc(4, 15)}), new oj0(26, new joc[]{new joc(4, 13), new joc(1, 14)}));
        int i4 = 22;
        koc kocVar8 = new koc(8, new int[]{6, 24, 42}, new oj0(24, new joc[]{new joc(2, 97)}), new oj0(i4, new joc[]{new joc(2, 38), new joc(2, 39)}), new oj0(i4, new joc[]{new joc(4, 18), new joc(2, 19)}), new oj0(26, new joc[]{new joc(4, 14), new joc(2, 15)}));
        koc kocVar9 = new koc(9, new int[]{6, 26, 46}, new oj0(30, new joc[]{new joc(2, uv7.A1)}), new oj0(22, new joc[]{new joc(3, 36), new joc(2, 37)}), new oj0(20, new joc[]{new joc(4, 16), new joc(4, 17)}), new oj0(24, new joc[]{new joc(4, 12), new joc(4, 13)}));
        koc kocVar10 = new koc(10, new int[]{6, 28, 50}, new oj0(18, new joc[]{new joc(2, 68), new joc(2, 69)}), new oj0(26, new joc[]{new joc(4, 43), new joc(1, 44)}), new oj0(24, new joc[]{new joc(6, 19), new joc(2, 20)}), new oj0(28, new joc[]{new joc(6, 15), new joc(2, 16)}));
        koc kocVar11 = new koc(11, new int[]{6, 30, 54}, new oj0(20, new joc[]{new joc(4, 81)}), new oj0(30, new joc[]{new joc(1, 50), new joc(4, 51)}), new oj0(28, new joc[]{new joc(4, 22), new joc(4, 23)}), new oj0(24, new joc[]{new joc(3, 12), new joc(8, 13)}));
        koc kocVar12 = new koc(12, new int[]{6, 32, 58}, new oj0(24, new joc[]{new joc(2, 92), new joc(2, 93)}), new oj0(22, new joc[]{new joc(6, 36), new joc(2, 37)}), new oj0(26, new joc[]{new joc(4, 20), new joc(6, 21)}), new oj0(28, new joc[]{new joc(7, 14), new joc(4, 15)}));
        koc kocVar13 = new koc(13, new int[]{6, 34, 62}, new oj0(26, new joc[]{new joc(4, uv7.r1)}), new oj0(22, new joc[]{new joc(8, 37), new joc(1, 38)}), new oj0(24, new joc[]{new joc(8, 20), new joc(4, 21)}), new oj0(22, new joc[]{new joc(12, 11), new joc(4, 12)}));
        koc kocVar14 = new koc(14, new int[]{6, 26, 46, 66}, new oj0(30, new joc[]{new joc(3, uv7.z1), new joc(1, uv7.A1)}), new oj0(24, new joc[]{new joc(4, 40), new joc(5, 41)}), new oj0(20, new joc[]{new joc(11, 16), new joc(5, 17)}), new oj0(24, new joc[]{new joc(11, 12), new joc(5, 13)}));
        koc kocVar15 = new koc(15, new int[]{6, 26, 48, 70}, new oj0(22, new joc[]{new joc(5, 87), new joc(1, 88)}), new oj0(24, new joc[]{new joc(5, 41), new joc(5, 42)}), new oj0(30, new joc[]{new joc(5, 24), new joc(7, 25)}), new oj0(24, new joc[]{new joc(11, 12), new joc(7, 13)}));
        koc kocVar16 = new koc(16, new int[]{6, 26, 50, 74}, new oj0(24, new joc[]{new joc(5, 98), new joc(1, 99)}), new oj0(28, new joc[]{new joc(7, 45), new joc(3, 46)}), new oj0(24, new joc[]{new joc(15, 19), new joc(2, 20)}), new oj0(30, new joc[]{new joc(3, 15), new joc(13, 16)}));
        koc kocVar17 = new koc(17, new int[]{6, 30, 54, 78}, new oj0(28, new joc[]{new joc(1, uv7.r1), new joc(5, uv7.s1)}), new oj0(28, new joc[]{new joc(10, 46), new joc(1, 47)}), new oj0(28, new joc[]{new joc(1, 22), new joc(15, 23)}), new oj0(28, new joc[]{new joc(2, 14), new joc(17, 15)}));
        koc kocVar18 = new koc(18, new int[]{6, 30, 56, 82}, new oj0(30, new joc[]{new joc(5, uv7.E1), new joc(1, uv7.F1)}), new oj0(26, new joc[]{new joc(9, 43), new joc(4, 44)}), new oj0(28, new joc[]{new joc(17, 22), new joc(1, 23)}), new oj0(28, new joc[]{new joc(2, 14), new joc(19, 15)}));
        koc kocVar19 = new koc(19, new int[]{6, 30, 58, 86}, new oj0(28, new joc[]{new joc(3, uv7.x1), new joc(4, uv7.y1)}), new oj0(26, new joc[]{new joc(3, 44), new joc(11, 45)}), new oj0(26, new joc[]{new joc(17, 21), new joc(4, 22)}), new oj0(26, new joc[]{new joc(9, 13), new joc(16, 14)}));
        int i5 = 28;
        koc kocVar20 = new koc(20, new int[]{6, 34, 62, 90}, new oj0(28, new joc[]{new joc(3, uv7.r1), new joc(5, uv7.s1)}), new oj0(26, new joc[]{new joc(3, 41), new joc(13, 42)}), new oj0(30, new joc[]{new joc(15, 24), new joc(5, 25)}), new oj0(i5, new joc[]{new joc(15, 15), new joc(10, 16)}));
        koc kocVar21 = new koc(21, new int[]{6, 28, 50, 72, 94}, new oj0(i5, new joc[]{new joc(4, uv7.A1), new joc(4, uv7.B1)}), new oj0(26, new joc[]{new joc(17, 42)}), new oj0(28, new joc[]{new joc(17, 22), new joc(6, 23)}), new oj0(30, new joc[]{new joc(19, 16), new joc(6, 17)}));
        int i6 = 28;
        int i7 = 28;
        return new koc[]{kocVar, kocVar2, kocVar3, kocVar4, kocVar5, kocVar6, kocVar7, kocVar8, kocVar9, kocVar10, kocVar11, kocVar12, kocVar13, kocVar14, kocVar15, kocVar16, kocVar17, kocVar18, kocVar19, kocVar20, kocVar21, new koc(22, new int[]{6, 26, 50, 74, 98}, new oj0(i6, new joc[]{new joc(2, uv7.v1), new joc(7, uv7.w1)}), new oj0(i6, new joc[]{new joc(17, 46)}), new oj0(30, new joc[]{new joc(7, 24), new joc(16, 25)}), new oj0(24, new joc[]{new joc(34, 13)})), new koc(23, new int[]{6, 30, 54, 78, uv7.m1}, new oj0(30, new joc[]{new joc(4, uv7.F1), new joc(5, uv7.G1)}), new oj0(28, new joc[]{new joc(4, 47), new joc(14, 48)}), new oj0(30, new joc[]{new joc(11, 24), new joc(14, 25)}), new oj0(30, new joc[]{new joc(16, 15), new joc(14, 16)})), new koc(24, new int[]{6, 28, 54, 80, uv7.q1}, new oj0(30, new joc[]{new joc(6, uv7.B1), new joc(4, uv7.C1)}), new oj0(28, new joc[]{new joc(6, 45), new joc(14, 46)}), new oj0(30, new joc[]{new joc(11, 24), new joc(16, 25)}), new oj0(30, new joc[]{new joc(30, 16), new joc(2, 17)})), new koc(25, new int[]{6, 32, 58, 84, uv7.u1}, new oj0(26, new joc[]{new joc(8, uv7.q1), new joc(4, uv7.r1)}), new oj0(28, new joc[]{new joc(8, 47), new joc(13, 48)}), new oj0(30, new joc[]{new joc(7, 24), new joc(22, 25)}), new oj0(30, new joc[]{new joc(22, 15), new joc(13, 16)})), new koc(26, new int[]{6, 30, 58, 86, uv7.y1}, new oj0(i7, new joc[]{new joc(10, uv7.y1), new joc(2, uv7.z1)}), new oj0(i7, new joc[]{new joc(19, 46), new joc(4, 47)}), new oj0(28, new joc[]{new joc(28, 22), new joc(6, 23)}), new oj0(30, new joc[]{new joc(33, 16), new joc(4, 17)})), new koc(27, new int[]{6, 34, 62, 90, uv7.C1}, new oj0(30, new joc[]{new joc(8, uv7.G1), new joc(4, 123)}), new oj0(28, new joc[]{new joc(22, 45), new joc(3, 46)}), new oj0(30, new joc[]{new joc(8, 23), new joc(26, 24)}), new oj0(30, new joc[]{new joc(12, 15), new joc(28, 16)})), new koc(28, new int[]{6, 26, 50, 74, 98, uv7.G1}, new oj0(30, new joc[]{new joc(3, uv7.B1), new joc(10, uv7.C1)}), new oj0(28, new joc[]{new joc(3, 45), new joc(23, 46)}), new oj0(30, new joc[]{new joc(4, 24), new joc(31, 25)}), new oj0(30, new joc[]{new joc(11, 15), new joc(31, 16)})), new koc(29, new int[]{6, 30, 54, 78, uv7.m1, uv7.J1}, new oj0(30, new joc[]{new joc(7, uv7.A1), new joc(7, uv7.B1)}), new oj0(28, new joc[]{new joc(21, 45), new joc(7, 46)}), new oj0(30, new joc[]{new joc(1, 23), new joc(37, 24)}), new oj0(30, new joc[]{new joc(19, 15), new joc(26, 16)})), new koc(30, new int[]{6, 26, 52, 78, uv7.o1, uv7.N1}, new oj0(30, new joc[]{new joc(5, uv7.z1), new joc(10, uv7.A1)}), new oj0(28, new joc[]{new joc(19, 47), new joc(10, 48)}), new oj0(30, new joc[]{new joc(15, 24), new joc(25, 25)}), new oj0(30, new joc[]{new joc(23, 15), new joc(25, 16)})), new koc(31, new int[]{6, 30, 56, 82, uv7.s1, uv7.R1}, new oj0(30, new joc[]{new joc(13, uv7.z1), new joc(3, uv7.A1)}), new oj0(28, new joc[]{new joc(2, 46), new joc(29, 47)}), new oj0(30, new joc[]{new joc(42, 24), new joc(1, 25)}), new oj0(30, new joc[]{new joc(23, 15), new joc(28, 16)})), new koc(32, new int[]{6, 34, 60, 86, uv7.w1, uv7.T1}, new oj0(30, new joc[]{new joc(17, uv7.z1)}), new oj0(28, new joc[]{new joc(10, 46), new joc(23, 47)}), new oj0(30, new joc[]{new joc(10, 24), new joc(35, 25)}), new oj0(30, new joc[]{new joc(19, 15), new joc(35, 16)})), new koc(33, new int[]{6, 30, 58, 86, uv7.y1, uv7.X1}, new oj0(30, new joc[]{new joc(17, uv7.z1), new joc(1, uv7.A1)}), new oj0(28, new joc[]{new joc(14, 46), new joc(21, 47)}), new oj0(30, new joc[]{new joc(29, 24), new joc(19, 25)}), new oj0(30, new joc[]{new joc(11, 15), new joc(46, 16)})), new koc(34, new int[]{6, 34, 62, 90, uv7.C1, uv7.b2}, new oj0(30, new joc[]{new joc(13, uv7.z1), new joc(6, uv7.A1)}), new oj0(28, new joc[]{new joc(14, 46), new joc(23, 47)}), new oj0(30, new joc[]{new joc(44, 24), new joc(7, 25)}), new oj0(30, new joc[]{new joc(59, 16), new joc(1, 17)})), new koc(35, new int[]{6, 30, 54, 78, uv7.m1, uv7.J1, uv7.f2}, new oj0(30, new joc[]{new joc(12, uv7.F1), new joc(7, uv7.G1)}), new oj0(28, new joc[]{new joc(12, 47), new joc(26, 48)}), new oj0(30, new joc[]{new joc(39, 24), new joc(14, 25)}), new oj0(30, new joc[]{new joc(22, 15), new joc(41, 16)})), new koc(36, new int[]{6, 24, 50, 76, uv7.m1, 128, uv7.j2}, new oj0(30, new joc[]{new joc(6, uv7.F1), new joc(14, uv7.G1)}), new oj0(28, new joc[]{new joc(6, 47), new joc(34, 48)}), new oj0(30, new joc[]{new joc(46, 24), new joc(10, 25)}), new oj0(30, new joc[]{new joc(2, 15), new joc(64, 16)})), new koc(37, new int[]{6, 28, 54, 80, uv7.q1, uv7.P1, uv7.n2}, new oj0(30, new joc[]{new joc(17, uv7.G1), new joc(4, 123)}), new oj0(28, new joc[]{new joc(29, 46), new joc(14, 47)}), new oj0(30, new joc[]{new joc(49, 24), new joc(10, 25)}), new oj0(30, new joc[]{new joc(24, 15), new joc(46, 16)})), new koc(38, new int[]{6, 32, 58, 84, uv7.u1, 136, uv7.r2}, new oj0(30, new joc[]{new joc(4, uv7.G1), new joc(18, 123)}), new oj0(28, new joc[]{new joc(13, 46), new joc(32, 47)}), new oj0(30, new joc[]{new joc(48, 24), new joc(14, 25)}), new oj0(30, new joc[]{new joc(42, 15), new joc(32, 16)})), new koc(39, new int[]{6, 26, 54, 82, uv7.u1, uv7.T1, uv7.v2}, new oj0(30, new joc[]{new joc(20, uv7.B1), new joc(4, uv7.C1)}), new oj0(28, new joc[]{new joc(40, 47), new joc(7, 48)}), new oj0(30, new joc[]{new joc(43, 24), new joc(22, 25)}), new oj0(30, new joc[]{new joc(10, 15), new joc(67, 16)})), new koc(40, new int[]{6, 30, 58, 86, uv7.y1, uv7.X1, uv7.z2}, new oj0(30, new joc[]{new joc(19, uv7.C1), new joc(6, uv7.D1)}), new oj0(28, new joc[]{new joc(18, 47), new joc(31, 48)}), new oj0(30, new joc[]{new joc(34, 24), new joc(34, 25)}), new oj0(30, new joc[]{new joc(20, 15), new joc(61, 16)}))};
    }

    public static koc b(int i) {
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

    public static koc c(int i) {
        if (i >= 1 && i <= 40) {
            return f[i - 1];
        }
        ld8.h();
        return null;
    }

    public final String toString() {
        return String.valueOf((int) this.a);
    }
}
