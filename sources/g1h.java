// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public abstract class g1h {
    public static final int a(eu euVar, Object obj, int i) {
        int i2 = euVar.c;
        if (i2 == 0) {
            return -1;
        }
        try {
            int a = gr3.a(i2, i, euVar.a);
            if (a < 0 || mt5.a(obj, euVar.b[a])) {
                return a;
            }
            int i3 = a + 1;
            while (i3 < i2 && euVar.a[i3] == i) {
                if (mt5.a(obj, euVar.b[i3])) {
                    return i3;
                }
                i3++;
            }
            for (int i4 = a - 1; i4 >= 0 && euVar.a[i4] == i; i4--) {
                if (mt5.a(obj, euVar.b[i4])) {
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
