// default package

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public abstract class rud {
    public static final int a(st stVar, Object obj, int i) {
        int i2 = stVar.c;
        if (i2 == 0) {
            return -1;
        }
        try {
            int a = wr3.a(i2, i, stVar.a);
            if (a < 0 || pt5.a(obj, stVar.b[a])) {
                return a;
            }
            int i3 = a + 1;
            while (i3 < i2 && stVar.a[i3] == i) {
                if (pt5.a(obj, stVar.b[i3])) {
                    return i3;
                }
                i3++;
            }
            for (int i4 = a - 1; i4 >= 0 && stVar.a[i4] == i; i4--) {
                if (pt5.a(obj, stVar.b[i4])) {
                    return i4;
                }
            }
            return ~i3;
        } catch (IndexOutOfBoundsException unused) {
            bh.b();
            return 0;
        }
    }
}
