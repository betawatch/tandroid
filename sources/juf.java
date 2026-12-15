// default package

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public abstract class juf {
    public static final iuf a = new iuf();
    public static final iuf b;

    static {
        iuf iufVar = null;
        try {
            iufVar = (iuf) Class.forName("com.google.protobuf.ExtensionSchemaFull").getDeclaredConstructor(null).newInstance(null);
        } catch (Exception unused) {
        }
        b = iufVar;
    }
}
