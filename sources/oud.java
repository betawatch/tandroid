// default package

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public abstract class oud {
    public static void a(int i, int i2, int i3) {
        if (i < 0 || i2 > i3) {
            wd6.g(i3, ls2.o("fromIndex: ", i, ", toIndex: ", i2, ", size: "));
        } else {
            if (i <= i2) {
                return;
            }
            wd6.i(b00.h(i, i2, "fromIndex: ", " > toIndex: "));
        }
    }
}
