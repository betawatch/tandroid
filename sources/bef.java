// default package

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public abstract class bef {
    public static void a(Object obj, Object obj2) {
        if (obj == null) {
            i8d.i("null key in entry: null=".concat(String.valueOf(obj2)));
        } else {
            if (obj2 != null) {
                return;
            }
            i8d.i(xg4.y("null value in entry: ", obj.toString(), "=null"));
        }
    }
}
