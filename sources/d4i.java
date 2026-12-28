// default package

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public abstract class d4i {
    public static void a(Object obj, Object obj2) {
        if (obj == null) {
            i1g.h("null key in entry: null=".concat(String.valueOf(obj2)));
        } else {
            if (obj2 != null) {
                return;
            }
            i1g.h(ss6.o("null value in entry: ", obj.toString(), "=null"));
        }
    }
}
