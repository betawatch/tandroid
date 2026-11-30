// default package

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public abstract class g84 {
    public static final f84 a = new f84();
    public static final f84 b;

    static {
        uy8 uy8Var = uy8.c;
        f84 f84Var = null;
        try {
            f84Var = (f84) Class.forName("androidx.datastore.preferences.protobuf.ExtensionSchemaFull").getDeclaredConstructor(null).newInstance(null);
        } catch (Exception unused) {
        }
        b = f84Var;
    }
}
