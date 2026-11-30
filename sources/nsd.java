// default package

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public abstract class nsd {
    public static void a(int i, int i2, int i3) {
        if (i < 0 || i2 > i3) {
            kr5.g(i3, ks2.p("fromIndex: ", i, ", toIndex: ", i2, ", size: "));
        } else {
            if (i <= i2) {
                return;
            }
            kr5.i(b00.h(i, i2, "fromIndex: ", " > toIndex: "));
        }
    }
}
