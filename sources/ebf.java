// default package

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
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
