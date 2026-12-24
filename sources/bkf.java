// default package

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public abstract class bkf {
    public static void a(Object obj, Object obj2) {
        if (obj == null) {
            hed.e("null key in entry: null=".concat(String.valueOf(obj2)));
        } else {
            if (obj2 != null) {
                return;
            }
            hed.e(ho4.x("null value in entry: ", obj.toString(), "=null"));
        }
    }
}
