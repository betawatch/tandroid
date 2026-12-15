// default package

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public abstract class q0e {
    public static void a(int i, int i2, int i3) {
        if (i < 0 || i2 > i3) {
            ei6.h(i3, zu2.n("fromIndex: ", i, ", toIndex: ", i2, ", size: "));
        } else {
            if (i <= i2) {
                return;
            }
            ei6.j(o40.i(i, i2, "fromIndex: ", " > toIndex: "));
        }
    }
}
