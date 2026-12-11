// default package

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public abstract class oef {
    public static void a(Object obj, Object obj2) {
        if (obj == null) {
            t8d.i("null key in entry: null=".concat(String.valueOf(obj2)));
        } else {
            if (obj2 != null) {
                return;
            }
            t8d.i(ah4.y("null value in entry: ", obj.toString(), "=null"));
        }
    }
}
