// default package

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public abstract class h2f {
    public static asc a(Class cls) {
        try {
            Object newInstance = cls.getDeclaredConstructor(null).newInstance(null);
            newInstance.getClass();
            return (asc) newInstance;
        } catch (IllegalAccessException e) {
            jy9.d("Cannot create an instance of ", cls, e);
            return null;
        } catch (InstantiationException e2) {
            jy9.d("Cannot create an instance of ", cls, e2);
            return null;
        } catch (NoSuchMethodException e3) {
            jy9.d("Cannot create an instance of ", cls, e3);
            return null;
        }
    }
}
