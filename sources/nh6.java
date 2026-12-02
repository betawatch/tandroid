// default package

import java.util.logging.Logger;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes.dex */
public abstract class nh6 {
    public static nh6 a(Class cls) {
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
