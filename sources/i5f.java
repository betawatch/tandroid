// default package

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public abstract class i5f {
    public static hvc a(Class cls) {
        try {
            Object newInstance = cls.getDeclaredConstructor(null).newInstance(null);
            newInstance.getClass();
            return (hvc) newInstance;
        } catch (IllegalAccessException e) {
            d0a.h("Cannot create an instance of ", cls, e);
            return null;
        } catch (InstantiationException e2) {
            d0a.h("Cannot create an instance of ", cls, e2);
            return null;
        } catch (NoSuchMethodException e3) {
            d0a.h("Cannot create an instance of ", cls, e3);
            return null;
        }
    }
}
