// default package

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public abstract class ize {
    public static lpc a(Class cls) {
        try {
            Object newInstance = cls.getDeclaredConstructor(null).newInstance(null);
            newInstance.getClass();
            return (lpc) newInstance;
        } catch (IllegalAccessException e) {
            kw9.f("Cannot create an instance of ", cls, e);
            return null;
        } catch (InstantiationException e2) {
            kw9.f("Cannot create an instance of ", cls, e2);
            return null;
        } catch (NoSuchMethodException e3) {
            kw9.f("Cannot create an instance of ", cls, e3);
            return null;
        }
    }
}
