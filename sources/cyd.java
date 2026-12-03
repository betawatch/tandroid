// default package

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public abstract class cyd {
    public static final int a(dt dtVar, Object obj, int i) {
        int i2 = dtVar.c;
        if (i2 == 0) {
            return -1;
        }
        try {
            int a = qs3.a(i2, i, dtVar.a);
            if (a < 0 || pv5.a(obj, dtVar.b[a])) {
                return a;
            }
            int i3 = a + 1;
            while (i3 < i2 && dtVar.a[i3] == i) {
                if (pv5.a(obj, dtVar.b[i3])) {
                    return i3;
                }
                i3++;
            }
            for (int i4 = a - 1; i4 >= 0 && dtVar.a[i4] == i; i4--) {
                if (pv5.a(obj, dtVar.b[i4])) {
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
