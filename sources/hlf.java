// default package

import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class hlf {
    public static final int[] e = {31892, 34236, 39577, 42195, 48118, 51042, 55367, 58893, 63784, 68472, 70749, 76311, 79154, 84390, 87683, 92361, 96236, 102084, 102881, 110507, 110734, 117786, 119615, 126325, 127568, 133589, 136944, 141498, 145311, 150283, 152622, 158308, 161089, 167017};
    public static final hlf[] f = a();
    public final byte a;
    public final int[] b;
    public final vsg[] c;
    public final int d;

    /* JADX WARN: Multi-variable type inference failed */
    public hlf(int i, int[] iArr, vsg... vsgVarArr) {
        this.a = i;
        this.b = iArr;
        this.c = vsgVarArr;
        vsg vsgVar = vsgVarArr[0];
        byte b = vsgVar.a;
        int i2 = 0;
        for (glf glfVar : (glf[]) vsgVar.b) {
            i2 += (glfVar.b + b) * glfVar.a;
        }
        this.d = i2;
    }

    public static hlf[] a() {
        int i = 10;
        hlf hlfVar = new hlf(1, new int[0], new vsg(7, new glf[]{new glf(1, 19)}), new vsg(i, new glf[]{new glf(1, 16)}), new vsg(13, new glf[]{new glf(1, 13)}), new vsg(17, new glf[]{new glf(1, 9)}));
        int i2 = 22;
        hlf hlfVar2 = new hlf(2, new int[]{6, 18}, new vsg(i, new glf[]{new glf(1, 34)}), new vsg(16, new glf[]{new glf(1, 28)}), new vsg(i2, new glf[]{new glf(1, 22)}), new vsg(28, new glf[]{new glf(1, 16)}));
        int i3 = 26;
        hlf hlfVar3 = new hlf(3, new int[]{6, 22}, new vsg(15, new glf[]{new glf(1, 55)}), new vsg(i3, new glf[]{new glf(1, 44)}), new vsg(18, new glf[]{new glf(2, 17)}), new vsg(i2, new glf[]{new glf(2, 13)}));
        hlf hlfVar4 = new hlf(4, new int[]{6, 26}, new vsg(20, new glf[]{new glf(1, 80)}), new vsg(18, new glf[]{new glf(2, 32)}), new vsg(i3, new glf[]{new glf(2, 24)}), new vsg(16, new glf[]{new glf(4, 9)}));
        hlf hlfVar5 = new hlf(5, new int[]{6, 30}, new vsg(i3, new glf[]{new glf(1, jq7.s1)}), new vsg(24, new glf[]{new glf(2, 43)}), new vsg(18, new glf[]{new glf(2, 15), new glf(2, 16)}), new vsg(22, new glf[]{new glf(2, 11), new glf(2, 12)}));
        hlf hlfVar6 = new hlf(6, new int[]{6, 34}, new vsg(18, new glf[]{new glf(2, 68)}), new vsg(16, new glf[]{new glf(4, 27)}), new vsg(24, new glf[]{new glf(4, 19)}), new vsg(28, new glf[]{new glf(4, 15)}));
        hlf hlfVar7 = new hlf(7, new int[]{6, 22, 38}, new vsg(20, new glf[]{new glf(2, 78)}), new vsg(18, new glf[]{new glf(4, 31)}), new vsg(18, new glf[]{new glf(2, 14), new glf(4, 15)}), new vsg(26, new glf[]{new glf(4, 13), new glf(1, 14)}));
        int i4 = 22;
        hlf hlfVar8 = new hlf(8, new int[]{6, 24, 42}, new vsg(24, new glf[]{new glf(2, 97)}), new vsg(i4, new glf[]{new glf(2, 38), new glf(2, 39)}), new vsg(i4, new glf[]{new glf(4, 18), new glf(2, 19)}), new vsg(26, new glf[]{new glf(4, 14), new glf(2, 15)}));
        hlf hlfVar9 = new hlf(9, new int[]{6, 26, 46}, new vsg(30, new glf[]{new glf(2, jq7.A1)}), new vsg(22, new glf[]{new glf(3, 36), new glf(2, 37)}), new vsg(20, new glf[]{new glf(4, 16), new glf(4, 17)}), new vsg(24, new glf[]{new glf(4, 12), new glf(4, 13)}));
        hlf hlfVar10 = new hlf(10, new int[]{6, 28, 50}, new vsg(18, new glf[]{new glf(2, 68), new glf(2, 69)}), new vsg(26, new glf[]{new glf(4, 43), new glf(1, 44)}), new vsg(24, new glf[]{new glf(6, 19), new glf(2, 20)}), new vsg(28, new glf[]{new glf(6, 15), new glf(2, 16)}));
        hlf hlfVar11 = new hlf(11, new int[]{6, 30, 54}, new vsg(20, new glf[]{new glf(4, 81)}), new vsg(30, new glf[]{new glf(1, 50), new glf(4, 51)}), new vsg(28, new glf[]{new glf(4, 22), new glf(4, 23)}), new vsg(24, new glf[]{new glf(3, 12), new glf(8, 13)}));
        hlf hlfVar12 = new hlf(12, new int[]{6, 32, 58}, new vsg(24, new glf[]{new glf(2, 92), new glf(2, 93)}), new vsg(22, new glf[]{new glf(6, 36), new glf(2, 37)}), new vsg(26, new glf[]{new glf(4, 20), new glf(6, 21)}), new vsg(28, new glf[]{new glf(7, 14), new glf(4, 15)}));
        hlf hlfVar13 = new hlf(13, new int[]{6, 34, 62}, new vsg(26, new glf[]{new glf(4, jq7.r1)}), new vsg(22, new glf[]{new glf(8, 37), new glf(1, 38)}), new vsg(24, new glf[]{new glf(8, 20), new glf(4, 21)}), new vsg(22, new glf[]{new glf(12, 11), new glf(4, 12)}));
        hlf hlfVar14 = new hlf(14, new int[]{6, 26, 46, 66}, new vsg(30, new glf[]{new glf(3, jq7.z1), new glf(1, jq7.A1)}), new vsg(24, new glf[]{new glf(4, 40), new glf(5, 41)}), new vsg(20, new glf[]{new glf(11, 16), new glf(5, 17)}), new vsg(24, new glf[]{new glf(11, 12), new glf(5, 13)}));
        hlf hlfVar15 = new hlf(15, new int[]{6, 26, 48, 70}, new vsg(22, new glf[]{new glf(5, 87), new glf(1, 88)}), new vsg(24, new glf[]{new glf(5, 41), new glf(5, 42)}), new vsg(30, new glf[]{new glf(5, 24), new glf(7, 25)}), new vsg(24, new glf[]{new glf(11, 12), new glf(7, 13)}));
        hlf hlfVar16 = new hlf(16, new int[]{6, 26, 50, 74}, new vsg(24, new glf[]{new glf(5, 98), new glf(1, 99)}), new vsg(28, new glf[]{new glf(7, 45), new glf(3, 46)}), new vsg(24, new glf[]{new glf(15, 19), new glf(2, 20)}), new vsg(30, new glf[]{new glf(3, 15), new glf(13, 16)}));
        hlf hlfVar17 = new hlf(17, new int[]{6, 30, 54, 78}, new vsg(28, new glf[]{new glf(1, jq7.r1), new glf(5, jq7.s1)}), new vsg(28, new glf[]{new glf(10, 46), new glf(1, 47)}), new vsg(28, new glf[]{new glf(1, 22), new glf(15, 23)}), new vsg(28, new glf[]{new glf(2, 14), new glf(17, 15)}));
        hlf hlfVar18 = new hlf(18, new int[]{6, 30, 56, 82}, new vsg(30, new glf[]{new glf(5, jq7.E1), new glf(1, jq7.F1)}), new vsg(26, new glf[]{new glf(9, 43), new glf(4, 44)}), new vsg(28, new glf[]{new glf(17, 22), new glf(1, 23)}), new vsg(28, new glf[]{new glf(2, 14), new glf(19, 15)}));
        hlf hlfVar19 = new hlf(19, new int[]{6, 30, 58, 86}, new vsg(28, new glf[]{new glf(3, jq7.x1), new glf(4, jq7.y1)}), new vsg(26, new glf[]{new glf(3, 44), new glf(11, 45)}), new vsg(26, new glf[]{new glf(17, 21), new glf(4, 22)}), new vsg(26, new glf[]{new glf(9, 13), new glf(16, 14)}));
        int i5 = 28;
        hlf hlfVar20 = new hlf(20, new int[]{6, 34, 62, 90}, new vsg(28, new glf[]{new glf(3, jq7.r1), new glf(5, jq7.s1)}), new vsg(26, new glf[]{new glf(3, 41), new glf(13, 42)}), new vsg(30, new glf[]{new glf(15, 24), new glf(5, 25)}), new vsg(i5, new glf[]{new glf(15, 15), new glf(10, 16)}));
        hlf hlfVar21 = new hlf(21, new int[]{6, 28, 50, 72, 94}, new vsg(i5, new glf[]{new glf(4, jq7.A1), new glf(4, jq7.B1)}), new vsg(26, new glf[]{new glf(17, 42)}), new vsg(28, new glf[]{new glf(17, 22), new glf(6, 23)}), new vsg(30, new glf[]{new glf(19, 16), new glf(6, 17)}));
        int i6 = 28;
        int i7 = 28;
        return new hlf[]{hlfVar, hlfVar2, hlfVar3, hlfVar4, hlfVar5, hlfVar6, hlfVar7, hlfVar8, hlfVar9, hlfVar10, hlfVar11, hlfVar12, hlfVar13, hlfVar14, hlfVar15, hlfVar16, hlfVar17, hlfVar18, hlfVar19, hlfVar20, hlfVar21, new hlf(22, new int[]{6, 26, 50, 74, 98}, new vsg(i6, new glf[]{new glf(2, jq7.v1), new glf(7, jq7.w1)}), new vsg(i6, new glf[]{new glf(17, 46)}), new vsg(30, new glf[]{new glf(7, 24), new glf(16, 25)}), new vsg(24, new glf[]{new glf(34, 13)})), new hlf(23, new int[]{6, 30, 54, 78, jq7.m1}, new vsg(30, new glf[]{new glf(4, jq7.F1), new glf(5, jq7.G1)}), new vsg(28, new glf[]{new glf(4, 47), new glf(14, 48)}), new vsg(30, new glf[]{new glf(11, 24), new glf(14, 25)}), new vsg(30, new glf[]{new glf(16, 15), new glf(14, 16)})), new hlf(24, new int[]{6, 28, 54, 80, jq7.q1}, new vsg(30, new glf[]{new glf(6, jq7.B1), new glf(4, jq7.C1)}), new vsg(28, new glf[]{new glf(6, 45), new glf(14, 46)}), new vsg(30, new glf[]{new glf(11, 24), new glf(16, 25)}), new vsg(30, new glf[]{new glf(30, 16), new glf(2, 17)})), new hlf(25, new int[]{6, 32, 58, 84, jq7.u1}, new vsg(26, new glf[]{new glf(8, jq7.q1), new glf(4, jq7.r1)}), new vsg(28, new glf[]{new glf(8, 47), new glf(13, 48)}), new vsg(30, new glf[]{new glf(7, 24), new glf(22, 25)}), new vsg(30, new glf[]{new glf(22, 15), new glf(13, 16)})), new hlf(26, new int[]{6, 30, 58, 86, jq7.y1}, new vsg(i7, new glf[]{new glf(10, jq7.y1), new glf(2, jq7.z1)}), new vsg(i7, new glf[]{new glf(19, 46), new glf(4, 47)}), new vsg(28, new glf[]{new glf(28, 22), new glf(6, 23)}), new vsg(30, new glf[]{new glf(33, 16), new glf(4, 17)})), new hlf(27, new int[]{6, 34, 62, 90, jq7.C1}, new vsg(30, new glf[]{new glf(8, jq7.G1), new glf(4, 123)}), new vsg(28, new glf[]{new glf(22, 45), new glf(3, 46)}), new vsg(30, new glf[]{new glf(8, 23), new glf(26, 24)}), new vsg(30, new glf[]{new glf(12, 15), new glf(28, 16)})), new hlf(28, new int[]{6, 26, 50, 74, 98, jq7.G1}, new vsg(30, new glf[]{new glf(3, jq7.B1), new glf(10, jq7.C1)}), new vsg(28, new glf[]{new glf(3, 45), new glf(23, 46)}), new vsg(30, new glf[]{new glf(4, 24), new glf(31, 25)}), new vsg(30, new glf[]{new glf(11, 15), new glf(31, 16)})), new hlf(29, new int[]{6, 30, 54, 78, jq7.m1, jq7.J1}, new vsg(30, new glf[]{new glf(7, jq7.A1), new glf(7, jq7.B1)}), new vsg(28, new glf[]{new glf(21, 45), new glf(7, 46)}), new vsg(30, new glf[]{new glf(1, 23), new glf(37, 24)}), new vsg(30, new glf[]{new glf(19, 15), new glf(26, 16)})), new hlf(30, new int[]{6, 26, 52, 78, jq7.o1, jq7.N1}, new vsg(30, new glf[]{new glf(5, jq7.z1), new glf(10, jq7.A1)}), new vsg(28, new glf[]{new glf(19, 47), new glf(10, 48)}), new vsg(30, new glf[]{new glf(15, 24), new glf(25, 25)}), new vsg(30, new glf[]{new glf(23, 15), new glf(25, 16)})), new hlf(31, new int[]{6, 30, 56, 82, jq7.s1, jq7.R1}, new vsg(30, new glf[]{new glf(13, jq7.z1), new glf(3, jq7.A1)}), new vsg(28, new glf[]{new glf(2, 46), new glf(29, 47)}), new vsg(30, new glf[]{new glf(42, 24), new glf(1, 25)}), new vsg(30, new glf[]{new glf(23, 15), new glf(28, 16)})), new hlf(32, new int[]{6, 34, 60, 86, jq7.w1, jq7.T1}, new vsg(30, new glf[]{new glf(17, jq7.z1)}), new vsg(28, new glf[]{new glf(10, 46), new glf(23, 47)}), new vsg(30, new glf[]{new glf(10, 24), new glf(35, 25)}), new vsg(30, new glf[]{new glf(19, 15), new glf(35, 16)})), new hlf(33, new int[]{6, 30, 58, 86, jq7.y1, jq7.X1}, new vsg(30, new glf[]{new glf(17, jq7.z1), new glf(1, jq7.A1)}), new vsg(28, new glf[]{new glf(14, 46), new glf(21, 47)}), new vsg(30, new glf[]{new glf(29, 24), new glf(19, 25)}), new vsg(30, new glf[]{new glf(11, 15), new glf(46, 16)})), new hlf(34, new int[]{6, 34, 62, 90, jq7.C1, jq7.b2}, new vsg(30, new glf[]{new glf(13, jq7.z1), new glf(6, jq7.A1)}), new vsg(28, new glf[]{new glf(14, 46), new glf(23, 47)}), new vsg(30, new glf[]{new glf(44, 24), new glf(7, 25)}), new vsg(30, new glf[]{new glf(59, 16), new glf(1, 17)})), new hlf(35, new int[]{6, 30, 54, 78, jq7.m1, jq7.J1, jq7.f2}, new vsg(30, new glf[]{new glf(12, jq7.F1), new glf(7, jq7.G1)}), new vsg(28, new glf[]{new glf(12, 47), new glf(26, 48)}), new vsg(30, new glf[]{new glf(39, 24), new glf(14, 25)}), new vsg(30, new glf[]{new glf(22, 15), new glf(41, 16)})), new hlf(36, new int[]{6, 24, 50, 76, jq7.m1, 128, jq7.j2}, new vsg(30, new glf[]{new glf(6, jq7.F1), new glf(14, jq7.G1)}), new vsg(28, new glf[]{new glf(6, 47), new glf(34, 48)}), new vsg(30, new glf[]{new glf(46, 24), new glf(10, 25)}), new vsg(30, new glf[]{new glf(2, 15), new glf(64, 16)})), new hlf(37, new int[]{6, 28, 54, 80, jq7.q1, jq7.P1, jq7.n2}, new vsg(30, new glf[]{new glf(17, jq7.G1), new glf(4, 123)}), new vsg(28, new glf[]{new glf(29, 46), new glf(14, 47)}), new vsg(30, new glf[]{new glf(49, 24), new glf(10, 25)}), new vsg(30, new glf[]{new glf(24, 15), new glf(46, 16)})), new hlf(38, new int[]{6, 32, 58, 84, jq7.u1, 136, jq7.r2}, new vsg(30, new glf[]{new glf(4, jq7.G1), new glf(18, 123)}), new vsg(28, new glf[]{new glf(13, 46), new glf(32, 47)}), new vsg(30, new glf[]{new glf(48, 24), new glf(14, 25)}), new vsg(30, new glf[]{new glf(42, 15), new glf(32, 16)})), new hlf(39, new int[]{6, 26, 54, 82, jq7.u1, jq7.T1, jq7.v2}, new vsg(30, new glf[]{new glf(20, jq7.B1), new glf(4, jq7.C1)}), new vsg(28, new glf[]{new glf(40, 47), new glf(7, 48)}), new vsg(30, new glf[]{new glf(43, 24), new glf(22, 25)}), new vsg(30, new glf[]{new glf(10, 15), new glf(67, 16)})), new hlf(40, new int[]{6, 30, 58, 86, jq7.y1, jq7.X1, jq7.z2}, new vsg(30, new glf[]{new glf(19, jq7.C1), new glf(6, jq7.D1)}), new vsg(28, new glf[]{new glf(18, 47), new glf(31, 48)}), new vsg(30, new glf[]{new glf(34, 24), new glf(34, 25)}), new vsg(30, new glf[]{new glf(20, 15), new glf(61, 16)}))};
    }

    public static hlf b(int i) {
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

    public static hlf c(int i) {
        if (i >= 1 && i <= 40) {
            return f[i - 1];
        }
        r28.d();
        return null;
    }

    public final String toString() {
        return String.valueOf((int) this.a);
    }
}
