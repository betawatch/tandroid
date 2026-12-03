// default package

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes.dex */
public abstract class dcf {
    public static void a(Object obj, Object obj2) {
        if (obj == null) {
            h7d.j("null key in entry: null=".concat(String.valueOf(obj2)));
        } else {
            if (obj2 != null) {
                return;
            }
            h7d.j(en4.x("null value in entry: ", obj.toString(), "=null"));
        }
    }
}
