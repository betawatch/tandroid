// default package

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public abstract class tth {
    public static hif a(Class cls) {
        try {
            Object newInstance = cls.getDeclaredConstructor(null).newInstance(null);
            newInstance.getClass();
            return (hif) newInstance;
        } catch (IllegalAccessException e) {
            yu9.d("Cannot create an instance of ", cls, e);
            return null;
        } catch (InstantiationException e2) {
            yu9.d("Cannot create an instance of ", cls, e2);
            return null;
        } catch (NoSuchMethodException e3) {
            yu9.d("Cannot create an instance of ", cls, e3);
            return null;
        }
    }
}
