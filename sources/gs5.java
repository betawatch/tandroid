// default package

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes3.dex */
public abstract class gs5 {
    public static int[] a() {
        return new int[]{10000, 3600, 400, 20, -10787210, -8681059, -14341066, 2000, 1800, e38.C4, 10, -2013375, -1482439, -7666429, 500, 900, e38.d3, 7, -1214690, -1214690, -6606592, e38.Y3, 600, e38.f2, 4, -1926647, -1926647, -6668800, 100, e38.W4, e38.u1, 3, -12539616, -12539616, -15244800, 50, e38.E1, 80, 2, -12147733, -12147733, -16756594, 10, 60, 60, 1, -6988581, -6988581, -11991141, 0, 30, 30, 0, -6988581, -6988581, -11991141};
    }

    public static int b(int i, int i2, int i3) {
        int[] iArr = kq7.w1(i).Z3;
        for (int i4 = 0; i4 < iArr.length / 7; i4++) {
            int i5 = i4 * 7;
            if (i2 >= iArr[i5]) {
                return iArr[i5 + 1 + i3];
            }
        }
        return 0;
    }
}
