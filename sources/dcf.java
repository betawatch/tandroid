// default package

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public abstract class dcf {
    public static void a(Object obj, Object obj2) {
        if (obj == null) {
            g7d.j("null key in entry: null=".concat(String.valueOf(obj2)));
        } else {
            if (obj2 != null) {
                return;
            }
            g7d.j(ig4.y("null value in entry: ", obj.toString(), "=null"));
        }
    }
}
