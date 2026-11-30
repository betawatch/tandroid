// default package

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public abstract class jte {
    public static ekc a(Class cls) {
        try {
            Object newInstance = cls.getDeclaredConstructor(null).newInstance(null);
            newInstance.getClass();
            return (ekc) newInstance;
        } catch (IllegalAccessException e) {
            eu9.k("Cannot create an instance of ", cls, e);
            return null;
        } catch (InstantiationException e2) {
            eu9.k("Cannot create an instance of ", cls, e2);
            return null;
        } catch (NoSuchMethodException e3) {
            eu9.k("Cannot create an instance of ", cls, e3);
            return null;
        }
    }
}
