// default package

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public abstract class pwe {
    public static qmc a(Class cls) {
        try {
            Object newInstance = cls.getDeclaredConstructor(null).newInstance(null);
            newInstance.getClass();
            return (qmc) newInstance;
        } catch (IllegalAccessException e) {
            dw9.g("Cannot create an instance of ", cls, e);
            return null;
        } catch (InstantiationException e2) {
            dw9.g("Cannot create an instance of ", cls, e2);
            return null;
        } catch (NoSuchMethodException e3) {
            dw9.g("Cannot create an instance of ", cls, e3);
            return null;
        }
    }
}
