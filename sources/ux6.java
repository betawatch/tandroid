// default package

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public abstract class ux6 {
    public static volatile qv3 a;
    public static volatile qv3 b;
    public static final sye c = new sye();

    public static qv3 a() {
        if (b == null) {
            synchronized (ux6.class) {
                if (b == null) {
                    b = new qv3("mapIO", true);
                }
            }
        }
        return b;
    }

    public static qv3 b() {
        if (a == null) {
            synchronized (ux6.class) {
                if (a == null) {
                    a = new qv3("mapNetwork", true);
                }
            }
        }
        return a;
    }
}
