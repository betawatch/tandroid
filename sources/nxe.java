// default package

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes.dex */
public abstract class nxe {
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
