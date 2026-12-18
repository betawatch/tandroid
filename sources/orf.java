// default package

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public abstract class orf {
    public static void a(Object obj, Object obj2) {
        if (obj == null) {
            ild.c("null key in entry: null=".concat(String.valueOf(obj2)));
        } else {
            if (obj2 != null) {
                return;
            }
            ild.c(ny6.m("null value in entry: ", obj.toString(), "=null"));
        }
    }
}
