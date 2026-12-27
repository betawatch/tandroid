// default package

/* loaded from: classes.dex */
public abstract class l0g {
    public static final f0g a;
    public static final f0g b;

    static {
        f0g f0gVar = null;
        try {
            f0gVar = (f0g) Class.forName("com.google.protobuf.MapFieldSchemaFull").getDeclaredConstructor(null).newInstance(null);
        } catch (Exception unused) {
        }
        a = f0gVar;
        b = new f0g();
    }
}
