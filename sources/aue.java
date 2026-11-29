// default package

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public abstract class aue {
    public static qkc a(Class cls) {
        try {
            Object newInstance = cls.getDeclaredConstructor(null).newInstance(null);
            newInstance.getClass();
            return (qkc) newInstance;
        } catch (IllegalAccessException e) {
            ou9.h("Cannot create an instance of ", cls, e);
            return null;
        } catch (InstantiationException e2) {
            ou9.h("Cannot create an instance of ", cls, e2);
            return null;
        } catch (NoSuchMethodException e3) {
            ou9.h("Cannot create an instance of ", cls, e3);
            return null;
        }
    }
}
