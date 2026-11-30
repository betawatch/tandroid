// default package

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public abstract class h8f {
    public static void a(Object obj, Object obj2) {
        if (obj == null) {
            m6d.h("null key in entry: null=".concat(String.valueOf(obj2)));
        } else {
            if (obj2 != null) {
                return;
            }
            m6d.h(me4.y("null value in entry: ", obj.toString(), "=null"));
        }
    }
}
