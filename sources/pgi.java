// default package

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public abstract class pgi {
    public static final ogi a = new ogi();
    public static final ogi b;

    static {
        ogi ogiVar = null;
        try {
            ogiVar = (ogi) Class.forName("com.google.protobuf.ExtensionSchemaFull").getDeclaredConstructor(null).newInstance(null);
        } catch (Exception unused) {
        }
        b = ogiVar;
    }
}
