// default package

import java.util.logging.Logger;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public abstract class hi6 {
    public static hi6 a(Class cls) {
        if (System.getProperty("java.vm.name").equalsIgnoreCase("Dalvik")) {
            String simpleName = cls.getSimpleName();
            mk mkVar = new mk((byte) 0);
            mkVar.b = simpleName;
            return mkVar;
        }
        String simpleName2 = cls.getSimpleName();
        mk mkVar2 = new mk((byte) 1);
        mkVar2.b = Logger.getLogger(simpleName2);
        return mkVar2;
    }

    public abstract void b(String str);
}
