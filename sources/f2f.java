// default package

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public abstract class f2f {
    public static yrc a(Class cls) {
        try {
            Object newInstance = cls.getDeclaredConstructor(null).newInstance(null);
            newInstance.getClass();
            return (yrc) newInstance;
        } catch (IllegalAccessException e) {
            hy9.d("Cannot create an instance of ", cls, e);
            return null;
        } catch (InstantiationException e2) {
            hy9.d("Cannot create an instance of ", cls, e2);
            return null;
        } catch (NoSuchMethodException e3) {
            hy9.d("Cannot create an instance of ", cls, e3);
            return null;
        }
    }
}
