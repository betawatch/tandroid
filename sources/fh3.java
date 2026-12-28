// default package

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public abstract class fh3 {
    public static final int[] a = {16, 17, 18, 0, 8, 7, 9, 6, 10, 5, 11, 4, 12, 3, 13, 2, 14, 1, 15};
    public static final int[] b = {1, 2, 3, 6};
    public static final int[] c = {48000, 44100, 32000};
    public static final int[] d = {24000, 22050, ee1.AUDIO_CONTENT_SAMPLING_RATE};
    public static final int[] e = {2, 1, 2, 3, 3, 4, 4, 5};
    public static final int[] f = {32, 40, 48, 56, 64, 80, 96, yv7.w1, 128, yv7.p2, yv7.V2, yv7.A3, 256, yv7.q5, 384, 448, 512, 576, 640};
    public static final int[] g = {69, 87, yv7.o1, yv7.F1, yv7.U1, yv7.D2, yv7.l3, yv7.R3, yv7.A4, yv7.S5, 417, 487, 557, 696, 835, 975, 1114, 1253, 1393};

    public static int a(int i, int i2) {
        int i3 = i2 / 2;
        if (i < 0 || i >= 3 || i2 < 0 || i3 >= 19) {
            return -1;
        }
        int i4 = c[i];
        if (i4 == 44100) {
            return ((i2 % 2) + g[i3]) << 1;
        }
        int i5 = f[i3];
        return i4 == 32000 ? i5 * 6 : i5 << 2;
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0052 A[LOOP:1: B:16:0x0050->B:17:0x0052, LOOP_END] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void b(ne neVar, int[] iArr, int[] iArr2, ur urVar) {
        int i;
        int Q;
        int Q2;
        int i2;
        int i3 = 0;
        while (i3 < iArr2.length) {
            int q = urVar.q(neVar, iArr);
            if (q < 0 || q > 15) {
                switch (q) {
                    case 16:
                        i = iArr2[i3 - 1];
                        Q = neVar.Q(iArr, 2) + 3;
                        for (i2 = 0; i2 < Q; i2++) {
                            iArr2[i3 + i2] = i;
                        }
                        i3 += Q - 1;
                        break;
                    case 17:
                        Q2 = neVar.Q(iArr, 3) + 3;
                        Q = Q2;
                        i = 0;
                        while (i2 < Q) {
                        }
                        i3 += Q - 1;
                        break;
                    case 18:
                        Q2 = neVar.Q(iArr, 7) + 11;
                        Q = Q2;
                        i = 0;
                        while (i2 < Q) {
                        }
                        i3 += Q - 1;
                        break;
                    default:
                        throw new y50(String.format("[%s] Bad code length '%d' at the bit index '%d'.", fh3.class.getSimpleName(), Integer.valueOf(q), iArr));
                }
            } else {
                iArr2[i3] = q;
            }
            i3++;
        }
    }

    public static int c(ne neVar, int[] iArr, ur urVar) {
        int i;
        int q = urVar.q(neVar, iArr);
        int i2 = 2;
        int i3 = 5;
        switch (q) {
            case 0:
            case 1:
            case 2:
            case 3:
                return q + 1;
            case 4:
                i2 = 1;
                return neVar.Q(iArr, i2) + i3;
            case 5:
                i2 = 1;
                i3 = 7;
                return neVar.Q(iArr, i2) + i3;
            case 6:
                i3 = 9;
                return neVar.Q(iArr, i2) + i3;
            case 7:
                i3 = 13;
                return neVar.Q(iArr, i2) + i3;
            case 8:
                i3 = 17;
                i2 = 3;
                return neVar.Q(iArr, i2) + i3;
            case 9:
                i3 = 25;
                i2 = 3;
                return neVar.Q(iArr, i2) + i3;
            case 10:
                i3 = 33;
                i2 = 4;
                return neVar.Q(iArr, i2) + i3;
            case 11:
                i3 = 49;
                i2 = 4;
                return neVar.Q(iArr, i2) + i3;
            case 12:
                i = 65;
                i2 = 5;
                i3 = i;
                return neVar.Q(iArr, i2) + i3;
            case 13:
                i = 97;
                i2 = 5;
                i3 = i;
                return neVar.Q(iArr, i2) + i3;
            case 14:
                i3 = yv7.M1;
                i2 = 6;
                return neVar.Q(iArr, i2) + i3;
            case 15:
                i3 = yv7.W2;
                i2 = 6;
                return neVar.Q(iArr, i2) + i3;
            case 16:
                i3 = yv7.f4;
                i2 = 7;
                return neVar.Q(iArr, i2) + i3;
            case 17:
                i3 = 385;
                i2 = 7;
                return neVar.Q(iArr, i2) + i3;
            case 18:
                i3 = 513;
                i2 = 8;
                return neVar.Q(iArr, i2) + i3;
            case 19:
                i3 = 769;
                i2 = 8;
                return neVar.Q(iArr, i2) + i3;
            case 20:
                i3 = 1025;
                i2 = 9;
                return neVar.Q(iArr, i2) + i3;
            case 21:
                i3 = 1537;
                i2 = 9;
                return neVar.Q(iArr, i2) + i3;
            case 22:
                i3 = 2049;
                i2 = 10;
                return neVar.Q(iArr, i2) + i3;
            case 23:
                i3 = 3073;
                i2 = 10;
                return neVar.Q(iArr, i2) + i3;
            case 24:
                i3 = 4097;
                i2 = 11;
                return neVar.Q(iArr, i2) + i3;
            case 25:
                i3 = 6145;
                i2 = 11;
                return neVar.Q(iArr, i2) + i3;
            case 26:
                i3 = 8193;
                i2 = 12;
                return neVar.Q(iArr, i2) + i3;
            case 27:
                i3 = 12289;
                i2 = 12;
                return neVar.Q(iArr, i2) + i3;
            case 28:
                i3 = 16385;
                i2 = 13;
                return neVar.Q(iArr, i2) + i3;
            case 29:
                i3 = 24577;
                i2 = 13;
                return neVar.Q(iArr, i2) + i3;
            default:
                throw new y50(String.format("[%s] Bad distance code '%d' at the bit index '%d'.", fh3.class.getSimpleName(), Integer.valueOf(q), Integer.valueOf(iArr[0])));
        }
    }

    public static void d(ne neVar, int[] iArr, ur[] urVarArr) {
        int Q = neVar.Q(iArr, 5) + yv7.f4;
        int Q2 = neVar.Q(iArr, 5) + 1;
        int Q3 = neVar.Q(iArr, 4) + 4;
        int[] iArr2 = new int[19];
        for (int i = 0; i < Q3; i++) {
            iArr2[a[i]] = (byte) neVar.Q(iArr, 3);
        }
        ur urVar = new ur(iArr2);
        int[] iArr3 = new int[Q];
        b(neVar, iArr, iArr3, urVar);
        ur urVar2 = new ur(iArr3);
        int[] iArr4 = new int[Q2];
        b(neVar, iArr, iArr4, urVar);
        ur urVar3 = new ur(iArr4);
        urVarArr[0] = urVar2;
        urVarArr[1] = urVar3;
    }

    public static int e(ne neVar, int[] iArr, int i) {
        int i2;
        int i3 = 1;
        switch (i) {
            case yv7.f4 /* 257 */:
            case yv7.g4 /* 258 */:
            case yv7.h4 /* 259 */:
            case yv7.i4 /* 260 */:
            case yv7.j4 /* 261 */:
            case yv7.k4 /* 262 */:
            case yv7.l4 /* 263 */:
            case yv7.m4 /* 264 */:
                return i - 254;
            case yv7.n4 /* 265 */:
                i2 = 11;
                return neVar.Q(iArr, i3) + i2;
            case yv7.o4 /* 266 */:
                i2 = 13;
                return neVar.Q(iArr, i3) + i2;
            case yv7.p4 /* 267 */:
                i2 = 15;
                return neVar.Q(iArr, i3) + i2;
            case yv7.q4 /* 268 */:
                i2 = 17;
                return neVar.Q(iArr, i3) + i2;
            case yv7.r4 /* 269 */:
                i2 = 19;
                i3 = 2;
                return neVar.Q(iArr, i3) + i2;
            case yv7.s4 /* 270 */:
                i2 = 23;
                i3 = 2;
                return neVar.Q(iArr, i3) + i2;
            case yv7.t4 /* 271 */:
                i2 = 27;
                i3 = 2;
                return neVar.Q(iArr, i3) + i2;
            case yv7.u4 /* 272 */:
                i2 = 31;
                i3 = 2;
                return neVar.Q(iArr, i3) + i2;
            case yv7.v4 /* 273 */:
                i2 = 35;
                i3 = 3;
                return neVar.Q(iArr, i3) + i2;
            case yv7.w4 /* 274 */:
                i2 = 43;
                i3 = 3;
                return neVar.Q(iArr, i3) + i2;
            case yv7.x4 /* 275 */:
                i2 = 51;
                i3 = 3;
                return neVar.Q(iArr, i3) + i2;
            case yv7.y4 /* 276 */:
                i2 = 59;
                i3 = 3;
                return neVar.Q(iArr, i3) + i2;
            case yv7.z4 /* 277 */:
                i2 = 67;
                i3 = 4;
                return neVar.Q(iArr, i3) + i2;
            case yv7.A4 /* 278 */:
                i2 = 83;
                i3 = 4;
                return neVar.Q(iArr, i3) + i2;
            case yv7.B4 /* 279 */:
                i2 = 99;
                i3 = 4;
                return neVar.Q(iArr, i3) + i2;
            case yv7.C4 /* 280 */:
                i2 = yv7.z1;
                i3 = 4;
                return neVar.Q(iArr, i3) + i2;
            case yv7.D4 /* 281 */:
                i2 = yv7.O1;
                i3 = 5;
                return neVar.Q(iArr, i3) + i2;
            case yv7.E4 /* 282 */:
                i2 = yv7.s2;
                i3 = 5;
                return neVar.Q(iArr, i3) + i2;
            case yv7.F4 /* 283 */:
                i2 = yv7.Y2;
                i3 = 5;
                return neVar.Q(iArr, i3) + i2;
            case yv7.G4 /* 284 */:
                i2 = yv7.D3;
                i3 = 5;
                return neVar.Q(iArr, i3) + i2;
            case yv7.H4 /* 285 */:
                return yv7.g4;
            default:
                throw new y50(String.format("[%s] Bad literal/length code '%d' at the bit index '%d'.", fh3.class.getSimpleName(), Integer.valueOf(i), Integer.valueOf(iArr[0])));
        }
    }
}
