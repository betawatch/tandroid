// default package

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public abstract class rrg {
    public static void a(int i, int i2, int i3) {
        if (i < 0 || i2 > i3) {
            ej6.h(i3, eu2.p("fromIndex: ", i, ", toIndex: ", i2, ", size: "));
        } else {
            if (i <= i2) {
                return;
            }
            ej6.j(h50.h(i, i2, "fromIndex: ", " > toIndex: "));
        }
    }
}
