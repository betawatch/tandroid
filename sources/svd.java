// default package

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public abstract class svd {
    public static void a(int i, int i2, int i3) {
        if (i < 0 || i2 > i3) {
            ue6.g(i3, et2.o("fromIndex: ", i, ", toIndex: ", i2, ", size: "));
        } else {
            if (i <= i2) {
                return;
            }
            ue6.j(m00.h(i, i2, "fromIndex: ", " > toIndex: "));
        }
    }
}
