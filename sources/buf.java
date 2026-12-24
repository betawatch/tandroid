// default package

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public abstract class buf {
    public static void a(Object obj, Object obj2) {
        if (obj == null) {
            uod.j("null key in entry: null=".concat(String.valueOf(obj2)));
        } else {
            if (obj2 != null) {
                return;
            }
            uod.j(yz6.m("null value in entry: ", obj.toString(), "=null"));
        }
    }
}
