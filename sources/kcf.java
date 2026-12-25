// default package

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public abstract class kcf {
    public static final bcf a = new bcf();
    public static final bcf b;

    static {
        bcf bcfVar = null;
        try {
            bcfVar = (bcf) Class.forName("com.google.protobuf.ExtensionSchemaFull").getDeclaredConstructor(null).newInstance(null);
        } catch (Exception unused) {
        }
        b = bcfVar;
    }
}
