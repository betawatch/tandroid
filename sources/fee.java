// default package

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public abstract class fee {
    public static void a(int i, int i2, int i3) {
        if (i < 0 || i2 > i3) {
            wo6.h(i3, ax2.p("fromIndex: ", i, ", toIndex: ", i2, ", size: "));
        } else {
            if (i <= i2) {
                return;
            }
            wo6.j(y50.h(i, i2, "fromIndex: ", " > toIndex: "));
        }
    }
}
