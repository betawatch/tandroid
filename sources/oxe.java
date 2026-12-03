// default package

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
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
