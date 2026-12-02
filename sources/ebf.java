// default package

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes.dex */
public abstract class ebf {
    public static void a(Object obj, Object obj2) {
        if (obj == null) {
            u5d.j("null key in entry: null=".concat(String.valueOf(obj2)));
        } else {
            if (obj2 != null) {
                return;
            }
            u5d.j(rw6.o("null value in entry: ", obj.toString(), "=null"));
        }
    }
}
