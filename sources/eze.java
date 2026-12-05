// default package

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public abstract class eze {
    public static epc a(Class cls) {
        try {
            Object newInstance = cls.getDeclaredConstructor(null).newInstance(null);
            newInstance.getClass();
            return (epc) newInstance;
        } catch (IllegalAccessException e) {
            zv9.c("Cannot create an instance of ", cls, e);
            return null;
        } catch (InstantiationException e2) {
            zv9.c("Cannot create an instance of ", cls, e2);
            return null;
        } catch (NoSuchMethodException e3) {
            zv9.c("Cannot create an instance of ", cls, e3);
            return null;
        }
    }
}
