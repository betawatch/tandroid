// default package

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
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
