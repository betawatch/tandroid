// default package

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public abstract class mhi {
    public static void a(Object obj, Object obj2) {
        if (obj == null) {
            scg.i("null key in entry: null=".concat(String.valueOf(obj2)));
        } else {
            if (obj2 != null) {
                return;
            }
            scg.i(zo6.o("null value in entry: ", obj.toString(), "=null"));
        }
    }
}
