// default package

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes.dex */
public abstract class gp7 {
    public static final fp7 a;
    public static final fp7 b;

    static {
        h19 h19Var = h19.c;
        fp7 fp7Var = null;
        try {
            fp7Var = (fp7) Class.forName("androidx.datastore.preferences.protobuf.NewInstanceSchemaFull").getDeclaredConstructor(null).newInstance(null);
        } catch (Exception unused) {
        }
        a = fp7Var;
        b = new fp7();
    }
}
