// default package

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public abstract class a1e {
    public static void a(int i, int i2, int i3) {
        if (i < 0 || i2 > i3) {
            gi6.h(i3, zu2.n("fromIndex: ", i, ", toIndex: ", i2, ", size: "));
        } else {
            if (i <= i2) {
                return;
            }
            gi6.j(o40.i(i, i2, "fromIndex: ", " > toIndex: "));
        }
    }
}
