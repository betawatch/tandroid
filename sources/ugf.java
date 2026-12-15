// default package

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public abstract class ugf {
    public static void a(Object obj, Object obj2) {
        if (obj == null) {
            zad.f("null key in entry: null=".concat(String.valueOf(obj2)));
        } else {
            if (obj2 != null) {
                return;
            }
            zad.f(jo4.x("null value in entry: ", obj.toString(), "=null"));
        }
    }
}
