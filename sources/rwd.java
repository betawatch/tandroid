// default package

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public abstract class rwd {
    public static void a(int i, int i2, int i3) {
        if (i < 0 || i2 > i3) {
            nf6.g(i3, wt2.p("fromIndex: ", i, ", toIndex: ", i2, ", size: "));
        } else {
            if (i <= i2) {
                return;
            }
            nf6.i(z00.h(i, i2, "fromIndex: ", " > toIndex: "));
        }
    }
}
