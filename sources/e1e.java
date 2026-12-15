// default package

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public abstract class e1e {
    public static void a(int i, int i2, int i3) {
        if (i < 0 || i2 > i3) {
            ji6.h(i3, zu2.n("fromIndex: ", i, ", toIndex: ", i2, ", size: "));
        } else {
            if (i <= i2) {
                return;
            }
            ji6.j(o40.i(i, i2, "fromIndex: ", " > toIndex: "));
        }
    }
}
