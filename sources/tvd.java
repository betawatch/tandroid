// default package

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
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
