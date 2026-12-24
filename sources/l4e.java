// default package

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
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
