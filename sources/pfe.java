// default package

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public abstract class pfe {
    public static final int a(tu tuVar, Object obj, int i) {
        int i2 = tuVar.c;
        if (i2 == 0) {
            return -1;
        }
        try {
            int a = mx3.a(i2, i, tuVar.a);
            if (a < 0 || q46.a(obj, tuVar.b[a])) {
                return a;
            }
            int i3 = a + 1;
            while (i3 < i2 && tuVar.a[i3] == i) {
                if (q46.a(obj, tuVar.b[i3])) {
                    return i3;
                }
                i3++;
            }
            for (int i4 = a - 1; i4 >= 0 && tuVar.a[i4] == i; i4--) {
                if (q46.a(obj, tuVar.b[i4])) {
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
