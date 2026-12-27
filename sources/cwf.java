// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public abstract class cwf {
    public static void a(int i, int i2, int i3) {
        if (i < 0 || i2 > i3) {
            no6.h(i3, rw2.p("fromIndex: ", i, ", toIndex: ", i2, ", size: "));
        } else {
            if (i <= i2) {
                return;
            }
            no6.j(w50.h(i, i2, "fromIndex: ", " > toIndex: "));
        }
    }
}
