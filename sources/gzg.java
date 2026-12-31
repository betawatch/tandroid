// default package

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public abstract class gzg {
    public static void a(int i, int i2, int i3) {
        if (i < 0 || i2 > i3) {
            qf6.h(i3, os2.p("fromIndex: ", i, ", toIndex: ", i2, ", size: "));
        } else {
            if (i <= i2) {
                return;
            }
            qf6.j(c50.h(i, i2, "fromIndex: ", " > toIndex: "));
        }
    }
}
