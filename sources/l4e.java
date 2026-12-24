// default package

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public abstract class l4e {
    public static void a(int i, int i2, int i3) {
        if (i < 0 || i2 > i3) {
            vi6.g(i3, xu2.n("fromIndex: ", i, ", toIndex: ", i2, ", size: "));
        } else {
            if (i <= i2) {
                return;
            }
            vi6.i(o40.i(i, i2, "fromIndex: ", " > toIndex: "));
        }
    }
}
