// default package

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public abstract class pf3 {
    public static final int[] a = {16, 17, 18, 0, 8, 7, 9, 6, 10, 5, 11, 4, 12, 3, 13, 2, 14, 1, 15};
    public static final int[] b = {1, 2, 3, 6};
    public static final int[] c = {48000, 44100, 32000};
    public static final int[] d = {24000, 22050, qd1.AUDIO_CONTENT_SAMPLING_RATE};
    public static final int[] e = {2, 1, 2, 3, 3, 4, 4, 5};
    public static final int[] f = {32, 40, 48, 56, 64, 80, 96, ws7.w1, 128, ws7.p2, ws7.V2, ws7.A3, 256, ws7.q5, 384, 448, 512, 576, 640};
    public static final int[] g = {69, 87, ws7.o1, ws7.F1, ws7.U1, ws7.D2, ws7.l3, ws7.R3, ws7.A4, ws7.S5, 417, 487, 557, 696, 835, 975, 1114, 1253, 1393};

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
    public static void b(pe peVar, int[] iArr, int[] iArr2, wr wrVar) {
        int i;
        int U;
        int U2;
        int i2;
        int i3 = 0;
        while (i3 < iArr2.length) {
            int q = wrVar.q(peVar, iArr);
            if (q < 0 || q > 15) {
                switch (q) {
                    case 16:
                        i = iArr2[i3 - 1];
                        U = peVar.U(iArr, 2) + 3;
                        for (i2 = 0; i2 < U; i2++) {
                            iArr2[i3 + i2] = i;
                        }
                        i3 += U - 1;
                        break;
                    case 17:
                        U2 = peVar.U(iArr, 3) + 3;
                        U = U2;
                        i = 0;
                        while (i2 < U) {
                        }
                        i3 += U - 1;
                        break;
                    case 18:
                        U2 = peVar.U(iArr, 7) + 11;
                        U = U2;
                        i = 0;
                        while (i2 < U) {
                        }
                        i3 += U - 1;
                        break;
                    default:
                        throw new t50(String.format("[%s] Bad code length '%d' at the bit index '%d'.", pf3.class.getSimpleName(), Integer.valueOf(q), iArr));
                }
            } else {
                iArr2[i3] = q;
            }
            i3++;
        }
    }

    public static int c(pe peVar, int[] iArr, wr wrVar) {
        int i;
        int q = wrVar.q(peVar, iArr);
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
                return peVar.U(iArr, i2) + i3;
            case 5:
                i2 = 1;
                i3 = 7;
                return peVar.U(iArr, i2) + i3;
            case 6:
                i3 = 9;
                return peVar.U(iArr, i2) + i3;
            case 7:
                i3 = 13;
                return peVar.U(iArr, i2) + i3;
            case 8:
                i3 = 17;
                i2 = 3;
                return peVar.U(iArr, i2) + i3;
            case 9:
                i3 = 25;
                i2 = 3;
                return peVar.U(iArr, i2) + i3;
            case 10:
                i3 = 33;
                i2 = 4;
                return peVar.U(iArr, i2) + i3;
            case 11:
                i3 = 49;
                i2 = 4;
                return peVar.U(iArr, i2) + i3;
            case 12:
                i = 65;
                i2 = 5;
                i3 = i;
                return peVar.U(iArr, i2) + i3;
            case 13:
                i = 97;
                i2 = 5;
                i3 = i;
                return peVar.U(iArr, i2) + i3;
            case 14:
                i3 = ws7.M1;
                i2 = 6;
                return peVar.U(iArr, i2) + i3;
            case 15:
                i3 = ws7.W2;
                i2 = 6;
                return peVar.U(iArr, i2) + i3;
            case 16:
                i3 = ws7.f4;
                i2 = 7;
                return peVar.U(iArr, i2) + i3;
            case 17:
                i3 = 385;
                i2 = 7;
                return peVar.U(iArr, i2) + i3;
            case 18:
                i3 = 513;
                i2 = 8;
                return peVar.U(iArr, i2) + i3;
            case 19:
                i3 = 769;
                i2 = 8;
                return peVar.U(iArr, i2) + i3;
            case 20:
                i3 = 1025;
                i2 = 9;
                return peVar.U(iArr, i2) + i3;
            case 21:
                i3 = 1537;
                i2 = 9;
                return peVar.U(iArr, i2) + i3;
            case 22:
                i3 = 2049;
                i2 = 10;
                return peVar.U(iArr, i2) + i3;
            case 23:
                i3 = 3073;
                i2 = 10;
                return peVar.U(iArr, i2) + i3;
            case 24:
                i3 = 4097;
                i2 = 11;
                return peVar.U(iArr, i2) + i3;
            case 25:
                i3 = 6145;
                i2 = 11;
                return peVar.U(iArr, i2) + i3;
            case 26:
                i3 = 8193;
                i2 = 12;
                return peVar.U(iArr, i2) + i3;
            case 27:
                i3 = 12289;
                i2 = 12;
                return peVar.U(iArr, i2) + i3;
            case 28:
                i3 = 16385;
                i2 = 13;
                return peVar.U(iArr, i2) + i3;
            case 29:
                i3 = 24577;
                i2 = 13;
                return peVar.U(iArr, i2) + i3;
            default:
                throw new t50(String.format("[%s] Bad distance code '%d' at the bit index '%d'.", pf3.class.getSimpleName(), Integer.valueOf(q), Integer.valueOf(iArr[0])));
        }
    }

    public static void d(pe peVar, int[] iArr, wr[] wrVarArr) {
        int U = peVar.U(iArr, 5) + ws7.f4;
        int U2 = peVar.U(iArr, 5) + 1;
        int U3 = peVar.U(iArr, 4) + 4;
        int[] iArr2 = new int[19];
        for (int i = 0; i < U3; i++) {
            iArr2[a[i]] = (byte) peVar.U(iArr, 3);
        }
        wr wrVar = new wr(iArr2);
        int[] iArr3 = new int[U];
        b(peVar, iArr, iArr3, wrVar);
        wr wrVar2 = new wr(iArr3);
        int[] iArr4 = new int[U2];
        b(peVar, iArr, iArr4, wrVar);
        wr wrVar3 = new wr(iArr4);
        wrVarArr[0] = wrVar2;
        wrVarArr[1] = wrVar3;
    }

    public static int e(pe peVar, int[] iArr, int i) {
        int i2;
        int i3 = 1;
        switch (i) {
            case ws7.f4 /* 257 */:
            case ws7.g4 /* 258 */:
            case ws7.h4 /* 259 */:
            case ws7.i4 /* 260 */:
            case ws7.j4 /* 261 */:
            case ws7.k4 /* 262 */:
            case ws7.l4 /* 263 */:
            case ws7.m4 /* 264 */:
                return i - 254;
            case ws7.n4 /* 265 */:
                i2 = 11;
                return peVar.U(iArr, i3) + i2;
            case ws7.o4 /* 266 */:
                i2 = 13;
                return peVar.U(iArr, i3) + i2;
            case ws7.p4 /* 267 */:
                i2 = 15;
                return peVar.U(iArr, i3) + i2;
            case ws7.q4 /* 268 */:
                i2 = 17;
                return peVar.U(iArr, i3) + i2;
            case ws7.r4 /* 269 */:
                i2 = 19;
                i3 = 2;
                return peVar.U(iArr, i3) + i2;
            case ws7.s4 /* 270 */:
                i2 = 23;
                i3 = 2;
                return peVar.U(iArr, i3) + i2;
            case ws7.t4 /* 271 */:
                i2 = 27;
                i3 = 2;
                return peVar.U(iArr, i3) + i2;
            case ws7.u4 /* 272 */:
                i2 = 31;
                i3 = 2;
                return peVar.U(iArr, i3) + i2;
            case ws7.v4 /* 273 */:
                i2 = 35;
                i3 = 3;
                return peVar.U(iArr, i3) + i2;
            case ws7.w4 /* 274 */:
                i2 = 43;
                i3 = 3;
                return peVar.U(iArr, i3) + i2;
            case ws7.x4 /* 275 */:
                i2 = 51;
                i3 = 3;
                return peVar.U(iArr, i3) + i2;
            case ws7.y4 /* 276 */:
                i2 = 59;
                i3 = 3;
                return peVar.U(iArr, i3) + i2;
            case ws7.z4 /* 277 */:
                i2 = 67;
                i3 = 4;
                return peVar.U(iArr, i3) + i2;
            case ws7.A4 /* 278 */:
                i2 = 83;
                i3 = 4;
                return peVar.U(iArr, i3) + i2;
            case ws7.B4 /* 279 */:
                i2 = 99;
                i3 = 4;
                return peVar.U(iArr, i3) + i2;
            case ws7.C4 /* 280 */:
                i2 = ws7.z1;
                i3 = 4;
                return peVar.U(iArr, i3) + i2;
            case ws7.D4 /* 281 */:
                i2 = ws7.O1;
                i3 = 5;
                return peVar.U(iArr, i3) + i2;
            case ws7.E4 /* 282 */:
                i2 = ws7.s2;
                i3 = 5;
                return peVar.U(iArr, i3) + i2;
            case ws7.F4 /* 283 */:
                i2 = ws7.Y2;
                i3 = 5;
                return peVar.U(iArr, i3) + i2;
            case ws7.G4 /* 284 */:
                i2 = ws7.D3;
                i3 = 5;
                return peVar.U(iArr, i3) + i2;
            case ws7.H4 /* 285 */:
                return ws7.g4;
            default:
                throw new t50(String.format("[%s] Bad literal/length code '%d' at the bit index '%d'.", pf3.class.getSimpleName(), Integer.valueOf(i), Integer.valueOf(iArr[0])));
        }
    }
}
