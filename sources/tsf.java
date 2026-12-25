// default package

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public abstract class tsf {
    public static void a(Object obj, Object obj2) {
        if (obj == null) {
            pod.j("null key in entry: null=".concat(String.valueOf(obj2)));
        } else {
            if (obj2 != null) {
                return;
            }
            pod.j(jz6.n("null value in entry: ", obj.toString(), "=null"));
        }
    }
}
