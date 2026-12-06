// default package

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public abstract class myd {
    public static void a(int i, int i2, int i3) {
        if (i < 0 || i2 > i3) {
            eg6.g(i3, gu2.o("fromIndex: ", i, ", toIndex: ", i2, ", size: "));
        } else {
            if (i <= i2) {
                return;
            }
            eg6.i(f10.h(i, i2, "fromIndex: ", " > toIndex: "));
        }
    }
}
