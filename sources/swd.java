// default package

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public abstract class swd {
    public static void a(int i, int i2, int i3) {
        if (i < 0 || i2 > i3) {
            of6.g(i3, wt2.p("fromIndex: ", i, ", toIndex: ", i2, ", size: "));
        } else {
            if (i <= i2) {
                return;
            }
            of6.i(z00.h(i, i2, "fromIndex: ", " > toIndex: "));
        }
    }
}
