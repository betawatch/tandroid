// default package

import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class mhe {
    public static final int[] e = {31892, 34236, 39577, 42195, 48118, 51042, 55367, 58893, 63784, 68472, 70749, 76311, 79154, 84390, 87683, 92361, 96236, 102084, 102881, 110507, 110734, 117786, 119615, 126325, 127568, 133589, 136944, 141498, 145311, 150283, 152622, 158308, 161089, 167017};
    public static final mhe[] f = a();
    public final byte a;
    public final int[] b;
    public final wpf[] c;
    public final int d;

    /* JADX WARN: Multi-variable type inference failed */
    public mhe(int i, int[] iArr, wpf... wpfVarArr) {
        this.a = i;
        this.b = iArr;
        this.c = wpfVarArr;
        wpf wpfVar = wpfVarArr[0];
        byte b = wpfVar.a;
        int i2 = 0;
        for (lhe lheVar : (lhe[]) wpfVar.b) {
            i2 += (lheVar.b + b) * lheVar.a;
        }
        this.d = i2;
    }

    public static mhe[] a() {
        int i = 10;
        mhe mheVar = new mhe(1, new int[0], new wpf(7, new lhe[]{new lhe(1, 19)}), new wpf(i, new lhe[]{new lhe(1, 16)}), new wpf(13, new lhe[]{new lhe(1, 13)}), new wpf(17, new lhe[]{new lhe(1, 9)}));
        int i2 = 22;
        mhe mheVar2 = new mhe(2, new int[]{6, 18}, new wpf(i, new lhe[]{new lhe(1, 34)}), new wpf(16, new lhe[]{new lhe(1, 28)}), new wpf(i2, new lhe[]{new lhe(1, 22)}), new wpf(28, new lhe[]{new lhe(1, 16)}));
        int i3 = 26;
        mhe mheVar3 = new mhe(3, new int[]{6, 22}, new wpf(15, new lhe[]{new lhe(1, 55)}), new wpf(i3, new lhe[]{new lhe(1, 44)}), new wpf(18, new lhe[]{new lhe(2, 17)}), new wpf(i2, new lhe[]{new lhe(2, 13)}));
        mhe mheVar4 = new mhe(4, new int[]{6, 26}, new wpf(20, new lhe[]{new lhe(1, 80)}), new wpf(18, new lhe[]{new lhe(2, 32)}), new wpf(i3, new lhe[]{new lhe(2, 24)}), new wpf(16, new lhe[]{new lhe(4, 9)}));
        mhe mheVar5 = new mhe(5, new int[]{6, 30}, new wpf(i3, new lhe[]{new lhe(1, q28.s1)}), new wpf(24, new lhe[]{new lhe(2, 43)}), new wpf(18, new lhe[]{new lhe(2, 15), new lhe(2, 16)}), new wpf(22, new lhe[]{new lhe(2, 11), new lhe(2, 12)}));
        mhe mheVar6 = new mhe(6, new int[]{6, 34}, new wpf(18, new lhe[]{new lhe(2, 68)}), new wpf(16, new lhe[]{new lhe(4, 27)}), new wpf(24, new lhe[]{new lhe(4, 19)}), new wpf(28, new lhe[]{new lhe(4, 15)}));
        mhe mheVar7 = new mhe(7, new int[]{6, 22, 38}, new wpf(20, new lhe[]{new lhe(2, 78)}), new wpf(18, new lhe[]{new lhe(4, 31)}), new wpf(18, new lhe[]{new lhe(2, 14), new lhe(4, 15)}), new wpf(26, new lhe[]{new lhe(4, 13), new lhe(1, 14)}));
        int i4 = 22;
        mhe mheVar8 = new mhe(8, new int[]{6, 24, 42}, new wpf(24, new lhe[]{new lhe(2, 97)}), new wpf(i4, new lhe[]{new lhe(2, 38), new lhe(2, 39)}), new wpf(i4, new lhe[]{new lhe(4, 18), new lhe(2, 19)}), new wpf(26, new lhe[]{new lhe(4, 14), new lhe(2, 15)}));
        mhe mheVar9 = new mhe(9, new int[]{6, 26, 46}, new wpf(30, new lhe[]{new lhe(2, q28.A1)}), new wpf(22, new lhe[]{new lhe(3, 36), new lhe(2, 37)}), new wpf(20, new lhe[]{new lhe(4, 16), new lhe(4, 17)}), new wpf(24, new lhe[]{new lhe(4, 12), new lhe(4, 13)}));
        mhe mheVar10 = new mhe(10, new int[]{6, 28, 50}, new wpf(18, new lhe[]{new lhe(2, 68), new lhe(2, 69)}), new wpf(26, new lhe[]{new lhe(4, 43), new lhe(1, 44)}), new wpf(24, new lhe[]{new lhe(6, 19), new lhe(2, 20)}), new wpf(28, new lhe[]{new lhe(6, 15), new lhe(2, 16)}));
        mhe mheVar11 = new mhe(11, new int[]{6, 30, 54}, new wpf(20, new lhe[]{new lhe(4, 81)}), new wpf(30, new lhe[]{new lhe(1, 50), new lhe(4, 51)}), new wpf(28, new lhe[]{new lhe(4, 22), new lhe(4, 23)}), new wpf(24, new lhe[]{new lhe(3, 12), new lhe(8, 13)}));
        mhe mheVar12 = new mhe(12, new int[]{6, 32, 58}, new wpf(24, new lhe[]{new lhe(2, 92), new lhe(2, 93)}), new wpf(22, new lhe[]{new lhe(6, 36), new lhe(2, 37)}), new wpf(26, new lhe[]{new lhe(4, 20), new lhe(6, 21)}), new wpf(28, new lhe[]{new lhe(7, 14), new lhe(4, 15)}));
        mhe mheVar13 = new mhe(13, new int[]{6, 34, 62}, new wpf(26, new lhe[]{new lhe(4, q28.r1)}), new wpf(22, new lhe[]{new lhe(8, 37), new lhe(1, 38)}), new wpf(24, new lhe[]{new lhe(8, 20), new lhe(4, 21)}), new wpf(22, new lhe[]{new lhe(12, 11), new lhe(4, 12)}));
        mhe mheVar14 = new mhe(14, new int[]{6, 26, 46, 66}, new wpf(30, new lhe[]{new lhe(3, q28.z1), new lhe(1, q28.A1)}), new wpf(24, new lhe[]{new lhe(4, 40), new lhe(5, 41)}), new wpf(20, new lhe[]{new lhe(11, 16), new lhe(5, 17)}), new wpf(24, new lhe[]{new lhe(11, 12), new lhe(5, 13)}));
        mhe mheVar15 = new mhe(15, new int[]{6, 26, 48, 70}, new wpf(22, new lhe[]{new lhe(5, 87), new lhe(1, 88)}), new wpf(24, new lhe[]{new lhe(5, 41), new lhe(5, 42)}), new wpf(30, new lhe[]{new lhe(5, 24), new lhe(7, 25)}), new wpf(24, new lhe[]{new lhe(11, 12), new lhe(7, 13)}));
        mhe mheVar16 = new mhe(16, new int[]{6, 26, 50, 74}, new wpf(24, new lhe[]{new lhe(5, 98), new lhe(1, 99)}), new wpf(28, new lhe[]{new lhe(7, 45), new lhe(3, 46)}), new wpf(24, new lhe[]{new lhe(15, 19), new lhe(2, 20)}), new wpf(30, new lhe[]{new lhe(3, 15), new lhe(13, 16)}));
        mhe mheVar17 = new mhe(17, new int[]{6, 30, 54, 78}, new wpf(28, new lhe[]{new lhe(1, q28.r1), new lhe(5, q28.s1)}), new wpf(28, new lhe[]{new lhe(10, 46), new lhe(1, 47)}), new wpf(28, new lhe[]{new lhe(1, 22), new lhe(15, 23)}), new wpf(28, new lhe[]{new lhe(2, 14), new lhe(17, 15)}));
        mhe mheVar18 = new mhe(18, new int[]{6, 30, 56, 82}, new wpf(30, new lhe[]{new lhe(5, q28.E1), new lhe(1, q28.F1)}), new wpf(26, new lhe[]{new lhe(9, 43), new lhe(4, 44)}), new wpf(28, new lhe[]{new lhe(17, 22), new lhe(1, 23)}), new wpf(28, new lhe[]{new lhe(2, 14), new lhe(19, 15)}));
        mhe mheVar19 = new mhe(19, new int[]{6, 30, 58, 86}, new wpf(28, new lhe[]{new lhe(3, q28.x1), new lhe(4, q28.y1)}), new wpf(26, new lhe[]{new lhe(3, 44), new lhe(11, 45)}), new wpf(26, new lhe[]{new lhe(17, 21), new lhe(4, 22)}), new wpf(26, new lhe[]{new lhe(9, 13), new lhe(16, 14)}));
        int i5 = 28;
        mhe mheVar20 = new mhe(20, new int[]{6, 34, 62, 90}, new wpf(28, new lhe[]{new lhe(3, q28.r1), new lhe(5, q28.s1)}), new wpf(26, new lhe[]{new lhe(3, 41), new lhe(13, 42)}), new wpf(30, new lhe[]{new lhe(15, 24), new lhe(5, 25)}), new wpf(i5, new lhe[]{new lhe(15, 15), new lhe(10, 16)}));
        mhe mheVar21 = new mhe(21, new int[]{6, 28, 50, 72, 94}, new wpf(i5, new lhe[]{new lhe(4, q28.A1), new lhe(4, q28.B1)}), new wpf(26, new lhe[]{new lhe(17, 42)}), new wpf(28, new lhe[]{new lhe(17, 22), new lhe(6, 23)}), new wpf(30, new lhe[]{new lhe(19, 16), new lhe(6, 17)}));
        int i6 = 28;
        int i7 = 28;
        return new mhe[]{mheVar, mheVar2, mheVar3, mheVar4, mheVar5, mheVar6, mheVar7, mheVar8, mheVar9, mheVar10, mheVar11, mheVar12, mheVar13, mheVar14, mheVar15, mheVar16, mheVar17, mheVar18, mheVar19, mheVar20, mheVar21, new mhe(22, new int[]{6, 26, 50, 74, 98}, new wpf(i6, new lhe[]{new lhe(2, q28.v1), new lhe(7, q28.w1)}), new wpf(i6, new lhe[]{new lhe(17, 46)}), new wpf(30, new lhe[]{new lhe(7, 24), new lhe(16, 25)}), new wpf(24, new lhe[]{new lhe(34, 13)})), new mhe(23, new int[]{6, 30, 54, 78, q28.m1}, new wpf(30, new lhe[]{new lhe(4, q28.F1), new lhe(5, q28.G1)}), new wpf(28, new lhe[]{new lhe(4, 47), new lhe(14, 48)}), new wpf(30, new lhe[]{new lhe(11, 24), new lhe(14, 25)}), new wpf(30, new lhe[]{new lhe(16, 15), new lhe(14, 16)})), new mhe(24, new int[]{6, 28, 54, 80, q28.q1}, new wpf(30, new lhe[]{new lhe(6, q28.B1), new lhe(4, q28.C1)}), new wpf(28, new lhe[]{new lhe(6, 45), new lhe(14, 46)}), new wpf(30, new lhe[]{new lhe(11, 24), new lhe(16, 25)}), new wpf(30, new lhe[]{new lhe(30, 16), new lhe(2, 17)})), new mhe(25, new int[]{6, 32, 58, 84, q28.u1}, new wpf(26, new lhe[]{new lhe(8, q28.q1), new lhe(4, q28.r1)}), new wpf(28, new lhe[]{new lhe(8, 47), new lhe(13, 48)}), new wpf(30, new lhe[]{new lhe(7, 24), new lhe(22, 25)}), new wpf(30, new lhe[]{new lhe(22, 15), new lhe(13, 16)})), new mhe(26, new int[]{6, 30, 58, 86, q28.y1}, new wpf(i7, new lhe[]{new lhe(10, q28.y1), new lhe(2, q28.z1)}), new wpf(i7, new lhe[]{new lhe(19, 46), new lhe(4, 47)}), new wpf(28, new lhe[]{new lhe(28, 22), new lhe(6, 23)}), new wpf(30, new lhe[]{new lhe(33, 16), new lhe(4, 17)})), new mhe(27, new int[]{6, 34, 62, 90, q28.C1}, new wpf(30, new lhe[]{new lhe(8, q28.G1), new lhe(4, 123)}), new wpf(28, new lhe[]{new lhe(22, 45), new lhe(3, 46)}), new wpf(30, new lhe[]{new lhe(8, 23), new lhe(26, 24)}), new wpf(30, new lhe[]{new lhe(12, 15), new lhe(28, 16)})), new mhe(28, new int[]{6, 26, 50, 74, 98, q28.G1}, new wpf(30, new lhe[]{new lhe(3, q28.B1), new lhe(10, q28.C1)}), new wpf(28, new lhe[]{new lhe(3, 45), new lhe(23, 46)}), new wpf(30, new lhe[]{new lhe(4, 24), new lhe(31, 25)}), new wpf(30, new lhe[]{new lhe(11, 15), new lhe(31, 16)})), new mhe(29, new int[]{6, 30, 54, 78, q28.m1, q28.J1}, new wpf(30, new lhe[]{new lhe(7, q28.A1), new lhe(7, q28.B1)}), new wpf(28, new lhe[]{new lhe(21, 45), new lhe(7, 46)}), new wpf(30, new lhe[]{new lhe(1, 23), new lhe(37, 24)}), new wpf(30, new lhe[]{new lhe(19, 15), new lhe(26, 16)})), new mhe(30, new int[]{6, 26, 52, 78, q28.o1, q28.N1}, new wpf(30, new lhe[]{new lhe(5, q28.z1), new lhe(10, q28.A1)}), new wpf(28, new lhe[]{new lhe(19, 47), new lhe(10, 48)}), new wpf(30, new lhe[]{new lhe(15, 24), new lhe(25, 25)}), new wpf(30, new lhe[]{new lhe(23, 15), new lhe(25, 16)})), new mhe(31, new int[]{6, 30, 56, 82, q28.s1, q28.R1}, new wpf(30, new lhe[]{new lhe(13, q28.z1), new lhe(3, q28.A1)}), new wpf(28, new lhe[]{new lhe(2, 46), new lhe(29, 47)}), new wpf(30, new lhe[]{new lhe(42, 24), new lhe(1, 25)}), new wpf(30, new lhe[]{new lhe(23, 15), new lhe(28, 16)})), new mhe(32, new int[]{6, 34, 60, 86, q28.w1, q28.T1}, new wpf(30, new lhe[]{new lhe(17, q28.z1)}), new wpf(28, new lhe[]{new lhe(10, 46), new lhe(23, 47)}), new wpf(30, new lhe[]{new lhe(10, 24), new lhe(35, 25)}), new wpf(30, new lhe[]{new lhe(19, 15), new lhe(35, 16)})), new mhe(33, new int[]{6, 30, 58, 86, q28.y1, q28.X1}, new wpf(30, new lhe[]{new lhe(17, q28.z1), new lhe(1, q28.A1)}), new wpf(28, new lhe[]{new lhe(14, 46), new lhe(21, 47)}), new wpf(30, new lhe[]{new lhe(29, 24), new lhe(19, 25)}), new wpf(30, new lhe[]{new lhe(11, 15), new lhe(46, 16)})), new mhe(34, new int[]{6, 34, 62, 90, q28.C1, q28.b2}, new wpf(30, new lhe[]{new lhe(13, q28.z1), new lhe(6, q28.A1)}), new wpf(28, new lhe[]{new lhe(14, 46), new lhe(23, 47)}), new wpf(30, new lhe[]{new lhe(44, 24), new lhe(7, 25)}), new wpf(30, new lhe[]{new lhe(59, 16), new lhe(1, 17)})), new mhe(35, new int[]{6, 30, 54, 78, q28.m1, q28.J1, q28.f2}, new wpf(30, new lhe[]{new lhe(12, q28.F1), new lhe(7, q28.G1)}), new wpf(28, new lhe[]{new lhe(12, 47), new lhe(26, 48)}), new wpf(30, new lhe[]{new lhe(39, 24), new lhe(14, 25)}), new wpf(30, new lhe[]{new lhe(22, 15), new lhe(41, 16)})), new mhe(36, new int[]{6, 24, 50, 76, q28.m1, 128, q28.j2}, new wpf(30, new lhe[]{new lhe(6, q28.F1), new lhe(14, q28.G1)}), new wpf(28, new lhe[]{new lhe(6, 47), new lhe(34, 48)}), new wpf(30, new lhe[]{new lhe(46, 24), new lhe(10, 25)}), new wpf(30, new lhe[]{new lhe(2, 15), new lhe(64, 16)})), new mhe(37, new int[]{6, 28, 54, 80, q28.q1, q28.P1, q28.n2}, new wpf(30, new lhe[]{new lhe(17, q28.G1), new lhe(4, 123)}), new wpf(28, new lhe[]{new lhe(29, 46), new lhe(14, 47)}), new wpf(30, new lhe[]{new lhe(49, 24), new lhe(10, 25)}), new wpf(30, new lhe[]{new lhe(24, 15), new lhe(46, 16)})), new mhe(38, new int[]{6, 32, 58, 84, q28.u1, 136, q28.r2}, new wpf(30, new lhe[]{new lhe(4, q28.G1), new lhe(18, 123)}), new wpf(28, new lhe[]{new lhe(13, 46), new lhe(32, 47)}), new wpf(30, new lhe[]{new lhe(48, 24), new lhe(14, 25)}), new wpf(30, new lhe[]{new lhe(42, 15), new lhe(32, 16)})), new mhe(39, new int[]{6, 26, 54, 82, q28.u1, q28.T1, q28.v2}, new wpf(30, new lhe[]{new lhe(20, q28.B1), new lhe(4, q28.C1)}), new wpf(28, new lhe[]{new lhe(40, 47), new lhe(7, 48)}), new wpf(30, new lhe[]{new lhe(43, 24), new lhe(22, 25)}), new wpf(30, new lhe[]{new lhe(10, 15), new lhe(67, 16)})), new mhe(40, new int[]{6, 30, 58, 86, q28.y1, q28.X1, q28.z2}, new wpf(30, new lhe[]{new lhe(19, q28.C1), new lhe(6, q28.D1)}), new wpf(28, new lhe[]{new lhe(18, 47), new lhe(31, 48)}), new wpf(30, new lhe[]{new lhe(34, 24), new lhe(34, 25)}), new wpf(30, new lhe[]{new lhe(20, 15), new lhe(61, 16)}))};
    }

    public static mhe b(int i) {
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

    public static mhe c(int i) {
        if (i >= 1 && i <= 40) {
            return f[i - 1];
        }
        le8.d();
        return null;
    }

    public final String toString() {
        return String.valueOf((int) this.a);
    }
}
