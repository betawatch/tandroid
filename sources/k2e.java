// default package

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public abstract class k2e {
    public static final int a(rt rtVar, Object obj, int i) {
        int i2 = rtVar.c;
        if (i2 == 0) {
            return -1;
        }
        try {
            int a = ot3.a(i2, i, rtVar.a);
            if (a < 0 || dy5.a(obj, rtVar.b[a])) {
                return a;
            }
            int i3 = a + 1;
            while (i3 < i2 && rtVar.a[i3] == i) {
                if (dy5.a(obj, rtVar.b[i3])) {
                    return i3;
                }
                i3++;
            }
            for (int i4 = a - 1; i4 >= 0 && rtVar.a[i4] == i; i4--) {
                if (dy5.a(obj, rtVar.b[i4])) {
                    return i4;
                }
            }
            return ~i3;
        } catch (IndexOutOfBoundsException unused) {
            vg.b();
            return 0;
        }
    }
}
