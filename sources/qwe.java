// default package

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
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
