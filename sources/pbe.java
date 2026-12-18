// default package

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public abstract class pbe {
    public static void a(int i, int i2, int i3) {
        if (i < 0 || i2 > i3) {
            nn6.h(i3, xv2.p("fromIndex: ", i, ", toIndex: ", i2, ", size: "));
        } else {
            if (i <= i2) {
                return;
            }
            nn6.k(y40.h(i, i2, "fromIndex: ", " > toIndex: "));
        }
    }
}
