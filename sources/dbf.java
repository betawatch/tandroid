// default package

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public abstract class dbf {
    public static void a(Object obj, Object obj2) {
        if (obj == null) {
            s5d.j("null key in entry: null=".concat(String.valueOf(obj2)));
        } else {
            if (obj2 != null) {
                return;
            }
            s5d.j(sw6.o("null value in entry: ", obj.toString(), "=null"));
        }
    }
}
