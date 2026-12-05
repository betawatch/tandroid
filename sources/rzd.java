// default package

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public abstract class rzd {
    public static final int a(et etVar, Object obj, int i) {
        int i2 = etVar.c;
        if (i2 == 0) {
            return -1;
        }
        try {
            int a = ss3.a(i2, i, etVar.a);
            if (a < 0 || yv5.a(obj, etVar.b[a])) {
                return a;
            }
            int i3 = a + 1;
            while (i3 < i2 && etVar.a[i3] == i) {
                if (yv5.a(obj, etVar.b[i3])) {
                    return i3;
                }
                i3++;
            }
            for (int i4 = a - 1; i4 >= 0 && etVar.a[i4] == i; i4--) {
                if (yv5.a(obj, etVar.b[i4])) {
                    return i4;
                }
            }
            return ~i3;
        } catch (IndexOutOfBoundsException unused) {
            jg.b();
            return 0;
        }
    }
}
