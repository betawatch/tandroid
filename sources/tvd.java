// default package

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes.dex */
public abstract class tvd {
    public static void a(int i, int i2, int i3) {
        if (i < 0 || i2 > i3) {
            te6.g(i3, et2.o("fromIndex: ", i, ", toIndex: ", i2, ", size: "));
        } else {
            if (i <= i2) {
                return;
            }
            te6.i(m00.h(i, i2, "fromIndex: ", " > toIndex: "));
        }
    }
}
