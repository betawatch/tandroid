// default package

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public abstract class jk3 {
    public static final int[] a = {16, 17, 18, 0, 8, 7, 9, 6, 10, 5, 11, 4, 12, 3, 13, 2, 14, 1, 15};
    public static final int[] b = {1, 2, 3, 6};
    public static final int[] c = {48000, 44100, 32000};
    public static final int[] d = {24000, 22050, tf1.AUDIO_CONTENT_SAMPLING_RATE};
    public static final int[] e = {2, 1, 2, 3, 3, 4, 4, 5};
    public static final int[] f = {32, 40, 48, 56, 64, 80, 96, j38.w1, 128, j38.p2, j38.V2, j38.A3, 256, j38.q5, 384, 448, 512, 576, 640};
    public static final int[] g = {69, 87, j38.o1, j38.F1, j38.U1, j38.D2, j38.l3, j38.R3, j38.A4, j38.S5, 417, 487, 557, 696, 835, 975, 1114, 1253, 1393};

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
    public static void b(re reVar, int[] iArr, int[] iArr2, js jsVar) {
        int i;
        int u0;
        int u02;
        int i2;
        int i3 = 0;
        while (i3 < iArr2.length) {
            int q = jsVar.q(reVar, iArr);
            if (q < 0 || q > 15) {
                switch (q) {
                    case 16:
                        i = iArr2[i3 - 1];
                        u0 = reVar.u0(iArr, 2) + 3;
                        for (i2 = 0; i2 < u0; i2++) {
                            iArr2[i3 + i2] = i;
                        }
                        i3 += u0 - 1;
                        break;
                    case 17:
                        u02 = reVar.u0(iArr, 3) + 3;
                        u0 = u02;
                        i = 0;
                        while (i2 < u0) {
                        }
                        i3 += u0 - 1;
                        break;
                    case 18:
                        u02 = reVar.u0(iArr, 7) + 11;
                        u0 = u02;
                        i = 0;
                        while (i2 < u0) {
                        }
                        i3 += u0 - 1;
                        break;
                    default:
                        throw new p60(String.format("[%s] Bad code length '%d' at the bit index '%d'.", jk3.class.getSimpleName(), Integer.valueOf(q), iArr));
                }
            } else {
                iArr2[i3] = q;
            }
            i3++;
        }
    }

    public static int c(re reVar, int[] iArr, js jsVar) {
        int i;
        int q = jsVar.q(reVar, iArr);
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
                return reVar.u0(iArr, i2) + i3;
            case 5:
                i2 = 1;
                i3 = 7;
                return reVar.u0(iArr, i2) + i3;
            case 6:
                i3 = 9;
                return reVar.u0(iArr, i2) + i3;
            case 7:
                i3 = 13;
                return reVar.u0(iArr, i2) + i3;
            case 8:
                i3 = 17;
                i2 = 3;
                return reVar.u0(iArr, i2) + i3;
            case 9:
                i3 = 25;
                i2 = 3;
                return reVar.u0(iArr, i2) + i3;
            case 10:
                i3 = 33;
                i2 = 4;
                return reVar.u0(iArr, i2) + i3;
            case 11:
                i3 = 49;
                i2 = 4;
                return reVar.u0(iArr, i2) + i3;
            case 12:
                i = 65;
                i2 = 5;
                i3 = i;
                return reVar.u0(iArr, i2) + i3;
            case 13:
                i = 97;
                i2 = 5;
                i3 = i;
                return reVar.u0(iArr, i2) + i3;
            case 14:
                i3 = j38.M1;
                i2 = 6;
                return reVar.u0(iArr, i2) + i3;
            case 15:
                i3 = j38.W2;
                i2 = 6;
                return reVar.u0(iArr, i2) + i3;
            case 16:
                i3 = j38.f4;
                i2 = 7;
                return reVar.u0(iArr, i2) + i3;
            case 17:
                i3 = 385;
                i2 = 7;
                return reVar.u0(iArr, i2) + i3;
            case 18:
                i3 = 513;
                i2 = 8;
                return reVar.u0(iArr, i2) + i3;
            case 19:
                i3 = 769;
                i2 = 8;
                return reVar.u0(iArr, i2) + i3;
            case 20:
                i3 = 1025;
                i2 = 9;
                return reVar.u0(iArr, i2) + i3;
            case 21:
                i3 = 1537;
                i2 = 9;
                return reVar.u0(iArr, i2) + i3;
            case 22:
                i3 = 2049;
                i2 = 10;
                return reVar.u0(iArr, i2) + i3;
            case 23:
                i3 = 3073;
                i2 = 10;
                return reVar.u0(iArr, i2) + i3;
            case 24:
                i3 = 4097;
                i2 = 11;
                return reVar.u0(iArr, i2) + i3;
            case 25:
                i3 = 6145;
                i2 = 11;
                return reVar.u0(iArr, i2) + i3;
            case 26:
                i3 = 8193;
                i2 = 12;
                return reVar.u0(iArr, i2) + i3;
            case 27:
                i3 = 12289;
                i2 = 12;
                return reVar.u0(iArr, i2) + i3;
            case 28:
                i3 = 16385;
                i2 = 13;
                return reVar.u0(iArr, i2) + i3;
            case 29:
                i3 = 24577;
                i2 = 13;
                return reVar.u0(iArr, i2) + i3;
            default:
                throw new p60(String.format("[%s] Bad distance code '%d' at the bit index '%d'.", jk3.class.getSimpleName(), Integer.valueOf(q), Integer.valueOf(iArr[0])));
        }
    }

    public static void d(re reVar, int[] iArr, js[] jsVarArr) {
        int u0 = reVar.u0(iArr, 5) + j38.f4;
        int u02 = reVar.u0(iArr, 5) + 1;
        int u03 = reVar.u0(iArr, 4) + 4;
        int[] iArr2 = new int[19];
        for (int i = 0; i < u03; i++) {
            iArr2[a[i]] = (byte) reVar.u0(iArr, 3);
        }
        js jsVar = new js(iArr2);
        int[] iArr3 = new int[u0];
        b(reVar, iArr, iArr3, jsVar);
        js jsVar2 = new js(iArr3);
        int[] iArr4 = new int[u02];
        b(reVar, iArr, iArr4, jsVar);
        js jsVar3 = new js(iArr4);
        jsVarArr[0] = jsVar2;
        jsVarArr[1] = jsVar3;
    }

    public static int e(re reVar, int[] iArr, int i) {
        int i2;
        int i3 = 1;
        switch (i) {
            case j38.f4 /* 257 */:
            case j38.g4 /* 258 */:
            case j38.h4 /* 259 */:
            case j38.i4 /* 260 */:
            case j38.j4 /* 261 */:
            case j38.k4 /* 262 */:
            case j38.l4 /* 263 */:
            case j38.m4 /* 264 */:
                return i - 254;
            case j38.n4 /* 265 */:
                i2 = 11;
                return reVar.u0(iArr, i3) + i2;
            case j38.o4 /* 266 */:
                i2 = 13;
                return reVar.u0(iArr, i3) + i2;
            case j38.p4 /* 267 */:
                i2 = 15;
                return reVar.u0(iArr, i3) + i2;
            case j38.q4 /* 268 */:
                i2 = 17;
                return reVar.u0(iArr, i3) + i2;
            case j38.r4 /* 269 */:
                i2 = 19;
                i3 = 2;
                return reVar.u0(iArr, i3) + i2;
            case j38.s4 /* 270 */:
                i2 = 23;
                i3 = 2;
                return reVar.u0(iArr, i3) + i2;
            case j38.t4 /* 271 */:
                i2 = 27;
                i3 = 2;
                return reVar.u0(iArr, i3) + i2;
            case j38.u4 /* 272 */:
                i2 = 31;
                i3 = 2;
                return reVar.u0(iArr, i3) + i2;
            case j38.v4 /* 273 */:
                i2 = 35;
                i3 = 3;
                return reVar.u0(iArr, i3) + i2;
            case j38.w4 /* 274 */:
                i2 = 43;
                i3 = 3;
                return reVar.u0(iArr, i3) + i2;
            case j38.x4 /* 275 */:
                i2 = 51;
                i3 = 3;
                return reVar.u0(iArr, i3) + i2;
            case j38.y4 /* 276 */:
                i2 = 59;
                i3 = 3;
                return reVar.u0(iArr, i3) + i2;
            case j38.z4 /* 277 */:
                i2 = 67;
                i3 = 4;
                return reVar.u0(iArr, i3) + i2;
            case j38.A4 /* 278 */:
                i2 = 83;
                i3 = 4;
                return reVar.u0(iArr, i3) + i2;
            case j38.B4 /* 279 */:
                i2 = 99;
                i3 = 4;
                return reVar.u0(iArr, i3) + i2;
            case j38.C4 /* 280 */:
                i2 = j38.z1;
                i3 = 4;
                return reVar.u0(iArr, i3) + i2;
            case j38.D4 /* 281 */:
                i2 = j38.O1;
                i3 = 5;
                return reVar.u0(iArr, i3) + i2;
            case j38.E4 /* 282 */:
                i2 = j38.s2;
                i3 = 5;
                return reVar.u0(iArr, i3) + i2;
            case j38.F4 /* 283 */:
                i2 = j38.Y2;
                i3 = 5;
                return reVar.u0(iArr, i3) + i2;
            case j38.G4 /* 284 */:
                i2 = j38.D3;
                i3 = 5;
                return reVar.u0(iArr, i3) + i2;
            case j38.H4 /* 285 */:
                return j38.g4;
            default:
                throw new p60(String.format("[%s] Bad literal/length code '%d' at the bit index '%d'.", jk3.class.getSimpleName(), Integer.valueOf(i), Integer.valueOf(iArr[0])));
        }
    }
}
