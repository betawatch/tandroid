// default package

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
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
