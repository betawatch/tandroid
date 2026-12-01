// default package

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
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
