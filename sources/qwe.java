// default package

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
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
