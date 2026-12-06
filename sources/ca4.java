// default package

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public abstract class ca4 {
    public static final ba4 a = new ba4();
    public static final ba4 b;

    static {
        o39 o39Var = o39.c;
        ba4 ba4Var = null;
        try {
            ba4Var = (ba4) Class.forName("androidx.datastore.preferences.protobuf.ExtensionSchemaFull").getDeclaredConstructor(null).newInstance(null);
        } catch (Exception unused) {
        }
        b = ba4Var;
    }
}
