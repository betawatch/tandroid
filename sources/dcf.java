// default package

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes.dex */
public abstract class dcf {
    public static void a(Object obj, Object obj2) {
        if (obj == null) {
            h7d.j("null key in entry: null=".concat(String.valueOf(obj2)));
        } else {
            if (obj2 != null) {
                return;
            }
            h7d.j(en4.x("null value in entry: ", obj.toString(), "=null"));
        }
    }
}
