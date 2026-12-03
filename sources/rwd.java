// default package

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes.dex */
public abstract class rwd {
    public static void a(int i, int i2, int i3) {
        if (i < 0 || i2 > i3) {
            pf6.g(i3, zt2.o("fromIndex: ", i, ", toIndex: ", i2, ", size: "));
        } else {
            if (i <= i2) {
                return;
            }
            pf6.i(a10.h(i, i2, "fromIndex: ", " > toIndex: "));
        }
    }
}
