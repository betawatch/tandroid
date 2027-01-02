// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public abstract class rji {
    public static void a(Object obj, Object obj2) {
        if (obj == null) {
            tag.j("null key in entry: null=".concat(String.valueOf(obj2)));
        } else {
            if (obj2 != null) {
                return;
            }
            tag.j(tm6.p("null value in entry: ", obj.toString(), "=null"));
        }
    }
}
