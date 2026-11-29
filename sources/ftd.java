// default package

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public abstract class ftd {
    public static void a(int i, int i2, int i3) {
        if (i < 0 || i2 > i3) {
            no5.g(i3, ht2.p("fromIndex: ", i, ", toIndex: ", i2, ", size: "));
        } else {
            if (i <= i2) {
                return;
            }
            no5.i(b10.h(i, i2, "fromIndex: ", " > toIndex: "));
        }
    }
}
