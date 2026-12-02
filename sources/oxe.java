// default package

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes.dex */
public abstract class oxe {
    public static pnc a(Class cls) {
        try {
            Object newInstance = cls.getDeclaredConstructor(null).newInstance(null);
            newInstance.getClass();
            return (pnc) newInstance;
        } catch (IllegalAccessException e) {
            dx9.f("Cannot create an instance of ", cls, e);
            return null;
        } catch (InstantiationException e2) {
            dx9.f("Cannot create an instance of ", cls, e2);
            return null;
        } catch (NoSuchMethodException e3) {
            dx9.f("Cannot create an instance of ", cls, e3);
            return null;
        }
    }
}
