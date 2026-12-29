// default package

import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class fdf {
    public static final int[] e = {31892, 34236, 39577, 42195, 48118, 51042, 55367, 58893, 63784, 68472, 70749, 76311, 79154, 84390, 87683, 92361, 96236, 102084, 102881, 110507, 110734, 117786, 119615, 126325, 127568, 133589, 136944, 141498, 145311, 150283, 152622, 158308, 161089, 167017};
    public static final fdf[] f = a();
    public final byte a;
    public final int[] b;
    public final nlg[] c;
    public final int d;

    /* JADX WARN: Multi-variable type inference failed */
    public fdf(int i, int[] iArr, nlg... nlgVarArr) {
        this.a = i;
        this.b = iArr;
        this.c = nlgVarArr;
        nlg nlgVar = nlgVarArr[0];
        byte b = nlgVar.a;
        int i2 = 0;
        for (edf edfVar : (edf[]) nlgVar.b) {
            i2 += (edfVar.b + b) * edfVar.a;
        }
        this.d = i2;
    }

    public static fdf[] a() {
        int i = 10;
        fdf fdfVar = new fdf(1, new int[0], new nlg(7, new edf[]{new edf(1, 19)}), new nlg(i, new edf[]{new edf(1, 16)}), new nlg(13, new edf[]{new edf(1, 13)}), new nlg(17, new edf[]{new edf(1, 9)}));
        int i2 = 22;
        fdf fdfVar2 = new fdf(2, new int[]{6, 18}, new nlg(i, new edf[]{new edf(1, 34)}), new nlg(16, new edf[]{new edf(1, 28)}), new nlg(i2, new edf[]{new edf(1, 22)}), new nlg(28, new edf[]{new edf(1, 16)}));
        int i3 = 26;
        fdf fdfVar3 = new fdf(3, new int[]{6, 22}, new nlg(15, new edf[]{new edf(1, 55)}), new nlg(i3, new edf[]{new edf(1, 44)}), new nlg(18, new edf[]{new edf(2, 17)}), new nlg(i2, new edf[]{new edf(2, 13)}));
        fdf fdfVar4 = new fdf(4, new int[]{6, 26}, new nlg(20, new edf[]{new edf(1, 80)}), new nlg(18, new edf[]{new edf(2, 32)}), new nlg(i3, new edf[]{new edf(2, 24)}), new nlg(16, new edf[]{new edf(4, 9)}));
        fdf fdfVar5 = new fdf(5, new int[]{6, 30}, new nlg(i3, new edf[]{new edf(1, ex7.s1)}), new nlg(24, new edf[]{new edf(2, 43)}), new nlg(18, new edf[]{new edf(2, 15), new edf(2, 16)}), new nlg(22, new edf[]{new edf(2, 11), new edf(2, 12)}));
        fdf fdfVar6 = new fdf(6, new int[]{6, 34}, new nlg(18, new edf[]{new edf(2, 68)}), new nlg(16, new edf[]{new edf(4, 27)}), new nlg(24, new edf[]{new edf(4, 19)}), new nlg(28, new edf[]{new edf(4, 15)}));
        fdf fdfVar7 = new fdf(7, new int[]{6, 22, 38}, new nlg(20, new edf[]{new edf(2, 78)}), new nlg(18, new edf[]{new edf(4, 31)}), new nlg(18, new edf[]{new edf(2, 14), new edf(4, 15)}), new nlg(26, new edf[]{new edf(4, 13), new edf(1, 14)}));
        int i4 = 22;
        fdf fdfVar8 = new fdf(8, new int[]{6, 24, 42}, new nlg(24, new edf[]{new edf(2, 97)}), new nlg(i4, new edf[]{new edf(2, 38), new edf(2, 39)}), new nlg(i4, new edf[]{new edf(4, 18), new edf(2, 19)}), new nlg(26, new edf[]{new edf(4, 14), new edf(2, 15)}));
        fdf fdfVar9 = new fdf(9, new int[]{6, 26, 46}, new nlg(30, new edf[]{new edf(2, ex7.A1)}), new nlg(22, new edf[]{new edf(3, 36), new edf(2, 37)}), new nlg(20, new edf[]{new edf(4, 16), new edf(4, 17)}), new nlg(24, new edf[]{new edf(4, 12), new edf(4, 13)}));
        fdf fdfVar10 = new fdf(10, new int[]{6, 28, 50}, new nlg(18, new edf[]{new edf(2, 68), new edf(2, 69)}), new nlg(26, new edf[]{new edf(4, 43), new edf(1, 44)}), new nlg(24, new edf[]{new edf(6, 19), new edf(2, 20)}), new nlg(28, new edf[]{new edf(6, 15), new edf(2, 16)}));
        fdf fdfVar11 = new fdf(11, new int[]{6, 30, 54}, new nlg(20, new edf[]{new edf(4, 81)}), new nlg(30, new edf[]{new edf(1, 50), new edf(4, 51)}), new nlg(28, new edf[]{new edf(4, 22), new edf(4, 23)}), new nlg(24, new edf[]{new edf(3, 12), new edf(8, 13)}));
        fdf fdfVar12 = new fdf(12, new int[]{6, 32, 58}, new nlg(24, new edf[]{new edf(2, 92), new edf(2, 93)}), new nlg(22, new edf[]{new edf(6, 36), new edf(2, 37)}), new nlg(26, new edf[]{new edf(4, 20), new edf(6, 21)}), new nlg(28, new edf[]{new edf(7, 14), new edf(4, 15)}));
        fdf fdfVar13 = new fdf(13, new int[]{6, 34, 62}, new nlg(26, new edf[]{new edf(4, ex7.r1)}), new nlg(22, new edf[]{new edf(8, 37), new edf(1, 38)}), new nlg(24, new edf[]{new edf(8, 20), new edf(4, 21)}), new nlg(22, new edf[]{new edf(12, 11), new edf(4, 12)}));
        fdf fdfVar14 = new fdf(14, new int[]{6, 26, 46, 66}, new nlg(30, new edf[]{new edf(3, ex7.z1), new edf(1, ex7.A1)}), new nlg(24, new edf[]{new edf(4, 40), new edf(5, 41)}), new nlg(20, new edf[]{new edf(11, 16), new edf(5, 17)}), new nlg(24, new edf[]{new edf(11, 12), new edf(5, 13)}));
        fdf fdfVar15 = new fdf(15, new int[]{6, 26, 48, 70}, new nlg(22, new edf[]{new edf(5, 87), new edf(1, 88)}), new nlg(24, new edf[]{new edf(5, 41), new edf(5, 42)}), new nlg(30, new edf[]{new edf(5, 24), new edf(7, 25)}), new nlg(24, new edf[]{new edf(11, 12), new edf(7, 13)}));
        fdf fdfVar16 = new fdf(16, new int[]{6, 26, 50, 74}, new nlg(24, new edf[]{new edf(5, 98), new edf(1, 99)}), new nlg(28, new edf[]{new edf(7, 45), new edf(3, 46)}), new nlg(24, new edf[]{new edf(15, 19), new edf(2, 20)}), new nlg(30, new edf[]{new edf(3, 15), new edf(13, 16)}));
        fdf fdfVar17 = new fdf(17, new int[]{6, 30, 54, 78}, new nlg(28, new edf[]{new edf(1, ex7.r1), new edf(5, ex7.s1)}), new nlg(28, new edf[]{new edf(10, 46), new edf(1, 47)}), new nlg(28, new edf[]{new edf(1, 22), new edf(15, 23)}), new nlg(28, new edf[]{new edf(2, 14), new edf(17, 15)}));
        fdf fdfVar18 = new fdf(18, new int[]{6, 30, 56, 82}, new nlg(30, new edf[]{new edf(5, ex7.E1), new edf(1, ex7.F1)}), new nlg(26, new edf[]{new edf(9, 43), new edf(4, 44)}), new nlg(28, new edf[]{new edf(17, 22), new edf(1, 23)}), new nlg(28, new edf[]{new edf(2, 14), new edf(19, 15)}));
        fdf fdfVar19 = new fdf(19, new int[]{6, 30, 58, 86}, new nlg(28, new edf[]{new edf(3, ex7.x1), new edf(4, ex7.y1)}), new nlg(26, new edf[]{new edf(3, 44), new edf(11, 45)}), new nlg(26, new edf[]{new edf(17, 21), new edf(4, 22)}), new nlg(26, new edf[]{new edf(9, 13), new edf(16, 14)}));
        int i5 = 28;
        fdf fdfVar20 = new fdf(20, new int[]{6, 34, 62, 90}, new nlg(28, new edf[]{new edf(3, ex7.r1), new edf(5, ex7.s1)}), new nlg(26, new edf[]{new edf(3, 41), new edf(13, 42)}), new nlg(30, new edf[]{new edf(15, 24), new edf(5, 25)}), new nlg(i5, new edf[]{new edf(15, 15), new edf(10, 16)}));
        fdf fdfVar21 = new fdf(21, new int[]{6, 28, 50, 72, 94}, new nlg(i5, new edf[]{new edf(4, ex7.A1), new edf(4, ex7.B1)}), new nlg(26, new edf[]{new edf(17, 42)}), new nlg(28, new edf[]{new edf(17, 22), new edf(6, 23)}), new nlg(30, new edf[]{new edf(19, 16), new edf(6, 17)}));
        int i6 = 28;
        int i7 = 28;
        return new fdf[]{fdfVar, fdfVar2, fdfVar3, fdfVar4, fdfVar5, fdfVar6, fdfVar7, fdfVar8, fdfVar9, fdfVar10, fdfVar11, fdfVar12, fdfVar13, fdfVar14, fdfVar15, fdfVar16, fdfVar17, fdfVar18, fdfVar19, fdfVar20, fdfVar21, new fdf(22, new int[]{6, 26, 50, 74, 98}, new nlg(i6, new edf[]{new edf(2, ex7.v1), new edf(7, ex7.w1)}), new nlg(i6, new edf[]{new edf(17, 46)}), new nlg(30, new edf[]{new edf(7, 24), new edf(16, 25)}), new nlg(24, new edf[]{new edf(34, 13)})), new fdf(23, new int[]{6, 30, 54, 78, ex7.m1}, new nlg(30, new edf[]{new edf(4, ex7.F1), new edf(5, ex7.G1)}), new nlg(28, new edf[]{new edf(4, 47), new edf(14, 48)}), new nlg(30, new edf[]{new edf(11, 24), new edf(14, 25)}), new nlg(30, new edf[]{new edf(16, 15), new edf(14, 16)})), new fdf(24, new int[]{6, 28, 54, 80, ex7.q1}, new nlg(30, new edf[]{new edf(6, ex7.B1), new edf(4, ex7.C1)}), new nlg(28, new edf[]{new edf(6, 45), new edf(14, 46)}), new nlg(30, new edf[]{new edf(11, 24), new edf(16, 25)}), new nlg(30, new edf[]{new edf(30, 16), new edf(2, 17)})), new fdf(25, new int[]{6, 32, 58, 84, ex7.u1}, new nlg(26, new edf[]{new edf(8, ex7.q1), new edf(4, ex7.r1)}), new nlg(28, new edf[]{new edf(8, 47), new edf(13, 48)}), new nlg(30, new edf[]{new edf(7, 24), new edf(22, 25)}), new nlg(30, new edf[]{new edf(22, 15), new edf(13, 16)})), new fdf(26, new int[]{6, 30, 58, 86, ex7.y1}, new nlg(i7, new edf[]{new edf(10, ex7.y1), new edf(2, ex7.z1)}), new nlg(i7, new edf[]{new edf(19, 46), new edf(4, 47)}), new nlg(28, new edf[]{new edf(28, 22), new edf(6, 23)}), new nlg(30, new edf[]{new edf(33, 16), new edf(4, 17)})), new fdf(27, new int[]{6, 34, 62, 90, ex7.C1}, new nlg(30, new edf[]{new edf(8, ex7.G1), new edf(4, 123)}), new nlg(28, new edf[]{new edf(22, 45), new edf(3, 46)}), new nlg(30, new edf[]{new edf(8, 23), new edf(26, 24)}), new nlg(30, new edf[]{new edf(12, 15), new edf(28, 16)})), new fdf(28, new int[]{6, 26, 50, 74, 98, ex7.G1}, new nlg(30, new edf[]{new edf(3, ex7.B1), new edf(10, ex7.C1)}), new nlg(28, new edf[]{new edf(3, 45), new edf(23, 46)}), new nlg(30, new edf[]{new edf(4, 24), new edf(31, 25)}), new nlg(30, new edf[]{new edf(11, 15), new edf(31, 16)})), new fdf(29, new int[]{6, 30, 54, 78, ex7.m1, ex7.J1}, new nlg(30, new edf[]{new edf(7, ex7.A1), new edf(7, ex7.B1)}), new nlg(28, new edf[]{new edf(21, 45), new edf(7, 46)}), new nlg(30, new edf[]{new edf(1, 23), new edf(37, 24)}), new nlg(30, new edf[]{new edf(19, 15), new edf(26, 16)})), new fdf(30, new int[]{6, 26, 52, 78, ex7.o1, ex7.N1}, new nlg(30, new edf[]{new edf(5, ex7.z1), new edf(10, ex7.A1)}), new nlg(28, new edf[]{new edf(19, 47), new edf(10, 48)}), new nlg(30, new edf[]{new edf(15, 24), new edf(25, 25)}), new nlg(30, new edf[]{new edf(23, 15), new edf(25, 16)})), new fdf(31, new int[]{6, 30, 56, 82, ex7.s1, ex7.R1}, new nlg(30, new edf[]{new edf(13, ex7.z1), new edf(3, ex7.A1)}), new nlg(28, new edf[]{new edf(2, 46), new edf(29, 47)}), new nlg(30, new edf[]{new edf(42, 24), new edf(1, 25)}), new nlg(30, new edf[]{new edf(23, 15), new edf(28, 16)})), new fdf(32, new int[]{6, 34, 60, 86, ex7.w1, ex7.T1}, new nlg(30, new edf[]{new edf(17, ex7.z1)}), new nlg(28, new edf[]{new edf(10, 46), new edf(23, 47)}), new nlg(30, new edf[]{new edf(10, 24), new edf(35, 25)}), new nlg(30, new edf[]{new edf(19, 15), new edf(35, 16)})), new fdf(33, new int[]{6, 30, 58, 86, ex7.y1, ex7.X1}, new nlg(30, new edf[]{new edf(17, ex7.z1), new edf(1, ex7.A1)}), new nlg(28, new edf[]{new edf(14, 46), new edf(21, 47)}), new nlg(30, new edf[]{new edf(29, 24), new edf(19, 25)}), new nlg(30, new edf[]{new edf(11, 15), new edf(46, 16)})), new fdf(34, new int[]{6, 34, 62, 90, ex7.C1, ex7.b2}, new nlg(30, new edf[]{new edf(13, ex7.z1), new edf(6, ex7.A1)}), new nlg(28, new edf[]{new edf(14, 46), new edf(23, 47)}), new nlg(30, new edf[]{new edf(44, 24), new edf(7, 25)}), new nlg(30, new edf[]{new edf(59, 16), new edf(1, 17)})), new fdf(35, new int[]{6, 30, 54, 78, ex7.m1, ex7.J1, ex7.f2}, new nlg(30, new edf[]{new edf(12, ex7.F1), new edf(7, ex7.G1)}), new nlg(28, new edf[]{new edf(12, 47), new edf(26, 48)}), new nlg(30, new edf[]{new edf(39, 24), new edf(14, 25)}), new nlg(30, new edf[]{new edf(22, 15), new edf(41, 16)})), new fdf(36, new int[]{6, 24, 50, 76, ex7.m1, 128, ex7.j2}, new nlg(30, new edf[]{new edf(6, ex7.F1), new edf(14, ex7.G1)}), new nlg(28, new edf[]{new edf(6, 47), new edf(34, 48)}), new nlg(30, new edf[]{new edf(46, 24), new edf(10, 25)}), new nlg(30, new edf[]{new edf(2, 15), new edf(64, 16)})), new fdf(37, new int[]{6, 28, 54, 80, ex7.q1, ex7.P1, ex7.n2}, new nlg(30, new edf[]{new edf(17, ex7.G1), new edf(4, 123)}), new nlg(28, new edf[]{new edf(29, 46), new edf(14, 47)}), new nlg(30, new edf[]{new edf(49, 24), new edf(10, 25)}), new nlg(30, new edf[]{new edf(24, 15), new edf(46, 16)})), new fdf(38, new int[]{6, 32, 58, 84, ex7.u1, 136, ex7.r2}, new nlg(30, new edf[]{new edf(4, ex7.G1), new edf(18, 123)}), new nlg(28, new edf[]{new edf(13, 46), new edf(32, 47)}), new nlg(30, new edf[]{new edf(48, 24), new edf(14, 25)}), new nlg(30, new edf[]{new edf(42, 15), new edf(32, 16)})), new fdf(39, new int[]{6, 26, 54, 82, ex7.u1, ex7.T1, ex7.v2}, new nlg(30, new edf[]{new edf(20, ex7.B1), new edf(4, ex7.C1)}), new nlg(28, new edf[]{new edf(40, 47), new edf(7, 48)}), new nlg(30, new edf[]{new edf(43, 24), new edf(22, 25)}), new nlg(30, new edf[]{new edf(10, 15), new edf(67, 16)})), new fdf(40, new int[]{6, 30, 58, 86, ex7.y1, ex7.X1, ex7.z2}, new nlg(30, new edf[]{new edf(19, ex7.C1), new edf(6, ex7.D1)}), new nlg(28, new edf[]{new edf(18, 47), new edf(31, 48)}), new nlg(30, new edf[]{new edf(34, 24), new edf(34, 25)}), new nlg(30, new edf[]{new edf(20, 15), new edf(61, 16)}))};
    }

    public static fdf b(int i) {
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

    public static fdf c(int i) {
        if (i >= 1 && i <= 40) {
            return f[i - 1];
        }
        s98.d();
        return null;
    }

    public final String toString() {
        return String.valueOf((int) this.a);
    }
}
