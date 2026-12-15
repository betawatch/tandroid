// default package

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public abstract class c1e {
    public static void a(int i, int i2, int i3) {
        if (i < 0 || i2 > i3) {
            hi6.h(i3, zu2.n("fromIndex: ", i, ", toIndex: ", i2, ", size: "));
        } else {
            if (i <= i2) {
                return;
            }
            hi6.j(o40.i(i, i2, "fromIndex: ", " > toIndex: "));
        }
    }
}
