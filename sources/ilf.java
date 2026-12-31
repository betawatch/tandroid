// default package

import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class ilf {
    public static final int[] e = {31892, 34236, 39577, 42195, 48118, 51042, 55367, 58893, 63784, 68472, 70749, 76311, 79154, 84390, 87683, 92361, 96236, 102084, 102881, 110507, 110734, 117786, 119615, 126325, 127568, 133589, 136944, 141498, 145311, 150283, 152622, 158308, 161089, 167017};
    public static final ilf[] f = a();
    public final byte a;
    public final int[] b;
    public final ctg[] c;
    public final int d;

    /* JADX WARN: Multi-variable type inference failed */
    public ilf(int i, int[] iArr, ctg... ctgVarArr) {
        this.a = i;
        this.b = iArr;
        this.c = ctgVarArr;
        ctg ctgVar = ctgVarArr[0];
        byte b = ctgVar.a;
        int i2 = 0;
        for (hlf hlfVar : (hlf[]) ctgVar.b) {
            i2 += (hlfVar.b + b) * hlfVar.a;
        }
        this.d = i2;
    }

    public static ilf[] a() {
        int i = 10;
        ilf ilfVar = new ilf(1, new int[0], new ctg(7, new hlf[]{new hlf(1, 19)}), new ctg(i, new hlf[]{new hlf(1, 16)}), new ctg(13, new hlf[]{new hlf(1, 13)}), new ctg(17, new hlf[]{new hlf(1, 9)}));
        int i2 = 22;
        ilf ilfVar2 = new ilf(2, new int[]{6, 18}, new ctg(i, new hlf[]{new hlf(1, 34)}), new ctg(16, new hlf[]{new hlf(1, 28)}), new ctg(i2, new hlf[]{new hlf(1, 22)}), new ctg(28, new hlf[]{new hlf(1, 16)}));
        int i3 = 26;
        ilf ilfVar3 = new ilf(3, new int[]{6, 22}, new ctg(15, new hlf[]{new hlf(1, 55)}), new ctg(i3, new hlf[]{new hlf(1, 44)}), new ctg(18, new hlf[]{new hlf(2, 17)}), new ctg(i2, new hlf[]{new hlf(2, 13)}));
        ilf ilfVar4 = new ilf(4, new int[]{6, 26}, new ctg(20, new hlf[]{new hlf(1, 80)}), new ctg(18, new hlf[]{new hlf(2, 32)}), new ctg(i3, new hlf[]{new hlf(2, 24)}), new ctg(16, new hlf[]{new hlf(4, 9)}));
        ilf ilfVar5 = new ilf(5, new int[]{6, 30}, new ctg(i3, new hlf[]{new hlf(1, ws7.s1)}), new ctg(24, new hlf[]{new hlf(2, 43)}), new ctg(18, new hlf[]{new hlf(2, 15), new hlf(2, 16)}), new ctg(22, new hlf[]{new hlf(2, 11), new hlf(2, 12)}));
        ilf ilfVar6 = new ilf(6, new int[]{6, 34}, new ctg(18, new hlf[]{new hlf(2, 68)}), new ctg(16, new hlf[]{new hlf(4, 27)}), new ctg(24, new hlf[]{new hlf(4, 19)}), new ctg(28, new hlf[]{new hlf(4, 15)}));
        ilf ilfVar7 = new ilf(7, new int[]{6, 22, 38}, new ctg(20, new hlf[]{new hlf(2, 78)}), new ctg(18, new hlf[]{new hlf(4, 31)}), new ctg(18, new hlf[]{new hlf(2, 14), new hlf(4, 15)}), new ctg(26, new hlf[]{new hlf(4, 13), new hlf(1, 14)}));
        int i4 = 22;
        ilf ilfVar8 = new ilf(8, new int[]{6, 24, 42}, new ctg(24, new hlf[]{new hlf(2, 97)}), new ctg(i4, new hlf[]{new hlf(2, 38), new hlf(2, 39)}), new ctg(i4, new hlf[]{new hlf(4, 18), new hlf(2, 19)}), new ctg(26, new hlf[]{new hlf(4, 14), new hlf(2, 15)}));
        ilf ilfVar9 = new ilf(9, new int[]{6, 26, 46}, new ctg(30, new hlf[]{new hlf(2, ws7.A1)}), new ctg(22, new hlf[]{new hlf(3, 36), new hlf(2, 37)}), new ctg(20, new hlf[]{new hlf(4, 16), new hlf(4, 17)}), new ctg(24, new hlf[]{new hlf(4, 12), new hlf(4, 13)}));
        ilf ilfVar10 = new ilf(10, new int[]{6, 28, 50}, new ctg(18, new hlf[]{new hlf(2, 68), new hlf(2, 69)}), new ctg(26, new hlf[]{new hlf(4, 43), new hlf(1, 44)}), new ctg(24, new hlf[]{new hlf(6, 19), new hlf(2, 20)}), new ctg(28, new hlf[]{new hlf(6, 15), new hlf(2, 16)}));
        ilf ilfVar11 = new ilf(11, new int[]{6, 30, 54}, new ctg(20, new hlf[]{new hlf(4, 81)}), new ctg(30, new hlf[]{new hlf(1, 50), new hlf(4, 51)}), new ctg(28, new hlf[]{new hlf(4, 22), new hlf(4, 23)}), new ctg(24, new hlf[]{new hlf(3, 12), new hlf(8, 13)}));
        ilf ilfVar12 = new ilf(12, new int[]{6, 32, 58}, new ctg(24, new hlf[]{new hlf(2, 92), new hlf(2, 93)}), new ctg(22, new hlf[]{new hlf(6, 36), new hlf(2, 37)}), new ctg(26, new hlf[]{new hlf(4, 20), new hlf(6, 21)}), new ctg(28, new hlf[]{new hlf(7, 14), new hlf(4, 15)}));
        ilf ilfVar13 = new ilf(13, new int[]{6, 34, 62}, new ctg(26, new hlf[]{new hlf(4, ws7.r1)}), new ctg(22, new hlf[]{new hlf(8, 37), new hlf(1, 38)}), new ctg(24, new hlf[]{new hlf(8, 20), new hlf(4, 21)}), new ctg(22, new hlf[]{new hlf(12, 11), new hlf(4, 12)}));
        ilf ilfVar14 = new ilf(14, new int[]{6, 26, 46, 66}, new ctg(30, new hlf[]{new hlf(3, ws7.z1), new hlf(1, ws7.A1)}), new ctg(24, new hlf[]{new hlf(4, 40), new hlf(5, 41)}), new ctg(20, new hlf[]{new hlf(11, 16), new hlf(5, 17)}), new ctg(24, new hlf[]{new hlf(11, 12), new hlf(5, 13)}));
        ilf ilfVar15 = new ilf(15, new int[]{6, 26, 48, 70}, new ctg(22, new hlf[]{new hlf(5, 87), new hlf(1, 88)}), new ctg(24, new hlf[]{new hlf(5, 41), new hlf(5, 42)}), new ctg(30, new hlf[]{new hlf(5, 24), new hlf(7, 25)}), new ctg(24, new hlf[]{new hlf(11, 12), new hlf(7, 13)}));
        ilf ilfVar16 = new ilf(16, new int[]{6, 26, 50, 74}, new ctg(24, new hlf[]{new hlf(5, 98), new hlf(1, 99)}), new ctg(28, new hlf[]{new hlf(7, 45), new hlf(3, 46)}), new ctg(24, new hlf[]{new hlf(15, 19), new hlf(2, 20)}), new ctg(30, new hlf[]{new hlf(3, 15), new hlf(13, 16)}));
        ilf ilfVar17 = new ilf(17, new int[]{6, 30, 54, 78}, new ctg(28, new hlf[]{new hlf(1, ws7.r1), new hlf(5, ws7.s1)}), new ctg(28, new hlf[]{new hlf(10, 46), new hlf(1, 47)}), new ctg(28, new hlf[]{new hlf(1, 22), new hlf(15, 23)}), new ctg(28, new hlf[]{new hlf(2, 14), new hlf(17, 15)}));
        ilf ilfVar18 = new ilf(18, new int[]{6, 30, 56, 82}, new ctg(30, new hlf[]{new hlf(5, ws7.E1), new hlf(1, ws7.F1)}), new ctg(26, new hlf[]{new hlf(9, 43), new hlf(4, 44)}), new ctg(28, new hlf[]{new hlf(17, 22), new hlf(1, 23)}), new ctg(28, new hlf[]{new hlf(2, 14), new hlf(19, 15)}));
        ilf ilfVar19 = new ilf(19, new int[]{6, 30, 58, 86}, new ctg(28, new hlf[]{new hlf(3, ws7.x1), new hlf(4, ws7.y1)}), new ctg(26, new hlf[]{new hlf(3, 44), new hlf(11, 45)}), new ctg(26, new hlf[]{new hlf(17, 21), new hlf(4, 22)}), new ctg(26, new hlf[]{new hlf(9, 13), new hlf(16, 14)}));
        int i5 = 28;
        ilf ilfVar20 = new ilf(20, new int[]{6, 34, 62, 90}, new ctg(28, new hlf[]{new hlf(3, ws7.r1), new hlf(5, ws7.s1)}), new ctg(26, new hlf[]{new hlf(3, 41), new hlf(13, 42)}), new ctg(30, new hlf[]{new hlf(15, 24), new hlf(5, 25)}), new ctg(i5, new hlf[]{new hlf(15, 15), new hlf(10, 16)}));
        ilf ilfVar21 = new ilf(21, new int[]{6, 28, 50, 72, 94}, new ctg(i5, new hlf[]{new hlf(4, ws7.A1), new hlf(4, ws7.B1)}), new ctg(26, new hlf[]{new hlf(17, 42)}), new ctg(28, new hlf[]{new hlf(17, 22), new hlf(6, 23)}), new ctg(30, new hlf[]{new hlf(19, 16), new hlf(6, 17)}));
        int i6 = 28;
        int i7 = 28;
        return new ilf[]{ilfVar, ilfVar2, ilfVar3, ilfVar4, ilfVar5, ilfVar6, ilfVar7, ilfVar8, ilfVar9, ilfVar10, ilfVar11, ilfVar12, ilfVar13, ilfVar14, ilfVar15, ilfVar16, ilfVar17, ilfVar18, ilfVar19, ilfVar20, ilfVar21, new ilf(22, new int[]{6, 26, 50, 74, 98}, new ctg(i6, new hlf[]{new hlf(2, ws7.v1), new hlf(7, ws7.w1)}), new ctg(i6, new hlf[]{new hlf(17, 46)}), new ctg(30, new hlf[]{new hlf(7, 24), new hlf(16, 25)}), new ctg(24, new hlf[]{new hlf(34, 13)})), new ilf(23, new int[]{6, 30, 54, 78, ws7.m1}, new ctg(30, new hlf[]{new hlf(4, ws7.F1), new hlf(5, ws7.G1)}), new ctg(28, new hlf[]{new hlf(4, 47), new hlf(14, 48)}), new ctg(30, new hlf[]{new hlf(11, 24), new hlf(14, 25)}), new ctg(30, new hlf[]{new hlf(16, 15), new hlf(14, 16)})), new ilf(24, new int[]{6, 28, 54, 80, ws7.q1}, new ctg(30, new hlf[]{new hlf(6, ws7.B1), new hlf(4, ws7.C1)}), new ctg(28, new hlf[]{new hlf(6, 45), new hlf(14, 46)}), new ctg(30, new hlf[]{new hlf(11, 24), new hlf(16, 25)}), new ctg(30, new hlf[]{new hlf(30, 16), new hlf(2, 17)})), new ilf(25, new int[]{6, 32, 58, 84, ws7.u1}, new ctg(26, new hlf[]{new hlf(8, ws7.q1), new hlf(4, ws7.r1)}), new ctg(28, new hlf[]{new hlf(8, 47), new hlf(13, 48)}), new ctg(30, new hlf[]{new hlf(7, 24), new hlf(22, 25)}), new ctg(30, new hlf[]{new hlf(22, 15), new hlf(13, 16)})), new ilf(26, new int[]{6, 30, 58, 86, ws7.y1}, new ctg(i7, new hlf[]{new hlf(10, ws7.y1), new hlf(2, ws7.z1)}), new ctg(i7, new hlf[]{new hlf(19, 46), new hlf(4, 47)}), new ctg(28, new hlf[]{new hlf(28, 22), new hlf(6, 23)}), new ctg(30, new hlf[]{new hlf(33, 16), new hlf(4, 17)})), new ilf(27, new int[]{6, 34, 62, 90, ws7.C1}, new ctg(30, new hlf[]{new hlf(8, ws7.G1), new hlf(4, 123)}), new ctg(28, new hlf[]{new hlf(22, 45), new hlf(3, 46)}), new ctg(30, new hlf[]{new hlf(8, 23), new hlf(26, 24)}), new ctg(30, new hlf[]{new hlf(12, 15), new hlf(28, 16)})), new ilf(28, new int[]{6, 26, 50, 74, 98, ws7.G1}, new ctg(30, new hlf[]{new hlf(3, ws7.B1), new hlf(10, ws7.C1)}), new ctg(28, new hlf[]{new hlf(3, 45), new hlf(23, 46)}), new ctg(30, new hlf[]{new hlf(4, 24), new hlf(31, 25)}), new ctg(30, new hlf[]{new hlf(11, 15), new hlf(31, 16)})), new ilf(29, new int[]{6, 30, 54, 78, ws7.m1, ws7.J1}, new ctg(30, new hlf[]{new hlf(7, ws7.A1), new hlf(7, ws7.B1)}), new ctg(28, new hlf[]{new hlf(21, 45), new hlf(7, 46)}), new ctg(30, new hlf[]{new hlf(1, 23), new hlf(37, 24)}), new ctg(30, new hlf[]{new hlf(19, 15), new hlf(26, 16)})), new ilf(30, new int[]{6, 26, 52, 78, ws7.o1, ws7.N1}, new ctg(30, new hlf[]{new hlf(5, ws7.z1), new hlf(10, ws7.A1)}), new ctg(28, new hlf[]{new hlf(19, 47), new hlf(10, 48)}), new ctg(30, new hlf[]{new hlf(15, 24), new hlf(25, 25)}), new ctg(30, new hlf[]{new hlf(23, 15), new hlf(25, 16)})), new ilf(31, new int[]{6, 30, 56, 82, ws7.s1, ws7.R1}, new ctg(30, new hlf[]{new hlf(13, ws7.z1), new hlf(3, ws7.A1)}), new ctg(28, new hlf[]{new hlf(2, 46), new hlf(29, 47)}), new ctg(30, new hlf[]{new hlf(42, 24), new hlf(1, 25)}), new ctg(30, new hlf[]{new hlf(23, 15), new hlf(28, 16)})), new ilf(32, new int[]{6, 34, 60, 86, ws7.w1, ws7.T1}, new ctg(30, new hlf[]{new hlf(17, ws7.z1)}), new ctg(28, new hlf[]{new hlf(10, 46), new hlf(23, 47)}), new ctg(30, new hlf[]{new hlf(10, 24), new hlf(35, 25)}), new ctg(30, new hlf[]{new hlf(19, 15), new hlf(35, 16)})), new ilf(33, new int[]{6, 30, 58, 86, ws7.y1, ws7.X1}, new ctg(30, new hlf[]{new hlf(17, ws7.z1), new hlf(1, ws7.A1)}), new ctg(28, new hlf[]{new hlf(14, 46), new hlf(21, 47)}), new ctg(30, new hlf[]{new hlf(29, 24), new hlf(19, 25)}), new ctg(30, new hlf[]{new hlf(11, 15), new hlf(46, 16)})), new ilf(34, new int[]{6, 34, 62, 90, ws7.C1, ws7.b2}, new ctg(30, new hlf[]{new hlf(13, ws7.z1), new hlf(6, ws7.A1)}), new ctg(28, new hlf[]{new hlf(14, 46), new hlf(23, 47)}), new ctg(30, new hlf[]{new hlf(44, 24), new hlf(7, 25)}), new ctg(30, new hlf[]{new hlf(59, 16), new hlf(1, 17)})), new ilf(35, new int[]{6, 30, 54, 78, ws7.m1, ws7.J1, ws7.f2}, new ctg(30, new hlf[]{new hlf(12, ws7.F1), new hlf(7, ws7.G1)}), new ctg(28, new hlf[]{new hlf(12, 47), new hlf(26, 48)}), new ctg(30, new hlf[]{new hlf(39, 24), new hlf(14, 25)}), new ctg(30, new hlf[]{new hlf(22, 15), new hlf(41, 16)})), new ilf(36, new int[]{6, 24, 50, 76, ws7.m1, 128, ws7.j2}, new ctg(30, new hlf[]{new hlf(6, ws7.F1), new hlf(14, ws7.G1)}), new ctg(28, new hlf[]{new hlf(6, 47), new hlf(34, 48)}), new ctg(30, new hlf[]{new hlf(46, 24), new hlf(10, 25)}), new ctg(30, new hlf[]{new hlf(2, 15), new hlf(64, 16)})), new ilf(37, new int[]{6, 28, 54, 80, ws7.q1, ws7.P1, ws7.n2}, new ctg(30, new hlf[]{new hlf(17, ws7.G1), new hlf(4, 123)}), new ctg(28, new hlf[]{new hlf(29, 46), new hlf(14, 47)}), new ctg(30, new hlf[]{new hlf(49, 24), new hlf(10, 25)}), new ctg(30, new hlf[]{new hlf(24, 15), new hlf(46, 16)})), new ilf(38, new int[]{6, 32, 58, 84, ws7.u1, 136, ws7.r2}, new ctg(30, new hlf[]{new hlf(4, ws7.G1), new hlf(18, 123)}), new ctg(28, new hlf[]{new hlf(13, 46), new hlf(32, 47)}), new ctg(30, new hlf[]{new hlf(48, 24), new hlf(14, 25)}), new ctg(30, new hlf[]{new hlf(42, 15), new hlf(32, 16)})), new ilf(39, new int[]{6, 26, 54, 82, ws7.u1, ws7.T1, ws7.v2}, new ctg(30, new hlf[]{new hlf(20, ws7.B1), new hlf(4, ws7.C1)}), new ctg(28, new hlf[]{new hlf(40, 47), new hlf(7, 48)}), new ctg(30, new hlf[]{new hlf(43, 24), new hlf(22, 25)}), new ctg(30, new hlf[]{new hlf(10, 15), new hlf(67, 16)})), new ilf(40, new int[]{6, 30, 58, 86, ws7.y1, ws7.X1, ws7.z2}, new ctg(30, new hlf[]{new hlf(19, ws7.C1), new hlf(6, ws7.D1)}), new ctg(28, new hlf[]{new hlf(18, 47), new hlf(31, 48)}), new ctg(30, new hlf[]{new hlf(34, 24), new hlf(34, 25)}), new ctg(30, new hlf[]{new hlf(20, 15), new hlf(61, 16)}))};
    }

    public static ilf b(int i) {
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

    public static ilf c(int i) {
        if (i >= 1 && i <= 40) {
            return f[i - 1];
        }
        h58.d();
        return null;
    }

    public final String toString() {
        return String.valueOf((int) this.a);
    }
}
