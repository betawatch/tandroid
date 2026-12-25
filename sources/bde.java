// default package

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public abstract class bde {
    public static void a(int i, int i2, int i3) {
        if (i < 0 || i2 > i3) {
            to6.h(i3, yw2.p("fromIndex: ", i, ", toIndex: ", i2, ", size: "));
        } else {
            if (i <= i2) {
                return;
            }
            to6.k(y50.h(i, i2, "fromIndex: ", " > toIndex: "));
        }
    }
}
