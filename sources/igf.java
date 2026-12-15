// default package

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public abstract class igf {
    public static void a(Object obj, Object obj2) {
        if (obj == null) {
            oad.f("null key in entry: null=".concat(String.valueOf(obj2)));
        } else {
            if (obj2 != null) {
                return;
            }
            oad.f(go4.x("null value in entry: ", obj.toString(), "=null"));
        }
    }
}
