// default package

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public abstract class izg {
    public static xne a(Class cls) {
        try {
            Object newInstance = cls.getDeclaredConstructor(null).newInstance(null);
            newInstance.getClass();
            return (xne) newInstance;
        } catch (IllegalAccessException e) {
            jv9.c("Cannot create an instance of ", cls, e);
            return null;
        } catch (InstantiationException e2) {
            jv9.c("Cannot create an instance of ", cls, e2);
            return null;
        } catch (NoSuchMethodException e3) {
            jv9.c("Cannot create an instance of ", cls, e3);
            return null;
        }
    }
}
