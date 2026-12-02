// default package

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes.dex */
public abstract class d94 {
    public static final c94 a = new c94();
    public static final c94 b;

    static {
        h19 h19Var = h19.c;
        c94 c94Var = null;
        try {
            c94Var = (c94) Class.forName("androidx.datastore.preferences.protobuf.ExtensionSchemaFull").getDeclaredConstructor(null).newInstance(null);
        } catch (Exception unused) {
        }
        b = c94Var;
    }
}
