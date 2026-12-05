// default package

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public abstract class hyd {
    public static void a(int i, int i2, int i3) {
        if (i < 0 || i2 > i3) {
            zf6.g(i3, zt2.o("fromIndex: ", i, ", toIndex: ", i2, ", size: "));
        } else {
            if (i <= i2) {
                return;
            }
            zf6.i(a10.h(i, i2, "fromIndex: ", " > toIndex: "));
        }
    }
}
