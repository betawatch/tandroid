// default package

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public abstract class ecf {
    public static void a(Object obj, Object obj2) {
        if (obj == null) {
            h7d.j("null key in entry: null=".concat(String.valueOf(obj2)));
        } else {
            if (obj2 != null) {
                return;
            }
            h7d.j(jg4.y("null value in entry: ", obj.toString(), "=null"));
        }
    }
}
