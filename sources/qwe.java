// default package

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes.dex */
public abstract class qwe {
    public static umc a(Class cls) {
        try {
            Object newInstance = cls.getDeclaredConstructor(null).newInstance(null);
            newInstance.getClass();
            return (umc) newInstance;
        } catch (IllegalAccessException e) {
            ew9.g("Cannot create an instance of ", cls, e);
            return null;
        } catch (InstantiationException e2) {
            ew9.g("Cannot create an instance of ", cls, e2);
            return null;
        } catch (NoSuchMethodException e3) {
            ew9.g("Cannot create an instance of ", cls, e3);
            return null;
        }
    }
}
