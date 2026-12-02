// default package

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes.dex */
public abstract class on6 {
    public static final nn6 a;
    public static final nn6 b;

    static {
        h19 h19Var = h19.c;
        nn6 nn6Var = null;
        try {
            nn6Var = (nn6) Class.forName("androidx.datastore.preferences.protobuf.MapFieldSchemaFull").getDeclaredConstructor(null).newInstance(null);
        } catch (Exception unused) {
        }
        a = nn6Var;
        b = new nn6();
    }
}
