// default package

import java.util.logging.Logger;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public abstract class lf6 {
    public static lf6 a(Class cls) {
        if (System.getProperty("java.vm.name").equalsIgnoreCase("Dalvik")) {
            String simpleName = cls.getSimpleName();
            ek ekVar = new ek((byte) 0);
            ekVar.b = simpleName;
            return ekVar;
        }
        String simpleName2 = cls.getSimpleName();
        ek ekVar2 = new ek((byte) 1);
        ekVar2.b = Logger.getLogger(simpleName2);
        return ekVar2;
    }

    public abstract void b(String str);
}
