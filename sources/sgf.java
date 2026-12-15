// default package

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public abstract class sgf {
    public static void a(Object obj, Object obj2) {
        if (obj == null) {
            xad.f("null key in entry: null=".concat(String.valueOf(obj2)));
        } else {
            if (obj2 != null) {
                return;
            }
            xad.f(io4.x("null value in entry: ", obj.toString(), "=null"));
        }
    }
}
