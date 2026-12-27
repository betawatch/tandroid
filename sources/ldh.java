// default package

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public abstract class ldh {
    public static void a(Object obj, Object obj2) {
        if (obj == null) {
            yaf.i("null key in entry: null=".concat(String.valueOf(obj2)));
        } else {
            if (obj2 != null) {
                return;
            }
            yaf.i(qz6.n("null value in entry: ", obj.toString(), "=null"));
        }
    }
}
