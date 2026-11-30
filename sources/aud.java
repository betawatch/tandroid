// default package

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public abstract class aud {
    public static final int a(rs rsVar, Object obj, int i) {
        int i2 = rsVar.c;
        if (i2 == 0) {
            return -1;
        }
        try {
            int a = zq3.a(i2, i, rsVar.a);
            if (a < 0 || us5.a(obj, rsVar.b[a])) {
                return a;
            }
            int i3 = a + 1;
            while (i3 < i2 && rsVar.a[i3] == i) {
                if (us5.a(obj, rsVar.b[i3])) {
                    return i3;
                }
                i3++;
            }
            for (int i4 = a - 1; i4 >= 0 && rsVar.a[i4] == i; i4--) {
                if (us5.a(obj, rsVar.b[i4])) {
                    return i4;
                }
            }
            return ~i3;
        } catch (IndexOutOfBoundsException unused) {
            ag.b();
            return 0;
        }
    }
}
