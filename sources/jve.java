// default package

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public abstract class jve {
    public static mlc a(Class cls) {
        try {
            Object newInstance = cls.getDeclaredConstructor(null).newInstance(null);
            newInstance.getClass();
            return (mlc) newInstance;
        } catch (IllegalAccessException e) {
            bv9.g("Cannot create an instance of ", cls, e);
            return null;
        } catch (InstantiationException e2) {
            bv9.g("Cannot create an instance of ", cls, e2);
            return null;
        } catch (NoSuchMethodException e3) {
            bv9.g("Cannot create an instance of ", cls, e3);
            return null;
        }
    }
}
