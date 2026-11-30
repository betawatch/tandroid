// default package

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public abstract class aaf {
    public static void a(Object obj, Object obj2) {
        if (obj == null) {
            p4d.j("null key in entry: null=".concat(String.valueOf(obj2)));
        } else {
            if (obj2 != null) {
                return;
            }
            p4d.j(uv6.o("null value in entry: ", obj.toString(), "=null"));
        }
    }
}
