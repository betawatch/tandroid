// default package

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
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
