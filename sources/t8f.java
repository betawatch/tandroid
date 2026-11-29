// default package

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public abstract class t8f {
    public static void a(Object obj, Object obj2) {
        if (obj == null) {
            w3d.j("null key in entry: null=".concat(String.valueOf(obj2)));
        } else {
            if (obj2 != null) {
                return;
            }
            w3d.j(te4.y("null value in entry: ", obj.toString(), "=null"));
        }
    }
}
