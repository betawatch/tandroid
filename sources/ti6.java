// default package

import java.util.logging.Logger;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public abstract class ti6 {
    public static ti6 a(Class cls) {
        if (System.getProperty("java.vm.name").equalsIgnoreCase("Dalvik")) {
            String simpleName = cls.getSimpleName();
            nk nkVar = new nk((byte) 0);
            nkVar.b = simpleName;
            return nkVar;
        }
        String simpleName2 = cls.getSimpleName();
        nk nkVar2 = new nk((byte) 1);
        nkVar2.b = Logger.getLogger(simpleName2);
        return nkVar2;
    }

    public abstract void b(String str);
}
