// default package

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public abstract class akf {
    public static void a(Object obj, Object obj2) {
        if (obj == null) {
            hed.f("null key in entry: null=".concat(String.valueOf(obj2)));
        } else {
            if (obj2 != null) {
                return;
            }
            hed.f(ho4.x("null value in entry: ", obj.toString(), "=null"));
        }
    }
}
