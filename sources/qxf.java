// default package

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public abstract class qxf {
    public static void a(int i, int i2, int i3) {
        if (i < 0 || i2 > i3) {
            po6.h(i3, sw2.p("fromIndex: ", i, ", toIndex: ", i2, ", size: "));
        } else {
            if (i <= i2) {
                return;
            }
            po6.j(w50.h(i, i2, "fromIndex: ", " > toIndex: "));
        }
    }
}
