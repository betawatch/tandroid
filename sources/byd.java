// default package

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public abstract class byd {
    public static final int a(dt dtVar, Object obj, int i) {
        int i2 = dtVar.c;
        if (i2 == 0) {
            return -1;
        }
        try {
            int a = qs3.a(i2, i, dtVar.a);
            if (a < 0 || ov5.a(obj, dtVar.b[a])) {
                return a;
            }
            int i3 = a + 1;
            while (i3 < i2 && dtVar.a[i3] == i) {
                if (ov5.a(obj, dtVar.b[i3])) {
                    return i3;
                }
                i3++;
            }
            for (int i4 = a - 1; i4 >= 0 && dtVar.a[i4] == i; i4--) {
                if (ov5.a(obj, dtVar.b[i4])) {
                    return i4;
                }
            }
            return ~i3;
        } catch (IndexOutOfBoundsException unused) {
            ig.b();
            return 0;
        }
    }
}
