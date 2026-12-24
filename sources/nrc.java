// default package

import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public final class nrc {
    public static final int[] e = {31892, 34236, 39577, 42195, 48118, 51042, 55367, 58893, 63784, 68472, 70749, 76311, 79154, 84390, 87683, 92361, 96236, 102084, 102881, 110507, 110734, 117786, 119615, 126325, 127568, 133589, 136944, 141498, 145311, 150283, 152622, 158308, 161089, 167017};
    public static final nrc[] f = a();
    public final byte a;
    public final int[] b;
    public final syd[] c;
    public final int d;

    /* JADX WARN: Multi-variable type inference failed */
    public nrc(int i, int[] iArr, syd... sydVarArr) {
        this.a = i;
        this.b = iArr;
        this.c = sydVarArr;
        syd sydVar = sydVarArr[0];
        byte b = sydVar.a;
        int i2 = 0;
        for (mrc mrcVar : (mrc[]) sydVar.b) {
            i2 += (mrcVar.b + b) * mrcVar.a;
        }
        this.d = i2;
    }

    public static nrc[] a() {
        int i = 10;
        nrc nrcVar = new nrc(1, new int[0], new syd(7, new mrc[]{new mrc(1, 19)}), new syd(i, new mrc[]{new mrc(1, 16)}), new syd(13, new mrc[]{new mrc(1, 13)}), new syd(17, new mrc[]{new mrc(1, 9)}));
        int i2 = 22;
        nrc nrcVar2 = new nrc(2, new int[]{6, 18}, new syd(i, new mrc[]{new mrc(1, 34)}), new syd(16, new mrc[]{new mrc(1, 28)}), new syd(i2, new mrc[]{new mrc(1, 22)}), new syd(28, new mrc[]{new mrc(1, 16)}));
        int i3 = 26;
        nrc nrcVar3 = new nrc(3, new int[]{6, 22}, new syd(15, new mrc[]{new mrc(1, 55)}), new syd(i3, new mrc[]{new mrc(1, 44)}), new syd(18, new mrc[]{new mrc(2, 17)}), new syd(i2, new mrc[]{new mrc(2, 13)}));
        nrc nrcVar4 = new nrc(4, new int[]{6, 26}, new syd(20, new mrc[]{new mrc(1, 80)}), new syd(18, new mrc[]{new mrc(2, 32)}), new syd(i3, new mrc[]{new mrc(2, 24)}), new syd(16, new mrc[]{new mrc(4, 9)}));
        nrc nrcVar5 = new nrc(5, new int[]{6, 30}, new syd(i3, new mrc[]{new mrc(1, xw7.s1)}), new syd(24, new mrc[]{new mrc(2, 43)}), new syd(18, new mrc[]{new mrc(2, 15), new mrc(2, 16)}), new syd(22, new mrc[]{new mrc(2, 11), new mrc(2, 12)}));
        nrc nrcVar6 = new nrc(6, new int[]{6, 34}, new syd(18, new mrc[]{new mrc(2, 68)}), new syd(16, new mrc[]{new mrc(4, 27)}), new syd(24, new mrc[]{new mrc(4, 19)}), new syd(28, new mrc[]{new mrc(4, 15)}));
        nrc nrcVar7 = new nrc(7, new int[]{6, 22, 38}, new syd(20, new mrc[]{new mrc(2, 78)}), new syd(18, new mrc[]{new mrc(4, 31)}), new syd(18, new mrc[]{new mrc(2, 14), new mrc(4, 15)}), new syd(26, new mrc[]{new mrc(4, 13), new mrc(1, 14)}));
        int i4 = 22;
        nrc nrcVar8 = new nrc(8, new int[]{6, 24, 42}, new syd(24, new mrc[]{new mrc(2, 97)}), new syd(i4, new mrc[]{new mrc(2, 38), new mrc(2, 39)}), new syd(i4, new mrc[]{new mrc(4, 18), new mrc(2, 19)}), new syd(26, new mrc[]{new mrc(4, 14), new mrc(2, 15)}));
        nrc nrcVar9 = new nrc(9, new int[]{6, 26, 46}, new syd(30, new mrc[]{new mrc(2, xw7.A1)}), new syd(22, new mrc[]{new mrc(3, 36), new mrc(2, 37)}), new syd(20, new mrc[]{new mrc(4, 16), new mrc(4, 17)}), new syd(24, new mrc[]{new mrc(4, 12), new mrc(4, 13)}));
        nrc nrcVar10 = new nrc(10, new int[]{6, 28, 50}, new syd(18, new mrc[]{new mrc(2, 68), new mrc(2, 69)}), new syd(26, new mrc[]{new mrc(4, 43), new mrc(1, 44)}), new syd(24, new mrc[]{new mrc(6, 19), new mrc(2, 20)}), new syd(28, new mrc[]{new mrc(6, 15), new mrc(2, 16)}));
        nrc nrcVar11 = new nrc(11, new int[]{6, 30, 54}, new syd(20, new mrc[]{new mrc(4, 81)}), new syd(30, new mrc[]{new mrc(1, 50), new mrc(4, 51)}), new syd(28, new mrc[]{new mrc(4, 22), new mrc(4, 23)}), new syd(24, new mrc[]{new mrc(3, 12), new mrc(8, 13)}));
        nrc nrcVar12 = new nrc(12, new int[]{6, 32, 58}, new syd(24, new mrc[]{new mrc(2, 92), new mrc(2, 93)}), new syd(22, new mrc[]{new mrc(6, 36), new mrc(2, 37)}), new syd(26, new mrc[]{new mrc(4, 20), new mrc(6, 21)}), new syd(28, new mrc[]{new mrc(7, 14), new mrc(4, 15)}));
        nrc nrcVar13 = new nrc(13, new int[]{6, 34, 62}, new syd(26, new mrc[]{new mrc(4, xw7.r1)}), new syd(22, new mrc[]{new mrc(8, 37), new mrc(1, 38)}), new syd(24, new mrc[]{new mrc(8, 20), new mrc(4, 21)}), new syd(22, new mrc[]{new mrc(12, 11), new mrc(4, 12)}));
        nrc nrcVar14 = new nrc(14, new int[]{6, 26, 46, 66}, new syd(30, new mrc[]{new mrc(3, xw7.z1), new mrc(1, xw7.A1)}), new syd(24, new mrc[]{new mrc(4, 40), new mrc(5, 41)}), new syd(20, new mrc[]{new mrc(11, 16), new mrc(5, 17)}), new syd(24, new mrc[]{new mrc(11, 12), new mrc(5, 13)}));
        nrc nrcVar15 = new nrc(15, new int[]{6, 26, 48, 70}, new syd(22, new mrc[]{new mrc(5, 87), new mrc(1, 88)}), new syd(24, new mrc[]{new mrc(5, 41), new mrc(5, 42)}), new syd(30, new mrc[]{new mrc(5, 24), new mrc(7, 25)}), new syd(24, new mrc[]{new mrc(11, 12), new mrc(7, 13)}));
        nrc nrcVar16 = new nrc(16, new int[]{6, 26, 50, 74}, new syd(24, new mrc[]{new mrc(5, 98), new mrc(1, 99)}), new syd(28, new mrc[]{new mrc(7, 45), new mrc(3, 46)}), new syd(24, new mrc[]{new mrc(15, 19), new mrc(2, 20)}), new syd(30, new mrc[]{new mrc(3, 15), new mrc(13, 16)}));
        nrc nrcVar17 = new nrc(17, new int[]{6, 30, 54, 78}, new syd(28, new mrc[]{new mrc(1, xw7.r1), new mrc(5, xw7.s1)}), new syd(28, new mrc[]{new mrc(10, 46), new mrc(1, 47)}), new syd(28, new mrc[]{new mrc(1, 22), new mrc(15, 23)}), new syd(28, new mrc[]{new mrc(2, 14), new mrc(17, 15)}));
        nrc nrcVar18 = new nrc(18, new int[]{6, 30, 56, 82}, new syd(30, new mrc[]{new mrc(5, xw7.E1), new mrc(1, xw7.F1)}), new syd(26, new mrc[]{new mrc(9, 43), new mrc(4, 44)}), new syd(28, new mrc[]{new mrc(17, 22), new mrc(1, 23)}), new syd(28, new mrc[]{new mrc(2, 14), new mrc(19, 15)}));
        nrc nrcVar19 = new nrc(19, new int[]{6, 30, 58, 86}, new syd(28, new mrc[]{new mrc(3, xw7.x1), new mrc(4, xw7.y1)}), new syd(26, new mrc[]{new mrc(3, 44), new mrc(11, 45)}), new syd(26, new mrc[]{new mrc(17, 21), new mrc(4, 22)}), new syd(26, new mrc[]{new mrc(9, 13), new mrc(16, 14)}));
        int i5 = 28;
        nrc nrcVar20 = new nrc(20, new int[]{6, 34, 62, 90}, new syd(28, new mrc[]{new mrc(3, xw7.r1), new mrc(5, xw7.s1)}), new syd(26, new mrc[]{new mrc(3, 41), new mrc(13, 42)}), new syd(30, new mrc[]{new mrc(15, 24), new mrc(5, 25)}), new syd(i5, new mrc[]{new mrc(15, 15), new mrc(10, 16)}));
        nrc nrcVar21 = new nrc(21, new int[]{6, 28, 50, 72, 94}, new syd(i5, new mrc[]{new mrc(4, xw7.A1), new mrc(4, xw7.B1)}), new syd(26, new mrc[]{new mrc(17, 42)}), new syd(28, new mrc[]{new mrc(17, 22), new mrc(6, 23)}), new syd(30, new mrc[]{new mrc(19, 16), new mrc(6, 17)}));
        int i6 = 28;
        int i7 = 28;
        return new nrc[]{nrcVar, nrcVar2, nrcVar3, nrcVar4, nrcVar5, nrcVar6, nrcVar7, nrcVar8, nrcVar9, nrcVar10, nrcVar11, nrcVar12, nrcVar13, nrcVar14, nrcVar15, nrcVar16, nrcVar17, nrcVar18, nrcVar19, nrcVar20, nrcVar21, new nrc(22, new int[]{6, 26, 50, 74, 98}, new syd(i6, new mrc[]{new mrc(2, xw7.v1), new mrc(7, xw7.w1)}), new syd(i6, new mrc[]{new mrc(17, 46)}), new syd(30, new mrc[]{new mrc(7, 24), new mrc(16, 25)}), new syd(24, new mrc[]{new mrc(34, 13)})), new nrc(23, new int[]{6, 30, 54, 78, xw7.m1}, new syd(30, new mrc[]{new mrc(4, xw7.F1), new mrc(5, xw7.G1)}), new syd(28, new mrc[]{new mrc(4, 47), new mrc(14, 48)}), new syd(30, new mrc[]{new mrc(11, 24), new mrc(14, 25)}), new syd(30, new mrc[]{new mrc(16, 15), new mrc(14, 16)})), new nrc(24, new int[]{6, 28, 54, 80, xw7.q1}, new syd(30, new mrc[]{new mrc(6, xw7.B1), new mrc(4, xw7.C1)}), new syd(28, new mrc[]{new mrc(6, 45), new mrc(14, 46)}), new syd(30, new mrc[]{new mrc(11, 24), new mrc(16, 25)}), new syd(30, new mrc[]{new mrc(30, 16), new mrc(2, 17)})), new nrc(25, new int[]{6, 32, 58, 84, xw7.u1}, new syd(26, new mrc[]{new mrc(8, xw7.q1), new mrc(4, xw7.r1)}), new syd(28, new mrc[]{new mrc(8, 47), new mrc(13, 48)}), new syd(30, new mrc[]{new mrc(7, 24), new mrc(22, 25)}), new syd(30, new mrc[]{new mrc(22, 15), new mrc(13, 16)})), new nrc(26, new int[]{6, 30, 58, 86, xw7.y1}, new syd(i7, new mrc[]{new mrc(10, xw7.y1), new mrc(2, xw7.z1)}), new syd(i7, new mrc[]{new mrc(19, 46), new mrc(4, 47)}), new syd(28, new mrc[]{new mrc(28, 22), new mrc(6, 23)}), new syd(30, new mrc[]{new mrc(33, 16), new mrc(4, 17)})), new nrc(27, new int[]{6, 34, 62, 90, xw7.C1}, new syd(30, new mrc[]{new mrc(8, xw7.G1), new mrc(4, 123)}), new syd(28, new mrc[]{new mrc(22, 45), new mrc(3, 46)}), new syd(30, new mrc[]{new mrc(8, 23), new mrc(26, 24)}), new syd(30, new mrc[]{new mrc(12, 15), new mrc(28, 16)})), new nrc(28, new int[]{6, 26, 50, 74, 98, xw7.G1}, new syd(30, new mrc[]{new mrc(3, xw7.B1), new mrc(10, xw7.C1)}), new syd(28, new mrc[]{new mrc(3, 45), new mrc(23, 46)}), new syd(30, new mrc[]{new mrc(4, 24), new mrc(31, 25)}), new syd(30, new mrc[]{new mrc(11, 15), new mrc(31, 16)})), new nrc(29, new int[]{6, 30, 54, 78, xw7.m1, xw7.J1}, new syd(30, new mrc[]{new mrc(7, xw7.A1), new mrc(7, xw7.B1)}), new syd(28, new mrc[]{new mrc(21, 45), new mrc(7, 46)}), new syd(30, new mrc[]{new mrc(1, 23), new mrc(37, 24)}), new syd(30, new mrc[]{new mrc(19, 15), new mrc(26, 16)})), new nrc(30, new int[]{6, 26, 52, 78, xw7.o1, xw7.N1}, new syd(30, new mrc[]{new mrc(5, xw7.z1), new mrc(10, xw7.A1)}), new syd(28, new mrc[]{new mrc(19, 47), new mrc(10, 48)}), new syd(30, new mrc[]{new mrc(15, 24), new mrc(25, 25)}), new syd(30, new mrc[]{new mrc(23, 15), new mrc(25, 16)})), new nrc(31, new int[]{6, 30, 56, 82, xw7.s1, xw7.R1}, new syd(30, new mrc[]{new mrc(13, xw7.z1), new mrc(3, xw7.A1)}), new syd(28, new mrc[]{new mrc(2, 46), new mrc(29, 47)}), new syd(30, new mrc[]{new mrc(42, 24), new mrc(1, 25)}), new syd(30, new mrc[]{new mrc(23, 15), new mrc(28, 16)})), new nrc(32, new int[]{6, 34, 60, 86, xw7.w1, xw7.T1}, new syd(30, new mrc[]{new mrc(17, xw7.z1)}), new syd(28, new mrc[]{new mrc(10, 46), new mrc(23, 47)}), new syd(30, new mrc[]{new mrc(10, 24), new mrc(35, 25)}), new syd(30, new mrc[]{new mrc(19, 15), new mrc(35, 16)})), new nrc(33, new int[]{6, 30, 58, 86, xw7.y1, xw7.X1}, new syd(30, new mrc[]{new mrc(17, xw7.z1), new mrc(1, xw7.A1)}), new syd(28, new mrc[]{new mrc(14, 46), new mrc(21, 47)}), new syd(30, new mrc[]{new mrc(29, 24), new mrc(19, 25)}), new syd(30, new mrc[]{new mrc(11, 15), new mrc(46, 16)})), new nrc(34, new int[]{6, 34, 62, 90, xw7.C1, xw7.b2}, new syd(30, new mrc[]{new mrc(13, xw7.z1), new mrc(6, xw7.A1)}), new syd(28, new mrc[]{new mrc(14, 46), new mrc(23, 47)}), new syd(30, new mrc[]{new mrc(44, 24), new mrc(7, 25)}), new syd(30, new mrc[]{new mrc(59, 16), new mrc(1, 17)})), new nrc(35, new int[]{6, 30, 54, 78, xw7.m1, xw7.J1, xw7.f2}, new syd(30, new mrc[]{new mrc(12, xw7.F1), new mrc(7, xw7.G1)}), new syd(28, new mrc[]{new mrc(12, 47), new mrc(26, 48)}), new syd(30, new mrc[]{new mrc(39, 24), new mrc(14, 25)}), new syd(30, new mrc[]{new mrc(22, 15), new mrc(41, 16)})), new nrc(36, new int[]{6, 24, 50, 76, xw7.m1, 128, xw7.j2}, new syd(30, new mrc[]{new mrc(6, xw7.F1), new mrc(14, xw7.G1)}), new syd(28, new mrc[]{new mrc(6, 47), new mrc(34, 48)}), new syd(30, new mrc[]{new mrc(46, 24), new mrc(10, 25)}), new syd(30, new mrc[]{new mrc(2, 15), new mrc(64, 16)})), new nrc(37, new int[]{6, 28, 54, 80, xw7.q1, xw7.P1, xw7.n2}, new syd(30, new mrc[]{new mrc(17, xw7.G1), new mrc(4, 123)}), new syd(28, new mrc[]{new mrc(29, 46), new mrc(14, 47)}), new syd(30, new mrc[]{new mrc(49, 24), new mrc(10, 25)}), new syd(30, new mrc[]{new mrc(24, 15), new mrc(46, 16)})), new nrc(38, new int[]{6, 32, 58, 84, xw7.u1, 136, xw7.r2}, new syd(30, new mrc[]{new mrc(4, xw7.G1), new mrc(18, 123)}), new syd(28, new mrc[]{new mrc(13, 46), new mrc(32, 47)}), new syd(30, new mrc[]{new mrc(48, 24), new mrc(14, 25)}), new syd(30, new mrc[]{new mrc(42, 15), new mrc(32, 16)})), new nrc(39, new int[]{6, 26, 54, 82, xw7.u1, xw7.T1, xw7.v2}, new syd(30, new mrc[]{new mrc(20, xw7.B1), new mrc(4, xw7.C1)}), new syd(28, new mrc[]{new mrc(40, 47), new mrc(7, 48)}), new syd(30, new mrc[]{new mrc(43, 24), new mrc(22, 25)}), new syd(30, new mrc[]{new mrc(10, 15), new mrc(67, 16)})), new nrc(40, new int[]{6, 30, 58, 86, xw7.y1, xw7.X1, xw7.z2}, new syd(30, new mrc[]{new mrc(19, xw7.C1), new mrc(6, xw7.D1)}), new syd(28, new mrc[]{new mrc(18, 47), new mrc(31, 48)}), new syd(30, new mrc[]{new mrc(34, 24), new mrc(34, 25)}), new syd(30, new mrc[]{new mrc(20, 15), new mrc(61, 16)}))};
    }

    public static nrc b(int i) {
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

    public static nrc c(int i) {
        if (i >= 1 && i <= 40) {
            return f[i - 1];
        }
        ze8.h();
        return null;
    }

    public final String toString() {
        return String.valueOf((int) this.a);
    }
}
