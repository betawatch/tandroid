// default package

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public abstract class fzd {
    public static void a(int i, int i2, int i3) {
        if (i < 0 || i2 > i3) {
            jh6.g(i3, lu2.o("fromIndex: ", i, ", toIndex: ", i2, ", size: "));
        } else {
            if (i <= i2) {
                return;
            }
            jh6.j(k10.h(i, i2, "fromIndex: ", " > toIndex: "));
        }
    }
}
