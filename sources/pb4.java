// default package

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public abstract class pb4 {
    public static final ob4 a = new ob4();
    public static final ob4 b;

    static {
        x69 x69Var = x69.c;
        ob4 ob4Var = null;
        try {
            ob4Var = (ob4) Class.forName("androidx.datastore.preferences.protobuf.ExtensionSchemaFull").getDeclaredConstructor(null).newInstance(null);
        } catch (Exception unused) {
        }
        b = ob4Var;
    }
}
