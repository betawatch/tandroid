// default package

/* loaded from: classes.dex */
public abstract class mvd {
    public static final dvd a = new dvd();
    public static final dvd b;

    static {
        dvd dvdVar = null;
        try {
            dvdVar = (dvd) Class.forName("com.google.protobuf.ExtensionSchemaFull").getDeclaredConstructor(null).newInstance(null);
        } catch (Exception unused) {
        }
        b = dvdVar;
    }
}
