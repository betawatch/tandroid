// default package

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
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
