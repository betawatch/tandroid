// default package

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes.dex */
public abstract class ma6 {
    public static final la6 a;
    public static final la6 b;

    static {
        h19 h19Var = h19.c;
        la6 la6Var = null;
        try {
            la6Var = (la6) Class.forName("androidx.datastore.preferences.protobuf.ListFieldSchemaFull").getDeclaredConstructor(null).newInstance(null);
        } catch (Exception unused) {
        }
        a = la6Var;
        b = new la6();
    }
}
