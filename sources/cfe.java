// default package

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public abstract class cfe {
    public static final int a(tu tuVar, Object obj, int i) {
        int i2 = tuVar.c;
        if (i2 == 0) {
            return -1;
        }
        try {
            int a = kx3.a(i2, i, tuVar.a);
            if (a < 0 || n46.a(obj, tuVar.b[a])) {
                return a;
            }
            int i3 = a + 1;
            while (i3 < i2 && tuVar.a[i3] == i) {
                if (n46.a(obj, tuVar.b[i3])) {
                    return i3;
                }
                i3++;
            }
            for (int i4 = a - 1; i4 >= 0 && tuVar.a[i4] == i; i4--) {
                if (n46.a(obj, tuVar.b[i4])) {
                    return i4;
                }
            }
            return ~i3;
        } catch (IndexOutOfBoundsException unused) {
            wh.b();
            return 0;
        }
    }
}
