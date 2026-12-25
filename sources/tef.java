// default package

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public abstract class tef {
    public static g3d a(Class cls) {
        try {
            Object newInstance = cls.getDeclaredConstructor(null).newInstance(null);
            newInstance.getClass();
            return (g3d) newInstance;
        } catch (IllegalAccessException e) {
            ou9.f("Cannot create an instance of ", cls, e);
            return null;
        } catch (InstantiationException e2) {
            ou9.f("Cannot create an instance of ", cls, e2);
            return null;
        } catch (NoSuchMethodException e3) {
            ou9.f("Cannot create an instance of ", cls, e3);
            return null;
        }
    }
}
